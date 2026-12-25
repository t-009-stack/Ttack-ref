package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final m2.e f621a = new m2.e(new h0[16]);

    /* renamed from: b, reason: collision with root package name */
    public final k2.j1 f622b = k2.s.x(Boolean.FALSE);

    /* renamed from: c, reason: collision with root package name */
    public long f623c = Long.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public final k2.j1 f624d = k2.s.x(Boolean.TRUE);

    public final void a(int i10, k2.r rVar) {
        int i11;
        boolean z3;
        rVar.d0(-318043801);
        if (rVar.i(this)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        if ((i12 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = k2.s.x(null);
                rVar.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            if (!((Boolean) this.f624d.getValue()).booleanValue() && !((Boolean) this.f622b.getValue()).booleanValue()) {
                rVar.c0(-151918981);
            } else {
                rVar.c0(-144841960);
                boolean i13 = rVar.i(this);
                Object Q2 = rVar.Q();
                if (i13 || Q2 == fVar) {
                    Q2 = new f(z0Var, this, (h8.c) null);
                    rVar.m0(Q2);
                }
                k2.s.h(this, rVar, (r8.e) Q2);
            }
            rVar.q(false);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a9.v(this, i10, 2);
        }
    }
}
