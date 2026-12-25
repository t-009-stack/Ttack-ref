package q1;

import d1.b1;
import d1.y0;
import h1.k;
import k2.m;
import k2.r;
import y2.o;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements r8.f {
    public final /* synthetic */ b1 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ r8.a S;

    public b(b1 b1Var, boolean z3, boolean z10, r8.a aVar) {
        this.P = b1Var;
        this.Q = z3;
        this.R = z10;
        this.S = aVar;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        r rVar = (r) obj2;
        ((Number) obj3).intValue();
        rVar.c0(-1525724089);
        Object Q = rVar.Q();
        if (Q == m.f5607a) {
            Q = new k();
            rVar.m0(Q);
        }
        k kVar = (k) Q;
        y2.r e = y0.a(o.f9663a, kVar, this.P).e(new a(this.Q, kVar, null, this.R, this.S));
        rVar.q(false);
        return e;
    }
}
