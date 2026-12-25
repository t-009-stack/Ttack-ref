package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f6 implements r8.f {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ f6(int i10, Object obj, Object obj2, boolean z3) {
        this.P = i10;
        this.R = obj;
        this.S = obj2;
        this.Q = z3;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                ((Number) obj3).intValue();
                a6.f4078a.a((h1.k) this.R, null, (u5) this.S, this.Q, 0L, (k2.r) obj2, 196608);
                return c8.a0.f1343a;
            default:
                y0.v vVar = (y0.v) obj;
                k2.r rVar = (k2.r) obj2;
                ((Number) obj3).intValue();
                y2.r m10 = j1.u1.m(y2.o.f9663a, j2.a0.f5098b);
                Object Q = rVar.Q();
                if (Q == k2.m.f5607a) {
                    Q = new z(15);
                    rVar.m0(Q);
                }
                y7.a(f4.p.b(m10, false, (r8.c) Q), y7.f4466a, s2.i.c(-99063847, new n3((g7) this.R, vVar, (l) this.S, this.Q), rVar), rVar, 432);
                return c8.a0.f1343a;
        }
    }
}
