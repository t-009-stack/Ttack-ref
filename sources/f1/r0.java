package f1;

import com.oxprobabillity.hardtack.v7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r0 extends n0 {
    public r8.f A0;
    public r8.f B0;
    public boolean C0;

    /* renamed from: x0, reason: collision with root package name */
    public s0 f3447x0;

    /* renamed from: y0, reason: collision with root package name */
    public n1 f3448y0;

    /* renamed from: z0, reason: collision with root package name */
    public boolean f3449z0;

    @Override // f1.n0
    public final Object V0(m0 m0Var, m0 m0Var2) {
        s0 s0Var = this.f3447x0;
        d1.g1 g1Var = d1.g1.P;
        Object a10 = s0Var.a(new a1.e0(m0Var, this, (h8.c) null, 14), m0Var2);
        if (a10 == i8.a.P) {
            return a10;
        }
        return c8.a0.f1343a;
    }

    @Override // f1.n0
    public final void a1(long j7) {
        if (this.f9666c0 && !s8.j.b(this.A0, q0.f3432a)) {
            d9.z.r(C0(), null, d9.y.S, new v7(this, j7, null, 2), 1);
        }
    }

    @Override // f1.n0
    public final void b1(v vVar) {
        if (this.f9666c0 && !s8.j.b(this.B0, q0.f3433b)) {
            d9.z.r(C0(), null, d9.y.S, new a1.e0(this, vVar, (h8.c) null, 15), 1);
        }
    }

    @Override // f1.n0
    public final boolean g1() {
        return this.f3449z0;
    }
}
