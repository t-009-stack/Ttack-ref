package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f4343a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final float f4344b;

    /* renamed from: c, reason: collision with root package name */
    public static final float f4345c;

    /* renamed from: d, reason: collision with root package name */
    public static final float f4346d;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, h2.s] */
    static {
        j2.r rVar = j2.t.f5394a;
        float f10 = j2.t.e;
        f4344b = 640;
        f4345c = 56;
        f4346d = 125;
    }

    public final void a(y2.r rVar, float f10, float f11, f3.o0 o0Var, long j7, k2.r rVar2, final int i10) {
        boolean z3;
        final y2.r rVar3;
        final float f12;
        final float f13;
        final f3.o0 o0Var2;
        final long j9;
        long c10;
        float f14;
        float f15;
        f3.o0 o0Var3;
        y2.r rVar4;
        rVar2.d0(-1364277227);
        int i11 = i10 | 9654;
        if ((i11 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
                rVar4 = rVar;
                f14 = f10;
                f15 = f11;
                o0Var3 = o0Var;
                c10 = j7;
            } else {
                float f16 = j2.t.f5397d;
                float f17 = j2.t.f5396c;
                r1.d dVar = ((l5) rVar2.k(m5.f4298a)).e;
                c10 = l0.c(j2.t.f5395b, rVar2);
                f14 = f16;
                f15 = f17;
                o0Var3 = dVar;
                rVar4 = y2.o.f9663a;
            }
            rVar2.r();
            String l10 = i2.h.l(2131623982, rVar2);
            y2.r B = j1.d.B(rVar4, 0.0f, p5.f4320a, 1);
            boolean g5 = rVar2.g(l10);
            Object Q = rVar2.Q();
            if (g5 || Q == k2.m.f5607a) {
                Q = new com.oxprobabillity.hardtack.x2(l10, 7);
                rVar2.m0(Q);
            }
            long j10 = c10;
            r6.a(f4.p.b(B, false, (r8.c) Q), o0Var3, j10, 0L, 0.0f, 0.0f, s2.i.c(-1039573072, new r(f14, f15), rVar2), rVar2, 12582912, 120);
            o0Var2 = o0Var3;
            j9 = j10;
            rVar3 = rVar4;
            f12 = f14;
            f13 = f15;
        } else {
            rVar2.W();
            rVar3 = rVar;
            f12 = f10;
            f13 = f11;
            o0Var2 = o0Var;
            j9 = j7;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(rVar3, f12, f13, o0Var2, j9, i10) { // from class: h2.q
                public final /* synthetic */ y2.r Q;
                public final /* synthetic */ float R;
                public final /* synthetic */ float S;
                public final /* synthetic */ f3.o0 T;
                public final /* synthetic */ long U;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(196609);
                    s.this.a(this.Q, this.R, this.S, this.T, this.U, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }
}
