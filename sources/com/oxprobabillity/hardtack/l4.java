package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class l4 implements r8.f {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ l4(Object obj, boolean z3, int i10) {
        this.P = i10;
        this.R = obj;
        this.Q = z3;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        long j7;
        boolean z3;
        String F1;
        boolean z10;
        String str;
        String F12;
        int i10 = this.P;
        int i11 = 2;
        c8.a0 a0Var = c8.a0.f1343a;
        k2.f fVar = k2.m.f5607a;
        boolean z11 = false;
        final boolean z12 = this.Q;
        Object obj4 = this.R;
        int i12 = 1;
        switch (i10) {
            case 0:
                String str2 = (String) obj4;
                k2.r rVar = (k2.r) obj2;
                int intValue = ((Integer) obj3).intValue();
                s8.j.f("$this$TextButton", (j1.q1) obj);
                if ((intValue & 17) != 16) {
                    z11 = true;
                }
                if (rVar.T(intValue & 1, z11)) {
                    i4.p0 j9 = q8.j(20, q8.f2059b);
                    mh b10 = pn.b();
                    if (z12) {
                        j7 = b10.f1931j;
                    } else {
                        j7 = b10.f1930i;
                    }
                    w5.Q(str2, j9, j7, null, 0, null, false, 0.0f, rVar, 0, 248);
                } else {
                    rVar.W();
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                a aVar = (a) obj4;
                k2.r rVar2 = (k2.r) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                s8.j.f("$this$Card", (j1.y) obj);
                if ((intValue2 & 17) != 16) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar2.T(intValue2 & 1, z3)) {
                    e9.i0(aVar.a(), y2.o.f9663a, rVar2, 384, 2);
                    j1.d.c(null, j1.j.g(8), j1.j.g(6), null, 0, 0, s2.i.c(1987581656, new b2.k(i12, aVar), rVar2), rVar2, 1573296);
                    if (z12) {
                        rVar2.c0(268033880);
                        k2.j1 j1Var = l8.f1892a;
                        boolean b11 = s8.j.b(l8.e(), aVar.a().f1994a);
                        if (b11) {
                            F1 = e9.F1("In use", new Object[0], null, null, 28);
                        } else {
                            F1 = e9.F1("Use this one", new Object[0], null, null, 28);
                        }
                        String str3 = F1;
                        boolean z13 = !b11;
                        boolean g5 = rVar2.g(aVar);
                        Object Q = rVar2.Q();
                        if (g5 || Q == fVar) {
                            Q = new a0.a(13, aVar);
                            rVar2.m0(Q);
                        }
                        w5.y(str3, null, true, z13, null, (r8.a) Q, rVar2, 384, 18);
                    } else {
                        rVar2.c0(268200133);
                    }
                    rVar2.q(false);
                } else {
                    rVar2.W();
                }
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                r9 r9Var = (r9) obj4;
                k2.r rVar3 = (k2.r) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                s8.j.f("$this$PageFrame", (j1.q1) obj);
                if ((intValue3 & 17) != 16) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar3.T(intValue3 & 1, z10)) {
                    if (z12) {
                        str = "bookmark.fill";
                    } else {
                        str = "bookmark";
                    }
                    if (z12) {
                        F12 = e9.F1("Remove bookmark", new Object[0], null, null, 28);
                    } else {
                        F12 = e9.F1("Bookmark", new Object[0], null, null, 28);
                    }
                    String str4 = F12;
                    long j10 = pn.b().f1930i;
                    boolean g10 = rVar3.g(r9Var);
                    Object Q2 = rVar3.Q();
                    if (g10 || Q2 == fVar) {
                        Q2 = new aa(r9Var, i12);
                        rVar3.m0(Q2);
                    }
                    w5.n(str, str4, j10, 0.0f, 0L, false, 0.0f, null, (r8.a) Q2, rVar3, 0, 248);
                    String F13 = e9.F1("Share", new Object[0], null, null, 28);
                    long j11 = pn.b().f1930i;
                    boolean g11 = rVar3.g(r9Var);
                    Object Q3 = rVar3.Q();
                    if (g11 || Q3 == fVar) {
                        Q3 = new aa(r9Var, i11);
                        rVar3.m0(Q3);
                    }
                    w5.n("square.and.arrow.up", F13, j11, 0.0f, 0L, false, 0.0f, null, (r8.a) Q3, rVar3, 6, 248);
                } else {
                    rVar3.W();
                }
                return a0Var;
            default:
                final r8.a aVar2 = (r8.a) obj4;
                y2.r rVar4 = (y2.r) obj;
                k2.r rVar5 = (k2.r) obj2;
                ((Integer) obj3).getClass();
                rVar5.c0(-196777734);
                final long j12 = ((d2.a2) rVar5.k(d2.b2.f2646a)).f2641a;
                boolean f10 = rVar5.f(j12) | rVar5.g(aVar2) | rVar5.h(z12);
                Object Q4 = rVar5.Q();
                if (f10 || Q4 == fVar) {
                    Q4 = new r8.c() { // from class: d2.f
                        @Override // r8.c
                        public final Object g(Object obj5) {
                            c3.d dVar = (c3.d) obj5;
                            return dVar.a(new a(aVar2, z12, f1.q(dVar, Float.intBitsToFloat((int) (dVar.P.c() >> 32)) / 2.0f), new f3.m(j12, 5)));
                        }
                    };
                    rVar5.m0(Q4);
                }
                y2.r d10 = c3.h.d(rVar4, (r8.c) Q4);
                rVar5.q(false);
                return d10;
        }
    }

    public /* synthetic */ l4(boolean z3, r9 r9Var) {
        this.P = 2;
        this.Q = z3;
        this.R = r9Var;
    }
}
