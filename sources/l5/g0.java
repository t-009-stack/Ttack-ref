package l5;

import android.view.animation.Interpolator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f6199a;

    /* renamed from: b, reason: collision with root package name */
    public float f6200b;

    /* renamed from: c, reason: collision with root package name */
    public final Interpolator f6201c;

    /* renamed from: d, reason: collision with root package name */
    public final long f6202d;

    public g0(int i10, Interpolator interpolator, long j7) {
        this.f6199a = i10;
        this.f6201c = interpolator;
        this.f6202d = j7;
    }

    public float a() {
        return 1.0f;
    }

    public long b() {
        return this.f6202d;
    }

    public float c() {
        Interpolator interpolator = this.f6201c;
        if (interpolator != null) {
            return interpolator.getInterpolation(this.f6200b);
        }
        return this.f6200b;
    }

    public int d() {
        return this.f6199a;
    }

    public void e(float f10) {
        this.f6200b = f10;
    }
}
