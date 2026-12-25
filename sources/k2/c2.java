package k2;

import com.oxprobabillity.hardtack.zl;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c2 extends h8.a implements d9.v {
    public final /* synthetic */ x2.d Q;
    public final /* synthetic */ d2 R;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c2(x2.d r2, k2.d2 r3) {
        /*
            r1 = this;
            d9.u r0 = d9.u.P
            r1.Q = r2
            r1.R = r3
            r1.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.c2.<init>(x2.d, k2.d2):void");
    }

    @Override // d9.v
    public final void j(h8.h hVar, Throwable th) {
        x2.d dVar = this.Q;
        d2 d2Var = this.R;
        f2.b.H(th, new zl(28, dVar, d2Var));
        d9.v vVar = (d9.v) d2Var.P.C(d9.u.P);
        if (vVar != null) {
            vVar.j(hVar, th);
            return;
        }
        throw th;
    }
}
