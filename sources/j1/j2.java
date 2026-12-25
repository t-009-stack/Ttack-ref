package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j2 extends y2.q implements x3.w {

    /* renamed from: d0, reason: collision with root package name */
    public c0 f5021d0;

    /* renamed from: e0, reason: collision with root package name */
    public r8.e f5022e0;

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        int j9;
        int i10 = 0;
        if (this.f5021d0 != c0.P) {
            j9 = 0;
        } else {
            j9 = u4.a.j(j7);
        }
        if (this.f5021d0 == c0.Q) {
            i10 = u4.a.i(j7);
        }
        v3.c1 e = m0Var.e(u4.b.a(j9, u4.a.h(j7), i10, u4.a.g(j7)));
        int l10 = f2.e.l(e.P, u4.a.j(j7), u4.a.h(j7));
        int l11 = f2.e.l(e.Q, u4.a.i(j7), u4.a.g(j7));
        return p0Var.x0(l10, l11, d8.w.P, new o1(this, l10, e, l11, p0Var));
    }
}
