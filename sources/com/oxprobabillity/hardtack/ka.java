package com.oxprobabillity.hardtack;

import android.os.VibrationEffect;
import android.os.Vibrator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class ka {

    /* renamed from: a, reason: collision with root package name */
    public static final c8.o f1869a = z.c.I(new g9(5));

    public static void a(int i10) {
        try {
            Vibrator vibrator = (Vibrator) f1869a.getValue();
            if (vibrator != null) {
                if (!vibrator.hasVibrator()) {
                    vibrator = null;
                }
                if (vibrator != null) {
                    vibrator.vibrate(VibrationEffect.createPredefined(i10));
                }
            }
        } catch (Throwable th) {
            za.b.d(th);
        }
    }
}
