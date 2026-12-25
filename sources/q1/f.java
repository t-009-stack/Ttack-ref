package q1;

import android.view.autofill.AutofillValue;
import com.oxprobabillity.hardtack.jp;
import com.oxprobabillity.hardtack.w4;
import d1.y;
import f4.a0;
import f4.j;
import f4.m;
import f4.v;
import f4.x;
import f4.z;
import h1.k;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends y {
    public boolean C0;
    public r8.c D0;
    public final jp E0;

    public f(boolean z3, k kVar, boolean z10, j jVar, r8.c cVar) {
        super(kVar, null, false, z10, null, jVar, new w4(1, cVar, z3));
        this.C0 = z3;
        this.D0 = cVar;
        this.E0 = new jp(15, this);
    }

    @Override // d1.f
    public final void R0(a0 a0Var) {
        h4.a aVar;
        if (this.C0) {
            aVar = h4.a.P;
        } else {
            aVar = h4.a.Q;
        }
        y8.d[] dVarArr = x.f3704a;
        z zVar = v.J;
        y8.d[] dVarArr2 = x.f3704a;
        y8.d dVar = dVarArr2[25];
        a0Var.a(zVar, aVar);
        z zVar2 = v.f3693r;
        y8.d dVar2 = dVarArr2[9];
        a0Var.a(zVar2, z2.k.f10588b);
        z2.f fVar = new z2.f(AutofillValue.forToggle(this.C0));
        z zVar3 = v.f3694s;
        y8.d dVar3 = dVarArr2[10];
        a0Var.a(zVar3, fVar);
        a0Var.a(m.f3643h, new f4.a(null, new i2.a0(a0Var, 1)));
    }
}
