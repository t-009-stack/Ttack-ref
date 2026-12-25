package o1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i implements f1.d {

    /* renamed from: b, reason: collision with root package name */
    public final b f6991b;

    /* renamed from: c, reason: collision with root package name */
    public final f1.d f6992c;

    public i(b bVar, f1.d dVar) {
        this.f6991b = bVar;
        this.f6992c = dVar;
    }

    @Override // f1.d
    public final float a(float f10, float f11, float f12) {
        float a10 = this.f6992c.a(f10, f11, f12);
        boolean z3 = false;
        if (f10 <= 0.0f ? f10 + f11 <= 0.0f : f10 + f11 > f12) {
            z3 = true;
        }
        float abs = Math.abs(a10);
        b bVar = this.f6991b;
        if (abs != 0.0f && z3) {
            float f13 = bVar.f6948f * (-1);
            while (a10 > 0.0f && f13 < a10) {
                f13 += bVar.o();
            }
            while (a10 < 0.0f && f13 > a10) {
                f13 -= bVar.o();
            }
            return f13;
        }
        if (Math.abs(bVar.f6948f) < 1.0E-6d) {
            return 0.0f;
        }
        float f14 = bVar.f6948f * (-1.0f);
        if (((Boolean) bVar.G.getValue()).booleanValue()) {
            f14 += bVar.o();
        }
        return f2.e.k(f14, -f12, f12);
    }
}
