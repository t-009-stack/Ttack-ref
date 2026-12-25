package com.oxprobabillity.hardtack;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.speech.tts.UtteranceProgressListener;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class mm extends UtteranceProgressListener {
    @Override // android.speech.tts.UtteranceProgressListener
    public final void onDone(String str) {
        nm nmVar = nm.f1961a;
        if (!nm.d().isSpeaking()) {
            ((AudioManager) nm.f1965f.getValue()).abandonAudioFocusRequest((AudioFocusRequest) nm.f1966g.getValue());
        }
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onError(String str) {
        nm nmVar = nm.f1961a;
        ((AudioManager) nm.f1965f.getValue()).abandonAudioFocusRequest((AudioFocusRequest) nm.f1966g.getValue());
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onStart(String str) {
    }
}
