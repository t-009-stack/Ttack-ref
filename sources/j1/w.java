package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static final x f5078a = new x(j.f5013c, y2.c.f9650b0);

    public static final x a(i iVar, y2.h hVar, k2.r rVar, int i10) {
        boolean z3;
        if (s8.j.b(iVar, j.f5013c) && hVar.equals(y2.c.f9650b0)) {
            rVar.c0(-1446604504);
            rVar.q(false);
            return f5078a;
        }
        rVar.c0(-1446550657);
        boolean z10 = true;
        if ((((i10 & 14) ^ 6) > 4 && rVar.g(iVar)) || (i10 & 6) == 4) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((((i10 & 112) ^ 48) <= 32 || !rVar.g(hVar)) && (i10 & 48) != 32) {
            z10 = false;
        }
        boolean z11 = z3 | z10;
        Object Q = rVar.Q();
        if (z11 || Q == k2.m.f5607a) {
            Q = new x(iVar, hVar);
            rVar.m0(Q);
        }
        x xVar = (x) Q;
        rVar.q(false);
        return xVar;
    }
}
