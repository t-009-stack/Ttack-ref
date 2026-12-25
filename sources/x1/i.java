package x1;

import a1.p1;
import android.content.Context;
import c8.a0;
import com.oxprobabillity.hardtack.j2;
import com.oxprobabillity.hardtack.jp;
import com.oxprobabillity.hardtack.q2;
import com.oxprobabillity.hardtack.zl;
import d2.c0;
import j1.q;
import j1.u1;
import k2.r;
import k2.s;
import k2.t1;
import n1.x;
import y2.o;
import y3.k0;
import y4.z;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final z f9248a = new z(14, true);

    public static final void a(v1.g gVar, v1.c cVar, r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        r rVar2;
        rVar.d0(1904307118);
        if (rVar.g(gVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if (rVar.i(cVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i14 = i13 | i12;
        boolean z10 = false;
        if ((i14 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i14 & 1, z3)) {
            rVar.c0(-1009482584);
            Context context = (Context) rVar.k(k0.f9746b);
            rVar.q(false);
            boolean i15 = rVar.i(cVar);
            if ((i14 & 14) == 4) {
                z10 = true;
            }
            boolean i16 = i15 | z10 | rVar.i(context);
            Object Q = rVar.Q();
            if (i16 || Q == k2.m.f5607a) {
                Q = new q2(cVar, context, gVar, 23);
                rVar.m0(Q);
            }
            rVar2 = rVar;
            e1.g.b(null, null, (r8.c) Q, rVar2, 0, 3);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new x(gVar, cVar, i10, 5);
        }
    }

    public static final void b(final int i10, final long j7, r rVar, final int i11) {
        final int i12;
        int i13;
        boolean z3;
        t1 u10;
        r8.e eVar;
        boolean z10;
        int i14;
        int i15;
        rVar.d0(-1240244237);
        if ((i11 & 6) == 0) {
            i12 = i10;
            if (rVar.e(i12)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i13 = i11 | i15;
        } else {
            i12 = i10;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            if (rVar.f(j7)) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i13 |= i14;
        }
        boolean z11 = true;
        if ((i13 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i13 & 1, z3)) {
            Context context = (Context) rVar.k(k0.f9746b);
            boolean g5 = rVar.g(context);
            if ((i13 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z12 = z10 | g5;
            Object Q = rVar.Q();
            Object obj = k2.m.f5607a;
            if (z12 || Q == obj) {
                Q = Integer.valueOf(context.obtainStyledAttributes(new int[]{i12}).getResourceId(0, -1));
                rVar.m0(Q);
            }
            int intValue = ((Number) Q).intValue();
            if (intValue == -1) {
                u10 = rVar.u();
                if (u10 != null) {
                    final int i16 = 1;
                    eVar = new r8.e() { // from class: x1.h
                        @Override // r8.e
                        public final Object e(Object obj2, Object obj3) {
                            int i17 = i16;
                            r rVar2 = (r) obj2;
                            ((Integer) obj3).getClass();
                            switch (i17) {
                                case 0:
                                    i.b(i12, j7, rVar2, s.G(i11 | 1));
                                    break;
                                default:
                                    i.b(i12, j7, rVar2, s.G(i11 | 1));
                                    break;
                            }
                            return a0.f1343a;
                        }
                    };
                    u10.f5679d = eVar;
                }
                return;
            }
            j3.b D = g0.d.D(intValue, rVar);
            if ((i13 & 112) != 32) {
                z11 = false;
            }
            Object Q2 = rVar.Q();
            if (z11 || Q2 == obj) {
                if (j7 == 16) {
                    Q2 = null;
                } else {
                    Q2 = new f3.m(j7, 5);
                }
                rVar.m0(Q2);
            }
            q.a(c3.h.f(u1.m(o.f9663a, e1.e.f3029j), D, null, v3.h.f9028b, 0.0f, (f3.m) Q2, 22), rVar, 0);
        } else {
            rVar.W();
        }
        u10 = rVar.u();
        if (u10 != null) {
            final int i17 = 0;
            eVar = new r8.e() { // from class: x1.h
                @Override // r8.e
                public final Object e(Object obj2, Object obj3) {
                    int i172 = i17;
                    r rVar2 = (r) obj2;
                    ((Integer) obj3).getClass();
                    switch (i172) {
                        case 0:
                            i.b(i10, j7, rVar2, s.G(i11 | 1));
                            break;
                        default:
                            i.b(i10, j7, rVar2, s.G(i11 | 1));
                            break;
                    }
                    return a0.f1343a;
                }
            };
            u10.f5679d = eVar;
        }
    }

    public static final void c(v1.g gVar, z1.e eVar, r8.a aVar, r rVar, int i10) {
        int i11;
        boolean z3;
        boolean z10;
        int i12;
        boolean i13;
        int i14;
        boolean i15;
        int i16;
        rVar.d0(-2040393164);
        if ((i10 & 6) == 0) {
            if ((i10 & 8) == 0) {
                i15 = rVar.g(gVar);
            } else {
                i15 = rVar.i(gVar);
            }
            if (i15) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i11 = i16 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i10 & 64) == 0) {
                i13 = rVar.g(eVar);
            } else {
                i13 = rVar.i(eVar);
            }
            if (i13) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i11 |= i14;
        }
        if ((i10 & 384) == 0) {
            if (rVar.i(aVar)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i11 |= i12;
        }
        boolean z11 = false;
        if ((i11 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i11 & 1, z3)) {
            if ((i11 & 112) != 32 && ((i11 & 64) == 0 || !rVar.g(eVar))) {
                z10 = false;
            } else {
                z10 = true;
            }
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (z10 || Q == fVar) {
                Q = new k(new p1(17, new zl(25, eVar, aVar)));
                rVar.m0(Q);
            }
            k kVar = (k) Q;
            if ((i11 & 14) == 4 || ((i11 & 8) != 0 && rVar.i(gVar))) {
                z11 = true;
            }
            Object Q2 = rVar.Q();
            if (z11 || Q2 == fVar) {
                Q2 = new jp(25, gVar);
                rVar.m0(Q2);
            }
            y4.l.a(kVar, (r8.a) Q2, f9248a, s2.i.c(1315155414, new x(4, eVar, gVar), rVar), rVar, 3456, 0);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new j2(gVar, eVar, aVar, i10);
        }
    }

    public static final void d(y2.r rVar, s2.d dVar, r rVar2, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        rVar2.d0(1392105195);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i11 = i13 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.i(dVar)) {
                i12 = 32;
            } else {
                i12 = 16;
            }
            i11 |= i12;
        }
        if ((i11 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            f2.d.f(rVar, z1.g.f10580a, dVar, rVar2, ((i11 << 6) & 7168) | (i11 & 14) | 432);
        } else {
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new c0(rVar, dVar, i10, 3, (byte) 0);
        }
    }
}
