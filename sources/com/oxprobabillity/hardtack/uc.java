package com.oxprobabillity.hardtack;

import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract /* synthetic */ class uc {
    public static /* synthetic */ WindowInsetsAnimation.Bounds i(Insets insets, Insets insets2) {
        return new WindowInsetsAnimation.Bounds(insets, insets2);
    }

    public static /* synthetic */ WindowInsetsAnimation j(int i10, Interpolator interpolator, long j7) {
        return new WindowInsetsAnimation(i10, interpolator, j7);
    }

    public static /* bridge */ /* synthetic */ WindowInsetsAnimation k(Object obj) {
        return (WindowInsetsAnimation) obj;
    }

    public static /* synthetic */ void m() {
    }

    public static /* bridge */ /* synthetic */ boolean t(Canvas canvas, float f10, float f11, float f12, float f13) {
        return canvas.quickReject(f10, f11, f12, f13);
    }

    public static /* bridge */ /* synthetic */ boolean u(Canvas canvas, Path path) {
        return canvas.quickReject(path);
    }

    public static /* bridge */ /* synthetic */ boolean v(Canvas canvas, RectF rectF) {
        return canvas.quickReject(rectF);
    }
}
