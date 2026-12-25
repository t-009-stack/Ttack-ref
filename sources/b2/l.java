package b2;

import android.view.autofill.AutofillValue;
import i4.f0;
import i4.o0;
import n4.b0;
import s1.q0;
import x3.v1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l extends x3.k implements v1 {

    /* renamed from: f0, reason: collision with root package name */
    public b0 f739f0;

    /* renamed from: g0, reason: collision with root package name */
    public n4.v f740g0;

    /* renamed from: h0, reason: collision with root package name */
    public q0 f741h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f742i0;

    /* renamed from: j0, reason: collision with root package name */
    public n4.p f743j0;

    /* renamed from: k0, reason: collision with root package name */
    public d2.v1 f744k0;

    /* renamed from: l0, reason: collision with root package name */
    public n4.j f745l0;

    /* renamed from: m0, reason: collision with root package name */
    public d3.v f746m0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void R0(q0 q0Var, String str, boolean z3) {
        if (!z3) {
            return;
        }
        n4.a0 a0Var = q0Var.e;
        s1.v vVar = q0Var.f8414v;
        if (a0Var != null) {
            n4.v p5 = q0Var.f8397d.p(z.c.K(new Object(), new n4.a(str, 1)));
            a0Var.a(null, p5);
            vVar.g(p5);
        } else {
            int length = str.length();
            vVar.g(new n4.v(f0.b(length, length), 4, str));
        }
    }

    @Override // x3.v1
    public final void D(f4.a0 a0Var) {
        i4.g gVar = this.f740g0.f6871a;
        y8.d[] dVarArr = f4.x.f3704a;
        f4.z zVar = f4.v.E;
        y8.d[] dVarArr2 = f4.x.f3704a;
        y8.d dVar = dVarArr2[18];
        a0Var.a(zVar, gVar);
        i4.g gVar2 = this.f739f0.f6822a;
        f4.z zVar2 = f4.v.F;
        y8.d dVar2 = dVarArr2[19];
        a0Var.a(zVar2, gVar2);
        long j7 = this.f740g0.f6872b;
        f4.z zVar3 = f4.v.G;
        y8.d dVar3 = dVarArr2[20];
        a0Var.a(zVar3, new o0(j7));
        f4.z zVar4 = f4.v.f3693r;
        y8.d dVar4 = dVarArr2[9];
        a0Var.a(zVar4, z2.k.f10587a);
        z2.f fVar = new z2.f(AutofillValue.forText(this.f740g0.f6871a));
        f4.z zVar5 = f4.v.f3694s;
        y8.d dVar5 = dVarArr2[10];
        a0Var.a(zVar5, fVar);
        int i10 = 0;
        a0Var.a(f4.m.f3643h, new f4.a(null, new j(this, i10)));
        int i11 = this.f745l0.f6850d;
        if (i11 == 6) {
            z2.m.f10593a.getClass();
            z2.e eVar = z2.l.f10591c;
            f4.z zVar6 = f4.v.f3692q;
            y8.d dVar6 = dVarArr2[8];
            a0Var.a(zVar6, eVar);
        } else if (i11 == 7 || i11 == 8) {
            z2.m.f10593a.getClass();
            z2.e eVar2 = z2.l.f10590b;
            f4.z zVar7 = f4.v.f3692q;
            y8.d dVar7 = dVarArr2[8];
            a0Var.a(zVar7, eVar2);
        } else if (i11 == 4) {
            z2.m.f10593a.getClass();
            z2.e eVar3 = z2.l.f10592d;
            f4.z zVar8 = f4.v.f3692q;
            y8.d dVar8 = dVarArr2[8];
            a0Var.a(zVar8, eVar3);
        }
        if (!this.f742i0) {
            a0Var.a(f4.v.f3684i, c8.a0.f1343a);
        }
        boolean z3 = this.f742i0;
        f4.z zVar9 = f4.v.N;
        y8.d dVar9 = dVarArr2[26];
        a0Var.a(zVar9, Boolean.valueOf(z3));
        f4.x.a(a0Var, new j(this, 1));
        int i12 = 2;
        if (z3) {
            a0Var.a(f4.m.f3646k, new f4.a(null, new j(this, i12)));
            a0Var.a(f4.m.f3650o, new f4.a(null, new j(this, a0Var)));
        }
        a0Var.a(f4.m.f3645j, new f4.a(null, new k(i10, this)));
        int i13 = this.f745l0.e;
        i iVar = new i(this, 6);
        a0Var.a(f4.v.H, new n4.i(i13));
        a0Var.a(f4.m.f3651p, new f4.a(null, iVar));
        a0Var.a(f4.m.f3638b, new f4.a(null, new i(this, 7)));
        a0Var.a(f4.m.f3639c, new f4.a(null, new i(this, 1)));
        if (!o0.c(this.f740g0.f6872b)) {
            a0Var.a(f4.m.f3652q, new f4.a(null, new i(this, 2)));
            if (this.f742i0) {
                a0Var.a(f4.m.f3653r, new f4.a(null, new i(this, 3)));
            }
        }
        if (this.f742i0) {
            a0Var.a(f4.m.f3654s, new f4.a(null, new i(this, 5)));
        }
    }

    @Override // x3.v1
    public final boolean j0() {
        return true;
    }
}
