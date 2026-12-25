package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements v1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f3390a;

    public l(m mVar) {
        this.f3390a = mVar;
    }

    @Override // f1.v1
    public final float a(float f10) {
        boolean z3;
        if (Float.isNaN(f10)) {
            return 0.0f;
        }
        m mVar = this.f3390a;
        float floatValue = ((Number) mVar.f3391a.g(Float.valueOf(f10))).floatValue();
        k2.j1 j1Var = mVar.e;
        boolean z10 = false;
        if (floatValue > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        j1Var.setValue(Boolean.valueOf(z3));
        k2.j1 j1Var2 = mVar.f3395f;
        if (floatValue < 0.0f) {
            z10 = true;
        }
        j1Var2.setValue(Boolean.valueOf(z10));
        return floatValue;
    }
}
