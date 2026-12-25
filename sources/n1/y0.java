package n1;

import f1.n1;
import x3.v1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y0 extends y2.q implements v1 {

    /* renamed from: d0, reason: collision with root package name */
    public r8.a f6805d0;

    /* renamed from: e0, reason: collision with root package name */
    public u0 f6806e0;

    /* renamed from: f0, reason: collision with root package name */
    public n1 f6807f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f6808g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f6809h0;

    /* renamed from: i0, reason: collision with root package name */
    public f4.k f6810i0;

    /* renamed from: j0, reason: collision with root package name */
    public final w0 f6811j0 = new w0(this, 0);

    /* renamed from: k0, reason: collision with root package name */
    public w0 f6812k0;

    public y0(r8.a aVar, u0 u0Var, n1 n1Var, boolean z3, boolean z10) {
        this.f6805d0 = aVar;
        this.f6806e0 = u0Var;
        this.f6807f0 = n1Var;
        this.f6808g0 = z3;
        this.f6809h0 = z10;
        O0();
    }

    @Override // x3.v1
    public final void D(f4.a0 a0Var) {
        f4.x.j(a0Var);
        a0Var.a(f4.v.M, this.f6811j0);
        if (this.f6807f0 == n1.P) {
            f4.k kVar = this.f6810i0;
            if (kVar != null) {
                f4.z zVar = f4.v.f3697v;
                y8.d dVar = f4.x.f3704a[13];
                a0Var.a(zVar, kVar);
            } else {
                s8.j.k("scrollAxisRange");
                throw null;
            }
        } else {
            f4.k kVar2 = this.f6810i0;
            if (kVar2 != null) {
                f4.z zVar2 = f4.v.f3696u;
                y8.d dVar2 = f4.x.f3704a[12];
                a0Var.a(zVar2, kVar2);
            } else {
                s8.j.k("scrollAxisRange");
                throw null;
            }
        }
        w0 w0Var = this.f6812k0;
        if (w0Var != null) {
            a0Var.a(f4.m.f3641f, new f4.a(null, w0Var));
        }
        a0Var.a(f4.m.C, new f4.a(null, new a1.h(11, new x0(this, 2))));
        f4.d c10 = this.f6806e0.c();
        f4.z zVar3 = f4.v.f3681f;
        y8.d dVar3 = f4.x.f3704a[23];
        a0Var.a(zVar3, c10);
    }

    @Override // y2.q
    public final boolean D0() {
        return false;
    }

    public final void O0() {
        w0 w0Var;
        this.f6810i0 = new f4.k(new x0(this, 0), new x0(this, 1), this.f6809h0);
        if (this.f6808g0) {
            w0Var = new w0(this, 1);
        } else {
            w0Var = null;
        }
        this.f6812k0 = w0Var;
    }
}
