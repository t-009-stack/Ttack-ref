package x1;

import a1.p1;
import y4.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k implements y {
    public final p1 P;
    public u4.l Q;
    public u4.m R;
    public u4.l S;
    public u4.j T;

    public k(p1 p1Var) {
        this.P = p1Var;
    }

    @Override // y4.y
    public final long t(u4.k kVar, long j7, u4.m mVar, long j9) {
        boolean a10;
        u4.j jVar = this.T;
        if (jVar != null) {
            u4.l lVar = this.Q;
            boolean z3 = false;
            if (lVar == null) {
                a10 = false;
            } else {
                a10 = u4.l.a(lVar.f8678a, j7);
            }
            if (a10 && this.R == mVar) {
                u4.l lVar2 = this.S;
                if (lVar2 != null) {
                    z3 = u4.l.a(lVar2.f8678a, j9);
                }
                if (z3) {
                    return jVar.f8673a;
                }
            }
        }
        long t3 = this.P.t(kVar, j7, mVar, j9);
        this.Q = new u4.l(j7);
        this.R = mVar;
        this.S = new u4.l(j9);
        this.T = new u4.j(t3);
        return t3;
    }
}
