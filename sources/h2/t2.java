package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t2 {

    /* renamed from: a, reason: collision with root package name */
    public static final t2 f4377a = new Object();

    public final void a(b1.e2 e2Var, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(1565826668);
        if (rVar.g(e2Var)) {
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
            f2.g.a((r8.a) e2Var.P, (y4.t) e2Var.R, s2.i.c(1163527043, new x0(2, e2Var), rVar), rVar, 384);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a8.t(this, e2Var, i10, 26);
        }
    }
}
