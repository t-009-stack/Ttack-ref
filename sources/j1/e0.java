package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 extends y2.q implements x3.w {

    /* renamed from: d0, reason: collision with root package name */
    public c0 f4958d0;

    /* renamed from: e0, reason: collision with root package name */
    public float f4959e0;

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        int j9;
        int h6;
        int i10;
        int i11;
        if (u4.a.d(j7) && this.f4958d0 != c0.P) {
            int round = Math.round(u4.a.h(j7) * this.f4959e0);
            int j10 = u4.a.j(j7);
            j9 = u4.a.h(j7);
            if (round < j10) {
                round = j10;
            }
            if (round <= j9) {
                j9 = round;
            }
            h6 = j9;
        } else {
            j9 = u4.a.j(j7);
            h6 = u4.a.h(j7);
        }
        if (u4.a.c(j7) && this.f4958d0 != c0.Q) {
            int round2 = Math.round(u4.a.g(j7) * this.f4959e0);
            int i12 = u4.a.i(j7);
            i10 = u4.a.g(j7);
            if (round2 < i12) {
                round2 = i12;
            }
            if (round2 <= i10) {
                i10 = round2;
            }
            i11 = i10;
        } else {
            int i13 = u4.a.i(j7);
            int g5 = u4.a.g(j7);
            i10 = i13;
            i11 = g5;
        }
        v3.c1 e = m0Var.e(u4.b.a(j9, h6, i10, i11));
        return p0Var.x0(e.P, e.Q, d8.w.P, new c2.q(e, 6));
    }
}
