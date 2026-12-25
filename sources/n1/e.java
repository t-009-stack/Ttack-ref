package n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public d f6736a;

    /* renamed from: b, reason: collision with root package name */
    public d9.p f6737b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return false;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new d(this);
    }

    @Override // x3.w0
    public final /* bridge */ /* synthetic */ void h(y2.q qVar) {
    }

    public final int hashCode() {
        return 234;
    }

    public final Object i(j8.c cVar) {
        d9.p pVar = this.f6737b;
        if (pVar == null) {
            pVar = new d9.p();
            this.f6737b = pVar;
            d dVar = this.f6736a;
            if (dVar != null && dVar.f9666c0) {
                dVar.O0();
            }
        }
        Object z3 = pVar.z(cVar);
        if (z3 == i8.a.P) {
            return z3;
        }
        return c8.a0.f1343a;
    }
}
