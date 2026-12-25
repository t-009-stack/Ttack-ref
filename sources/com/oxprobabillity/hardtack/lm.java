package com.oxprobabillity.hardtack;

import android.speech.tts.TextToSpeech;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class lm implements TextToSpeech.OnInitListener {
    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public final void onInit(int i10) {
        boolean z3;
        HardtackApp hardtackApp = h7.f1717a;
        if (i10 == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        d9.z.r(h7.f1718b, null, null, new n(z3, null, 1), 3);
    }
}
