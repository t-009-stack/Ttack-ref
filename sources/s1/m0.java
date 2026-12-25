package s1;

import android.text.Spanned;
import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import b1.j2;
import com.oxprobabillity.hardtack.fl;
import com.oxprobabillity.hardtack.jp;
import com.oxprobabillity.hardtack.nj;
import com.oxprobabillity.hardtack.q2;
import com.oxprobabillity.hardtack.xa;
import com.oxprobabillity.hardtack.zl;
import com.oxprobabillity.hardtack.zn;
import d2.a2;
import d2.b2;
import d2.q1;
import d2.v1;
import h2.h6;
import j1.g2;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import k2.t1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class m0 {

    /* renamed from: a, reason: collision with root package name */
    public static final j0 f8369a = new j0(1);

    /* renamed from: b, reason: collision with root package name */
    public static final r3.a f8370b = new r3.a(1022);

    public static final y2.r A(y2.r rVar, i4.g gVar, i4.p0 p0Var, r8.c cVar, int i10, boolean z3, int i11, int i12, m4.o oVar, List list, r8.c cVar2, c2.k kVar, r8.c cVar3, d dVar) {
        if (kVar == null) {
            return rVar.e(y2.o.f9663a).e(new c2.p(gVar, p0Var, oVar, cVar, i10, z3, i11, i12, list, cVar2, dVar, cVar3));
        }
        return rVar.e(kVar.U).e(new c2.h(gVar, p0Var, oVar, cVar, i10, z3, i11, i12, list, cVar2, kVar, dVar));
    }

    public static final void B(int i10, int i11) {
        boolean z3;
        boolean z10 = false;
        if (i10 > 0 && i11 > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            i1.b.a("both minLines " + i10 + " and maxLines " + i11 + " must be greater than zero");
        }
        if (i10 <= i11) {
            z10 = true;
        }
        if (!z10) {
            i1.b.a("minLines " + i10 + " must be less than or equal to maxLines " + i11);
        }
    }

    public static final void a(final i4.g gVar, final y2.r rVar, final i4.p0 p0Var, final r8.c cVar, final int i10, final boolean z3, final int i11, final int i12, final Map map, k2.r rVar2, final int i13, final int i14) {
        int i15;
        int i16;
        int i17;
        boolean z10;
        int i18;
        c2.k kVar;
        boolean z11;
        boolean z12;
        boolean z13;
        int i19;
        boolean i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        k2.r rVar3 = rVar2;
        rVar3.d0(-1343466571);
        if ((i13 & 6) == 0) {
            if (rVar3.g(gVar)) {
                i30 = 4;
            } else {
                i30 = 2;
            }
            i15 = i30 | i13;
        } else {
            i15 = i13;
        }
        if ((i13 & 48) == 0) {
            if (rVar3.g(rVar)) {
                i29 = 32;
            } else {
                i29 = 16;
            }
            i15 |= i29;
        }
        if ((i13 & 384) == 0) {
            if (rVar3.g(p0Var)) {
                i28 = 256;
            } else {
                i28 = 128;
            }
            i15 |= i28;
        }
        if ((i13 & 3072) == 0) {
            if (rVar3.i(cVar)) {
                i27 = 2048;
            } else {
                i27 = 1024;
            }
            i15 |= i27;
        }
        if ((i13 & 24576) == 0) {
            i16 = i10;
            if (rVar3.e(i16)) {
                i26 = 16384;
            } else {
                i26 = 8192;
            }
            i15 |= i26;
        } else {
            i16 = i10;
        }
        if ((196608 & i13) == 0) {
            if (rVar3.h(z3)) {
                i25 = 131072;
            } else {
                i25 = 65536;
            }
            i15 |= i25;
        }
        if ((1572864 & i13) == 0) {
            if (rVar3.e(i11)) {
                i24 = 1048576;
            } else {
                i24 = 524288;
            }
            i15 |= i24;
        }
        if ((12582912 & i13) == 0) {
            if (rVar3.e(i12)) {
                i23 = 8388608;
            } else {
                i23 = 4194304;
            }
            i15 |= i23;
        }
        if ((100663296 & i13) == 0) {
            if (rVar3.i(map)) {
                i22 = 67108864;
            } else {
                i22 = 33554432;
            }
            i15 |= i22;
        }
        int i31 = i15 | 805306368;
        if ((i14 & 6) == 0) {
            if ((i14 & 8) == 0) {
                i20 = rVar3.g(null);
            } else {
                i20 = rVar3.i(null);
            }
            if (i20) {
                i21 = 4;
            } else {
                i21 = 2;
            }
            i17 = i14 | i21;
        } else {
            i17 = i14;
        }
        if ((i31 & 306783379) == 306783378 && (i17 & 3) == 2) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (rVar3.T(i31 & 1, z10)) {
            B(i12, i11);
            d2.h1 h1Var = (d2.h1) rVar3.k(d2.i1.f2697a);
            Object obj = k2.m.f5607a;
            if (h1Var != null) {
                rVar3.c0(1588268245);
                long j7 = ((a2) rVar3.k(b2.f2646a)).f2642b;
                Object[] objArr = {h1Var};
                i18 = i31;
                l0.a aVar = new l0.a(25, new k2.t(4, h1Var), new g2(16));
                boolean i32 = rVar3.i(h1Var);
                Object Q = rVar3.Q();
                if (!i32 && Q != obj) {
                    i19 = 0;
                } else {
                    i19 = 0;
                    Q = new k(h1Var, i19);
                    rVar3.m0(Q);
                }
                long longValue = ((Number) v2.m.e(objArr, aVar, (r8.a) Q, rVar3, i19)).longValue();
                boolean f10 = rVar3.f(longValue) | rVar3.g(h1Var) | rVar3.f(j7);
                Object Q2 = rVar3.Q();
                if (f10 || Q2 == obj) {
                    Q2 = new c2.k(longValue, h1Var, j7);
                    rVar3.m0(Q2);
                }
                kVar = (c2.k) Q2;
                rVar3.q(false);
            } else {
                i18 = i31;
                rVar3.c0(1588759409);
                rVar3.q(false);
                kVar = null;
            }
            c8.j jVar = c.f8290a;
            int length = gVar.Q.length();
            List list = gVar.P;
            if (list != null) {
                int size = list.size();
                for (int i33 = 0; i33 < size; i33++) {
                    i4.e eVar = (i4.e) list.get(i33);
                    if ((eVar.f4692a instanceof i4.i0) && "androidx.compose.foundation.text.inlineContent".equals(eVar.f4695d)) {
                        z11 = false;
                        if (i4.h.b(0, length, eVar.f4693b, eVar.f4694c)) {
                            z12 = true;
                            break;
                        }
                    }
                }
            }
            z11 = false;
            z12 = false;
            boolean C = g0.d.C(gVar);
            m4.o oVar = (m4.o) rVar3.k(y3.e1.f9702k);
            if (!z12 && !C) {
                rVar3.c0(1589006262);
                r.a(gVar, p0Var, oVar, null, rVar3, (i18 & 14) | 3072 | ((i18 >> 3) & 112));
                boolean z14 = z11;
                y2.r A = A(rVar, gVar, p0Var, cVar, i16, z3, i11, i12, oVar, null, null, kVar, null, null);
                b bVar = b.f8286c;
                int hashCode = Long.hashCode(rVar2.T);
                y2.r c10 = y2.a.c(rVar2, A);
                k2.o1 m10 = rVar2.m();
                x3.h.O.getClass();
                x3.f fVar = x3.g.f9317b;
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar);
                } else {
                    rVar2.p0();
                }
                k2.s.D(bVar, rVar2, x3.g.f9320f);
                k2.s.D(m10, rVar2, x3.g.e);
                k2.s.z(rVar2, x3.g.f9322h);
                k2.s.D(c10, rVar2, x3.g.f9319d);
                k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
                rVar2.q(true);
                rVar2.q(z14);
                rVar3 = rVar2;
            } else {
                c2.k kVar2 = kVar;
                boolean z15 = z11;
                rVar3.c0(1590022070);
                if ((i18 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = z15;
                }
                Object Q3 = rVar3.Q();
                if (z13 || Q3 == obj) {
                    Q3 = k2.s.x(gVar);
                    rVar3.m0(Q3);
                }
                k2.z0 z0Var = (k2.z0) Q3;
                i4.g gVar2 = (i4.g) z0Var.getValue();
                boolean g5 = rVar3.g(z0Var);
                Object Q4 = rVar3.Q();
                if (g5 || Q4 == obj) {
                    Q4 = new nj(z0Var, 11);
                    rVar3.m0(Q4);
                }
                int i34 = i18 << 6;
                i(rVar, gVar2, cVar, z12, map, p0Var, i10, z3, i11, i12, oVar, kVar2, (r8.c) Q4, rVar3, ((i18 >> 3) & 910) | ((i18 >> 12) & 57344) | ((i18 << 9) & 458752) | (3670016 & i34) | (29360128 & i34) | (234881024 & i34) | (i34 & 1879048192), ((i18 >> 21) & 896) | (57344 & (i17 << 12)));
                rVar3 = rVar3;
                rVar3.q(false);
            }
        } else {
            rVar3.W();
        }
        t1 u10 = rVar3.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: s1.n
                @Override // r8.e
                public final Object e(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    m0.a(i4.g.this, rVar, p0Var, cVar, i10, z3, i11, i12, map, (k2.r) obj2, k2.s.G(i13 | 1), k2.s.G(i14));
                    return c8.a0.f1343a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0222, code lost:
    
        if (r36.g(r30) == false) goto L136;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(final java.lang.String r28, y2.r r29, final i4.p0 r30, int r31, boolean r32, int r33, int r34, s1.d r35, k2.r r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 833
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s1.m0.b(java.lang.String, y2.r, i4.p0, int, boolean, int, int, s1.d, k2.r, int, int):void");
    }

    public static final void c(d2.d1 d1Var, s2.d dVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(-614342087);
        if (rVar.i(d1Var)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        if ((i12 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            rVar.c0(-1009319487);
            h8.c cVar = null;
            x1.g.b(y1.h.d(y1.h.c(new xa(d1Var, cVar, 11)), d1Var.f2656g, new d2.a1(d1Var, cVar, 0), null, new d2.f0(d1Var, 3)), dVar, rVar, 48);
            rVar.q(false);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new d2.g0(d1Var, dVar, i10, 1);
        }
    }

    public static final void d(v1 v1Var, s2.d dVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        y2.r d10;
        int i12;
        int i13;
        rVar.d0(1533506138);
        if ((i10 & 6) == 0) {
            if (rVar.i(v1Var)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i11 = i13 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.i(dVar)) {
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
        if (rVar.T(i11 & 1, z3)) {
            rVar.c0(-885604480);
            if (!v1Var.k()) {
                d10 = y2.o.f9663a;
            } else {
                h8.c cVar = null;
                int i14 = 0;
                d10 = y1.h.d(y1.h.c(new d2.o1(v1Var, cVar, 0)), v1Var.f2785x, new d2.a1(v1Var, cVar, 1), new d2.p1(v1Var, cVar, i14), new d2.n1(v1Var, i14));
            }
            x1.g.b(d10, dVar, rVar, i11 & 112);
            rVar.q(false);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new s(v1Var, dVar, i10, 0);
        }
    }

    public static final void e(d2.d1 d1Var, s2.d dVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(-954926513);
        if (rVar.i(d1Var)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        if ((i12 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            c(d1Var, dVar, rVar, i12 & 126);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new d2.g0(d1Var, dVar, i10, 2);
        }
    }

    public static final void f(v1 v1Var, s2.d dVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        rVar.d0(2080741862);
        if ((i10 & 6) == 0) {
            if (rVar.i(v1Var)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i11 = i13 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.i(dVar)) {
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
        if (rVar.T(i11 & 1, z3)) {
            d(v1Var, dVar, rVar, i11 & 126);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new s(v1Var, dVar, i10, 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:208:0x04a2, code lost:
    
        if (r17 > ((r0 != null ? r0.longValue() : 0) + 5000)) goto L245;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0457 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0666 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x06a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x06ea A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x071b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0753 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x078f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0805  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x082a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0846  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x084e  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0862 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x08cb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x08fd  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0911 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x098b  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x09b4  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x09c1  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0886  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0848  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x081c  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x076f  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x03d5  */
    /* JADX WARN: Type inference failed for: r0v82, types: [y2.r] */
    /* JADX WARN: Type inference failed for: r15v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r84v0, types: [k2.r] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(final n4.v r69, final r8.c r70, final y2.r r71, final i4.p0 r72, final n4.d0 r73, final r8.c r74, final h1.k r75, final f3.q0 r76, final boolean r77, final int r78, final int r79, final n4.j r80, final s1.o0 r81, final boolean r82, final s2.d r83, k2.r r84, final int r85, final int r86) {
        /*
            Method dump skipped, instructions count: 2619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s1.m0.g(n4.v, r8.c, y2.r, i4.p0, n4.d0, r8.c, h1.k, f3.q0, boolean, int, int, n4.j, s1.o0, boolean, s2.d, k2.r, int, int):void");
    }

    public static final void h(y2.r rVar, v1 v1Var, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        int i12;
        boolean z3;
        rVar2.d0(2036174316);
        if (rVar2.g(rVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if (rVar2.i(v1Var)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i14 = i13 | i12;
        if ((i14 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i14 & 1, z3)) {
            v3.n0 d10 = j1.q.d(y2.c.P, true);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, rVar);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(d10, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar2, x3.g.f9322h);
            k2.s.D(c10, rVar2, x3.g.f9319d);
            f(v1Var, dVar, rVar2, (i14 >> 3) & 126);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new com.oxprobabillity.hardtack.k(rVar, v1Var, dVar, i10, 10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [d8.v] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.util.List, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [k2.z0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r1v53, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v53, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r44v0, types: [k2.r] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
    public static final void i(final y2.r rVar, final i4.g gVar, final r8.c cVar, final boolean z3, final Map map, final i4.p0 p0Var, final int i10, final boolean z10, final int i11, final int i12, final m4.o oVar, final c2.k kVar, final r8.c cVar2, k2.r rVar2, final int i13, final int i14) {
        k1 k1Var;
        zl zlVar;
        int i15;
        c8.j jVar;
        nj njVar;
        ?? r11;
        Object obj;
        boolean z11;
        boolean z12;
        Object obj2;
        ?? r02;
        int i16;
        rVar2.d0(-2118572703);
        int i17 = (i13 & 6) == 0 ? (rVar2.g(rVar) ? 4 : 2) | i13 : i13;
        if ((i13 & 48) == 0) {
            i17 |= rVar2.g(gVar) ? 32 : 16;
        }
        if ((i13 & 384) == 0) {
            i17 |= rVar2.i(cVar) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            i17 |= rVar2.h(z3) ? 2048 : 1024;
        }
        if ((i13 & 24576) == 0) {
            i17 |= rVar2.i(map) ? 16384 : 8192;
        }
        if ((196608 & i13) == 0) {
            i17 |= rVar2.g(p0Var) ? 131072 : 65536;
        }
        if ((i13 & 1572864) == 0) {
            i17 |= rVar2.e(i10) ? 1048576 : 524288;
        }
        if ((i13 & 12582912) == 0) {
            i17 |= rVar2.h(z10) ? 8388608 : 4194304;
        }
        if ((i13 & 100663296) == 0) {
            i17 |= rVar2.e(i11) ? 67108864 : 33554432;
        }
        if ((i13 & 805306368) == 0) {
            i17 |= rVar2.e(i12) ? 536870912 : 268435456;
        }
        int i18 = (i14 & 6) == 0 ? (rVar2.i(oVar) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i18 |= rVar2.i(kVar) ? 32 : 16;
        }
        int i19 = i17;
        if ((i14 & 384) == 0) {
            i18 |= rVar2.i(null) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i18 |= rVar2.i(cVar2) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i18 |= (32768 & i14) == 0 ? rVar2.g(null) : rVar2.i(null) ? 16384 : 8192;
        }
        if (rVar2.T(i19 & 1, ((i19 & 306783379) == 306783378 && (i18 & 9363) == 9362) ? false : true)) {
            boolean C = g0.d.C(gVar);
            k2.f fVar = k2.m.f5607a;
            if (C) {
                rVar2.c0(145641571);
                boolean z13 = (i19 & 112) == 32;
                ?? Q = rVar2.Q();
                k1 k1Var2 = Q;
                if (z13 || Q == fVar) {
                    k1 k1Var3 = new k1(gVar);
                    rVar2.m0(k1Var3);
                    k1Var2 = k1Var3;
                }
                k1Var = k1Var2;
                rVar2.q(false);
            } else {
                rVar2.c0(145707228);
                rVar2.q(false);
                k1Var = null;
            }
            if (g0.d.C(gVar)) {
                rVar2.c0(145905443);
                boolean g5 = ((i19 & 112) == 32) | rVar2.g(k1Var);
                ?? Q2 = rVar2.Q();
                zl zlVar2 = Q2;
                if (g5 || Q2 == fVar) {
                    zl zlVar3 = new zl(21, k1Var, gVar);
                    rVar2.m0(zlVar3);
                    zlVar2 = zlVar3;
                }
                zlVar = zlVar2;
                rVar2.q(false);
            } else {
                rVar2.c0(146002721);
                boolean z14 = (i19 & 112) == 32;
                Object Q3 = rVar2.Q();
                Object obj3 = Q3;
                if (z14 || Q3 == fVar) {
                    jp jpVar = new jp(16, gVar);
                    rVar2.m0(jpVar);
                    obj3 = jpVar;
                }
                zlVar = (r8.a) obj3;
                rVar2.q(false);
            }
            r8.a aVar = zlVar;
            if (z3) {
                if (map != null) {
                    c8.j jVar2 = c.f8290a;
                    if (!map.isEmpty()) {
                        int length = gVar.Q.length();
                        List list = gVar.P;
                        if (list != null) {
                            i15 = i18;
                            r02 = new ArrayList(list.size());
                            int size = list.size();
                            int i20 = 0;
                            while (i20 < size) {
                                List list2 = list;
                                i4.e eVar = (i4.e) list.get(i20);
                                int i21 = size;
                                Object obj4 = eVar.f4692a;
                                int i22 = i20;
                                int i23 = eVar.f4694c;
                                int i24 = eVar.f4693b;
                                String str = eVar.f4695d;
                                if ((obj4 instanceof i4.i0) && "androidx.compose.foundation.text.inlineContent".equals(str) && i4.h.b(0, length, i24, i23)) {
                                    Object obj5 = eVar.f4692a;
                                    i16 = length;
                                    s8.j.d("null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation", obj5);
                                    r02.add(new i4.e(((i4.i0) obj5).f4745a, i24, i23, str));
                                } else {
                                    i16 = length;
                                }
                                i20 = i22 + 1;
                                size = i21;
                                list = list2;
                                length = i16;
                            }
                        } else {
                            i15 = i18;
                            r02 = d8.v.P;
                        }
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = r02.size();
                        for (int i25 = 0; i25 < size2; i25++) {
                            if (map.get(((i4.e) r02.get(i25)).f4692a) != null) {
                                throw new ClassCastException();
                            }
                        }
                        jVar = new c8.j(arrayList, arrayList2);
                        njVar = null;
                    }
                }
                i15 = i18;
                jVar = c.f8290a;
                njVar = null;
            } else {
                i15 = i18;
                njVar = null;
                jVar = new c8.j(null, null);
            }
            List list3 = (List) jVar.P;
            List list4 = (List) jVar.Q;
            if (z3) {
                rVar2.c0(146318828);
                Object Q4 = rVar2.Q();
                Object obj6 = Q4;
                if (Q4 == fVar) {
                    k2.j1 x10 = k2.s.x(njVar);
                    rVar2.m0(x10);
                    obj6 = x10;
                }
                rVar2.q(false);
                r11 = (k2.z0) obj6;
            } else {
                rVar2.c0(146406588);
                rVar2.q(false);
                r11 = njVar;
            }
            if (z3) {
                rVar2.c0(146499837);
                boolean g10 = rVar2.g(r11);
                ?? Q5 = rVar2.Q();
                nj njVar2 = Q5;
                if (g10 || Q5 == fVar) {
                    nj njVar3 = new nj(r11, 12);
                    rVar2.m0(njVar3);
                    njVar2 = njVar3;
                }
                njVar = njVar2;
                rVar2.q(false);
            } else {
                rVar2.c0(146571260);
                rVar2.q(false);
            }
            r8.c cVar3 = njVar;
            int i26 = (i19 >> 3) & 14;
            r.a(gVar, p0Var, oVar, list3, rVar2, ((i19 >> 12) & 112) | i26 | ((i15 << 6) & 896));
            i4.g gVar2 = (i4.g) aVar.a();
            boolean i27 = rVar2.i(k1Var) | ((i19 & 896) == 256);
            Object Q6 = rVar2.Q();
            Object obj7 = Q6;
            if (i27 || Q6 == fVar) {
                o oVar2 = new o(k1Var, cVar, 0);
                rVar2.m0(oVar2);
                obj7 = oVar2;
            }
            y2.r A = A(rVar, gVar2, p0Var, (r8.c) obj7, i10, z10, i11, i12, oVar, list3, cVar3, kVar, cVar2, null);
            if (!z3) {
                rVar2.c0(147750935);
                boolean i28 = rVar2.i(k1Var);
                Object Q7 = rVar2.Q();
                if (i28 || Q7 == fVar) {
                    z12 = false;
                    p pVar = new p(k1Var, false ? 1 : 0);
                    rVar2.m0(pVar);
                    obj2 = pVar;
                } else {
                    z12 = false;
                    obj2 = Q7;
                }
                obj = new h6(1, (r8.a) obj2);
                rVar2.q(z12);
            } else {
                rVar2.c0(147927697);
                boolean i29 = rVar2.i(k1Var);
                Object Q8 = rVar2.Q();
                Object obj8 = Q8;
                if (i29 || Q8 == fVar) {
                    p pVar2 = new p(k1Var, 1);
                    rVar2.m0(pVar2);
                    obj8 = pVar2;
                }
                r8.a aVar2 = (r8.a) obj8;
                boolean g11 = rVar2.g(r11);
                Object Q9 = rVar2.Q();
                Object obj9 = Q9;
                if (g11 || Q9 == fVar) {
                    zn znVar = new zn(r11, 8);
                    rVar2.m0(znVar);
                    obj9 = znVar;
                }
                l1 l1Var = new l1(0, aVar2, (r8.a) obj9);
                rVar2.q(false);
                obj = l1Var;
            }
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, A);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar2);
            } else {
                rVar2.p0();
            }
            k2.s.D(obj, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar2, x3.g.f9322h);
            k2.s.D(c10, rVar2, x3.g.f9319d);
            if (k1Var == null) {
                rVar2.c0(-433557001);
                z11 = false;
            } else {
                z11 = false;
                rVar2.c0(-291080374);
                k1Var.a(0, rVar2);
            }
            rVar2.q(z11);
            if (list4 == null) {
                rVar2.c0(-433506223);
            } else {
                rVar2.c0(-433506222);
                c.a(gVar, list4, rVar2, i26);
            }
            rVar2.q(z11);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: s1.l
                @Override // r8.e
                public final Object e(Object obj10, Object obj11) {
                    ((Integer) obj11).getClass();
                    int G = k2.s.G(i13 | 1);
                    int G2 = k2.s.G(i14);
                    m0.i(y2.r.this, gVar, cVar, z3, map, p0Var, i10, z10, i11, i12, oVar, kVar, cVar2, (k2.r) obj10, G, G2);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void j(v1 v1Var, boolean z3, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z10;
        h1 d10;
        boolean z11;
        rVar.d0(626339208);
        if (rVar.i(v1Var)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if (rVar.h(z3)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i14 = i13 | i12;
        if ((i14 & 19) != 18) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar.T(i14 & 1, z10)) {
            if (z3) {
                rVar.c0(1530097388);
                q0 q0Var = v1Var.f2766d;
                i4.l0 l0Var = null;
                if (q0Var != null && (d10 = q0Var.d()) != null) {
                    i4.l0 l0Var2 = d10.f8323a;
                    q0 q0Var2 = v1Var.f2766d;
                    if (q0Var2 != null) {
                        z11 = q0Var2.f8408p;
                    } else {
                        z11 = true;
                    }
                    if (!z11) {
                        l0Var = l0Var2;
                    }
                }
                if (l0Var == null) {
                    rVar.c0(1530097387);
                } else {
                    rVar.c0(1530097388);
                    if (!i4.o0.c(v1Var.n().f6872b)) {
                        rVar.c0(2109807302);
                        int y5 = v1Var.f2764b.y((int) (v1Var.n().f6872b >> 32));
                        int y10 = v1Var.f2764b.y((int) (v1Var.n().f6872b & 4294967295L));
                        t4.j a10 = l0Var.a(y5);
                        t4.j a11 = l0Var.a(Math.max(y10 - 1, 0));
                        q0 q0Var3 = v1Var.f2766d;
                        if (q0Var3 != null && ((Boolean) q0Var3.f8405m.getValue()).booleanValue()) {
                            rVar.c0(2110225306);
                            d2.f1.g(true, a10, v1Var, rVar, ((i14 << 6) & 896) | 6);
                        } else {
                            rVar.c0(2062097806);
                        }
                        rVar.q(false);
                        q0 q0Var4 = v1Var.f2766d;
                        if (q0Var4 != null && ((Boolean) q0Var4.f8406n.getValue()).booleanValue()) {
                            rVar.c0(2110574459);
                            d2.f1.g(false, a11, v1Var, rVar, ((i14 << 6) & 896) | 6);
                        } else {
                            rVar.c0(2062097806);
                        }
                        rVar.q(false);
                    } else {
                        rVar.c0(2062097806);
                    }
                    rVar.q(false);
                    q0 q0Var5 = v1Var.f2766d;
                    if (q0Var5 != null) {
                        k2.j1 j1Var = q0Var5.f8404l;
                        if (!s8.j.b(v1Var.f2781t.f6871a.Q, v1Var.n().f6871a.Q)) {
                            j1Var.setValue(Boolean.FALSE);
                        }
                        if (q0Var5.b()) {
                            if (((Boolean) j1Var.getValue()).booleanValue()) {
                                v1Var.r();
                            } else {
                                v1Var.o();
                            }
                        }
                    }
                }
                rVar.q(false);
                rVar.q(false);
            } else {
                rVar.c0(1989076778);
                rVar.q(false);
                v1Var.o();
            }
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new com.oxprobabillity.hardtack.z(v1Var, z3, i10, 3);
        }
    }

    public static final void k(v1 v1Var, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        i4.g m10;
        h1 h1Var;
        rVar.d0(-1436003720);
        if (rVar.i(v1Var)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        int i13 = 1;
        if ((i12 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            q0 q0Var = v1Var.f2766d;
            if (q0Var != null && ((Boolean) q0Var.f8407o.getValue()).booleanValue() && (m10 = v1Var.m()) != null && m10.Q.length() > 0) {
                rVar.c0(-2112351432);
                boolean g5 = rVar.g(v1Var);
                Object Q = rVar.Q();
                k2.f fVar = k2.m.f5607a;
                if (g5 || Q == fVar) {
                    Q = new q1(v1Var);
                    rVar.m0(Q);
                }
                w0 w0Var = (w0) Q;
                u4.c cVar = (u4.c) rVar.k(y3.e1.f9699h);
                n4.p pVar = v1Var.f2764b;
                long j7 = v1Var.n().f6872b;
                int i14 = i4.o0.f4777c;
                int y5 = pVar.y((int) (j7 >> 32));
                q0 q0Var2 = v1Var.f2766d;
                if (q0Var2 != null) {
                    h1Var = q0Var2.d();
                } else {
                    h1Var = null;
                }
                s8.j.c(h1Var);
                i4.l0 l0Var = h1Var.f8323a;
                float z10 = (cVar.z(x0.f8454a) / 2) + l0Var.c(f2.e.l(y5, 0, l0Var.f4761a.f4750a.Q.length())).f3042a;
                long floatToRawIntBits = (Float.floatToRawIntBits(r7.f3045d) & 4294967295L) | (Float.floatToRawIntBits(z10) << 32);
                boolean f10 = rVar.f(floatToRawIntBits);
                Object Q2 = rVar.Q();
                if (f10 || Q2 == fVar) {
                    Q2 = new b0(floatToRawIntBits);
                    rVar.m0(Q2);
                }
                d2.p pVar2 = (d2.p) Q2;
                boolean i15 = rVar.i(w0Var) | rVar.i(v1Var);
                Object Q3 = rVar.Q();
                if (i15 || Q3 == fVar) {
                    Q3 = new d2.c1(i13, w0Var, v1Var);
                    rVar.m0(Q3);
                }
                y2.r b10 = r3.h0.b(y2.o.f9663a, w0Var, (PointerInputEventHandler) Q3);
                boolean f11 = rVar.f(floatToRawIntBits);
                Object Q4 = rVar.Q();
                if (f11 || Q4 == fVar) {
                    Q4 = new fl(floatToRawIntBits, 3);
                    rVar.m0(Q4);
                }
                a.a(pVar2, f4.p.b(b10, false, (r8.c) Q4), 0L, rVar, 0);
            } else {
                rVar.c0(2132946858);
            }
            rVar.q(false);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new k2.t(v1Var, i10, 5);
        }
    }

    public static final e3.c l(v3.b1 b1Var, int i10, n4.b0 b0Var, i4.l0 l0Var, boolean z3, int i11) {
        e3.c cVar;
        float f10;
        float f11;
        if (l0Var != null) {
            cVar = l0Var.c(b0Var.f6823b.y(i10));
        } else {
            cVar = e3.c.e;
        }
        float f12 = cVar.f3042a;
        int P = b1Var.P(x0.f8454a);
        if (z3) {
            f10 = (i11 - f12) - P;
        } else {
            f10 = f12;
        }
        if (z3) {
            f11 = i11 - f12;
        } else {
            f11 = P + f12;
        }
        return e3.c.b(cVar, f10, f11, 0.0f, 10);
    }

    public static final boolean m(int i10, KeyEvent keyEvent) {
        if (((int) (p3.c.b(keyEvent) >> 32)) == i10) {
            return true;
        }
        return false;
    }

    public static final ArrayList n(List list, r8.a aVar) {
        j2 j2Var;
        if (((Boolean) aVar.a()).booleanValue()) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                v3.m0 m0Var = (v3.m0) list.get(i10);
                Object i11 = m0Var.i();
                s8.j.d("null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier", i11);
                e0.h hVar = ((m1) i11).f8371a;
                k1 k1Var = (k1) hVar.Q;
                i4.e eVar = (i4.e) hVar.R;
                i4.l0 l0Var = (i4.l0) k1Var.f8358a.getValue();
                if (l0Var == null) {
                    j2Var = new j2(0, 0, new f.c(29));
                } else {
                    i4.e c10 = k1.c(eVar, l0Var);
                    if (c10 == null) {
                        j2Var = new j2(0, 0, new i1(0));
                    } else {
                        u4.k H = f2.a.H(l0Var.j(c10.f4693b, c10.f4694c).e());
                        j2Var = new j2(H.d(), H.b(), new jp(19, H));
                    }
                }
                int i12 = j2Var.Q;
                int i13 = j2Var.R;
                arrayList.add(new c8.j(m0Var.e(f2.e.w(i12, i12, i13, i13)), (r8.a) j2Var.S));
            }
            return arrayList;
        }
        return null;
    }

    public static final int o(float f10) {
        return Math.round((float) Math.ceil(f10));
    }

    public static final Object p(r3.y yVar, w0 w0Var, h8.c cVar) {
        Object f10 = d9.z.f(new com.oxprobabillity.hardtack.e0(yVar, w0Var, null, 5), cVar);
        if (f10 == i8.a.P) {
            return f10;
        }
        return c8.a0.f1343a;
    }

    public static final void q(q0 q0Var) {
        n4.a0 a0Var = q0Var.e;
        if (a0Var != null) {
            q0Var.f8414v.g(n4.v.a((n4.v) q0Var.f8397d.Q, null, 0L, 3));
            n4.w wVar = a0Var.f6820a;
            AtomicReference atomicReference = wVar.f6875b;
            while (true) {
                if (atomicReference.compareAndSet(a0Var, null)) {
                    wVar.f6874a.h();
                    break;
                } else if (atomicReference.get() != a0Var) {
                    break;
                }
            }
        }
        q0Var.e = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int r(int i10, String str) {
        String str2;
        int i11;
        u5.h v10 = v();
        Integer num = null;
        if (v10 != null) {
            boolean z3 = true;
            if (v10.c() != 1) {
                z3 = false;
            }
            f2.c.m("Not initialized yet", z3);
            f2.c.j("charSequence cannot be null", str);
            a8.u0 u0Var = v10.e.f8689b;
            u0Var.getClass();
            if (i10 < 0 || i10 >= str.length()) {
                str2 = str;
                i11 = -1;
            } else {
                if (str instanceof Spanned) {
                    Spanned spanned = (Spanned) str;
                    u5.t[] tVarArr = (u5.t[]) spanned.getSpans(i10, i10 + 1, u5.t.class);
                    if (tVarArr.length > 0) {
                        i11 = spanned.getSpanEnd(tVarArr[0]);
                        str2 = str;
                    }
                }
                str2 = str;
                i11 = ((u5.n) u0Var.E(str2, Math.max(0, i10 - 16), Math.min(str.length(), i10 + 16), Integer.MAX_VALUE, true, new u5.n(i10))).R;
            }
            Integer valueOf = Integer.valueOf(i11);
            if (i11 != -1) {
                num = valueOf;
            }
        } else {
            str2 = str;
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str2);
        return characterInstance.following(i10);
    }

    public static final int s(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        while (i10 < length) {
            if (charSequence.charAt(i10) == '\n') {
                return i10;
            }
            i10++;
        }
        return charSequence.length();
    }

    public static final int t(CharSequence charSequence, int i10) {
        while (i10 > 0) {
            if (charSequence.charAt(i10 - 1) == '\n') {
                return i10;
            }
            i10--;
        }
        return 0;
    }

    public static final int u(int i10, String str) {
        u5.h v10 = v();
        Integer num = null;
        if (v10 != null) {
            Integer valueOf = Integer.valueOf(v10.b(str, Math.max(0, i10 - 1)));
            if (valueOf.intValue() != -1) {
                num = valueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i10);
    }

    public static final u5.h v() {
        if (u5.h.d()) {
            u5.h a10 = u5.h.a();
            if (a10.c() == 1) {
                return a10;
            }
            return null;
        }
        return null;
    }

    public static final float w(i4.l0 l0Var, int i10) {
        if (i10 >= 0) {
            i4.k0 k0Var = l0Var.f4761a;
            i4.p pVar = l0Var.f4762b;
            if (k0Var.f4750a.Q.length() != 0) {
                int min = Math.min(pVar.d(i10), Math.min(pVar.f4780b - 1, pVar.f4783f - 1));
                if (i10 <= pVar.c(min, false)) {
                    pVar.m(min);
                    ArrayList arrayList = pVar.f4785h;
                    i4.r rVar = (i4.r) arrayList.get(i4.f0.e(arrayList, min));
                    i4.a aVar = rVar.f4791a;
                    int i11 = min - rVar.f4794d;
                    j4.j jVar = aVar.f4686d;
                    return jVar.e(i11) - jVar.g(i11);
                }
                return 0.0f;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public static final void x(q0 q0Var, n4.v vVar, n4.p pVar) {
        r8.c cVar;
        w2.f e = w2.q.e();
        if (e != null) {
            cVar = e.e();
        } else {
            cVar = null;
        }
        r8.c cVar2 = cVar;
        w2.f h6 = w2.q.h(e);
        try {
            h1 d10 = q0Var.d();
            if (d10 == null) {
                return;
            }
            n4.a0 a0Var = q0Var.e;
            if (a0Var == null) {
                return;
            }
            v3.u c10 = q0Var.c();
            if (c10 == null) {
                return;
            }
            y(vVar, q0Var.f8394a, d10.f8323a, c10, a0Var, q0Var.b(), pVar);
        } finally {
            w2.q.k(e, h6, cVar2);
        }
    }

    public static void y(n4.v vVar, v0 v0Var, i4.l0 l0Var, v3.u uVar, n4.a0 a0Var, boolean z3, n4.p pVar) {
        e3.c cVar;
        if (z3) {
            int y5 = pVar.y(i4.o0.e(vVar.f6872b));
            String str = y0.f8455a;
            if (y5 < l0Var.f4761a.f4750a.Q.length()) {
                cVar = l0Var.b(y5);
            } else if (y5 != 0) {
                cVar = l0Var.b(y5 - 1);
            } else {
                cVar = new e3.c(0.0f, 0.0f, 1.0f, (int) (new u4.l(y0.b(v0Var.f8432b, v0Var.f8436g, v0Var.f8437h)).f8678a & 4294967295L));
            }
            float f10 = cVar.f3043b;
            float f11 = cVar.f3042a;
            long N = uVar.N((Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L));
            float intBitsToFloat = Float.intBitsToFloat((int) (N >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (N & 4294967295L));
            long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
            float f12 = cVar.f3044c - f11;
            float f13 = cVar.f3045d - f10;
            e3.c a10 = g0.d.a(floatToRawIntBits, (Float.floatToRawIntBits(f12) << 32) | (Float.floatToRawIntBits(f13) & 4294967295L));
            if (s8.j.b((n4.a0) a0Var.f6820a.f6875b.get(), a0Var)) {
                a0Var.f6821b.d(a10);
            }
        }
    }

    public static final void z(n4.w wVar, q0 q0Var, n4.v vVar, n4.j jVar, n4.p pVar) {
        l0.a aVar = q0Var.f8397d;
        v vVar2 = q0Var.f8414v;
        v vVar3 = q0Var.f8415w;
        a9.l lVar = new a9.l();
        q2 q2Var = new q2(aVar, vVar2, lVar, 20);
        n4.q qVar = wVar.f6874a;
        qVar.a(vVar, jVar, q2Var, vVar3);
        n4.a0 a0Var = new n4.a0(wVar, qVar);
        wVar.f6875b.set(a0Var);
        lVar.Q = a0Var;
        q0Var.e = a0Var;
        x(q0Var, vVar, pVar);
    }
}
