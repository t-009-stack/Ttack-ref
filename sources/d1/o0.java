package d1;

import android.content.Context;
import android.widget.EdgeEffect;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o0 extends EdgeEffect {

    /* renamed from: a, reason: collision with root package name */
    public final float f2567a;

    /* renamed from: b, reason: collision with root package name */
    public float f2568b;

    public o0(Context context) {
        super(context);
        this.f2567a = f2.d.a(context).P * 1;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i10) {
        this.f2568b = 0.0f;
        super.onAbsorb(i10);
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f10, float f11) {
        this.f2568b = 0.0f;
        super.onPull(f10, f11);
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        this.f2568b = 0.0f;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f10) {
        this.f2568b = 0.0f;
        super.onPull(f10);
    }
}
