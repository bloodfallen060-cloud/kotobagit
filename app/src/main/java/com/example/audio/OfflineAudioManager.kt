package com.example.audio

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Locale

data class AudioPlaybackState(
    val speakingId: String? = null,
    val isSlow: Boolean = false,
    val activeSyllable: String? = null,
    val isNativeJapaneseTtsAvailable: Boolean = false,
    val fallbackBannerMessage: String? = null
)

class OfflineAudioManager(context: Context) {
    private val appContext = context.applicationContext
    private val scope = CoroutineScope(Dispatchers.Main.immediate)
    private var tts: TextToSpeech? = null
    private var ttsInitialized = false
    private var japaneseSupported = false
    private var fallbackJob: Job? = null

    private val _state = MutableStateFlow(AudioPlaybackState())
    val state: StateFlow<AudioPlaybackState> = _state.asStateFlow()

    init {
        try {
            tts = TextToSpeech(appContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    ttsInitialized = true
                    val res = tts?.setLanguage(Locale.JAPANESE) ?: TextToSpeech.LANG_NOT_SUPPORTED
                    japaneseSupported = res == TextToSpeech.LANG_AVAILABLE ||
                        res == TextToSpeech.LANG_COUNTRY_AVAILABLE ||
                        res == TextToSpeech.LANG_COUNTRY_VAR_AVAILABLE

                    tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) {
                            _state.value = _state.value.copy(speakingId = utteranceId)
                        }

                        override fun onDone(utteranceId: String?) {
                            if (_state.value.speakingId == utteranceId) {
                                _state.value = _state.value.copy(
                                    speakingId = null,
                                    activeSyllable = null
                                )
                            }
                        }

                        @Deprecated("Deprecated in Java")
                        override fun onError(utteranceId: String?) {
                            if (_state.value.speakingId == utteranceId) {
                                _state.value = _state.value.copy(
                                    speakingId = null,
                                    activeSyllable = null
                                )
                            }
                        }
                    })

                    _state.value = _state.value.copy(
                        isNativeJapaneseTtsAvailable = japaneseSupported
                    )
                }
            }
        } catch (_: Exception) {
            ttsInitialized = false
            japaneseSupported = false
        }
    }

    fun speak(
        textJapanese: String,
        kanaGuide: String,
        slow: Boolean = false,
        itemId: String
    ) {
        stop()
        if (ttsInitialized && japaneseSupported && tts != null) {
            tts?.setSpeechRate(if (slow) 0.62f else 0.95f)
            tts?.setPitch(1.0f)
            _state.value = _state.value.copy(
                speakingId = itemId,
                isSlow = slow,
                activeSyllable = null,
                fallbackBannerMessage = null
            )
            val result = tts?.speak(
                textJapanese,
                TextToSpeech.QUEUE_FLUSH,
                null,
                itemId
            )
            if (result != TextToSpeech.SUCCESS) {
                runOfflineSyllableFallback(kanaGuide, slow, itemId)
            }
        } else {
            runOfflineSyllableFallback(kanaGuide, slow, itemId)
        }
    }

    private fun runOfflineSyllableFallback(
        kanaGuide: String,
        slow: Boolean,
        itemId: String
    ) {
        val moras = splitIntoMoras(kanaGuide)
        fallbackJob = scope.launch {
            _state.value = _state.value.copy(
                speakingId = itemId,
                isSlow = slow,
                fallbackBannerMessage = "Voix japonaise hors ligne absente sur cet appareil : cadence syllabique guidée active"
            )
            val toneGen = runCatching {
                ToneGenerator(AudioManager.STREAM_MUSIC, 45)
            }.getOrNull()

            val stepDelay = if (slow) 340L else 190L
            try {
                for (mora in moras) {
                    _state.value = _state.value.copy(activeSyllable = mora)
                    runCatching { toneGen?.startTone(ToneGenerator.TONE_PROP_BEEP, 45) }
                    delay(stepDelay)
                }
            } finally {
                runCatching { toneGen?.release() }
                if (_state.value.speakingId == itemId) {
                    _state.value = _state.value.copy(
                        speakingId = null,
                        activeSyllable = null
                    )
                }
            }
        }
    }

    fun dismissBanner() {
        _state.value = _state.value.copy(fallbackBannerMessage = null)
    }

    fun stop() {
        fallbackJob?.cancel()
        fallbackJob = null
        runCatching { tts?.stop() }
        _state.value = _state.value.copy(
            speakingId = null,
            activeSyllable = null
        )
    }

    fun release() {
        stop()
        runCatching {
            tts?.shutdown()
        }
        tts = null
    }

    private fun splitIntoMoras(kana: String): List<String> {
        val clean = kana.replace(Regex("[\\s、。・/()「」]"), "")
        if (clean.isEmpty()) return listOf("・")
        val smallKana = setOf('ゃ', 'ゅ', 'ょ', 'ぁ', 'ぃ', 'ぅ', 'ぇ', 'ぉ', 'ャ', 'ュ', 'ョ', 'ァ', 'ィ', 'ゥ', 'ェ', 'ォ')
        val result = mutableListOf<String>()
        var i = 0
        while (i < clean.length) {
            val ch = clean[i]
            if (i + 1 < clean.length && clean[i + 1] in smallKana) {
                result.add("${ch}${clean[i + 1]}")
                i += 2
            } else {
                result.add(ch.toString())
                i += 1
            }
        }
        return result.take(18)
    }
}
