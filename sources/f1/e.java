package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements d {
    @Override // f1.d
    public final float a(float f10, float f11, float f12) {
        boolean z3;
        float abs = Math.abs((f11 + f10) - f10);
        if (abs <= f12) {
            z3 = true;
        } else {
            z3 = false;
        }
        float f13 = (0.3f * f12) - (0.0f * abs);
        float f14 = f12 - f13;
        if (z3 && f14 < abs) {
            f13 = f12 - abs;
        }
        return f10 - f13;
    }
}
