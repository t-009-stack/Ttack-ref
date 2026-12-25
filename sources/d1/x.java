package d1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x implements r8.f {
    public final /* synthetic */ b1 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ f4.j S;
    public final /* synthetic */ r8.a T;

    public x(b1 b1Var, boolean z3, String str, f4.j jVar, r8.a aVar) {
        this.P = b1Var;
        this.Q = z3;
        this.R = str;
        this.S = jVar;
        this.T = aVar;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        k2.r rVar = (k2.r) obj2;
        ((Number) obj3).intValue();
        rVar.c0(-1525724089);
        Object Q = rVar.Q();
        if (Q == k2.m.f5607a) {
            Q = new h1.k();
            rVar.m0(Q);
        }
        h1.k kVar = (h1.k) Q;
        y2.r e = y0.a(y2.o.f9663a, kVar, this.P).e(new v(kVar, null, false, this.Q, this.R, this.S, this.T));
        rVar.q(false);
        return e;
    }
}
