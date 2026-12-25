package a1;

import b1.s1;
import b1.x1;
import java.util.ListIterator;
import k2.t1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final long f70a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f71b = 0;

    static {
        long j7 = Integer.MIN_VALUE;
        f70a = (j7 & 4294967295L) | (j7 << 32);
    }

    public static final void a(s1 s1Var, y2.r rVar, r8.c cVar, r8.c cVar2, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        r8.c cVar3;
        k2.r rVar3;
        boolean z10;
        boolean z11;
        boolean z12;
        w2.p pVar;
        y yVar;
        w2.p pVar2;
        b1.l1 l1Var;
        boolean z13;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        s1 s1Var2 = s1Var;
        y2.j jVar = y2.c.P;
        rVar2.d0(511725103);
        if ((i10 & 6) == 0) {
            if (rVar2.g(s1Var2)) {
                i17 = 4;
            } else {
                i17 = 2;
            }
            i11 = i17 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.g(rVar)) {
                i16 = 32;
            } else {
                i16 = 16;
            }
            i11 |= i16;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.i(cVar)) {
                i15 = 256;
            } else {
                i15 = 128;
            }
            i11 |= i15;
        }
        if ((i10 & 3072) == 0) {
            if (rVar2.g(jVar)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i11 |= i14;
        }
        if ((i10 & 24576) == 0) {
            if (rVar2.i(cVar2)) {
                i13 = 16384;
            } else {
                i13 = 8192;
            }
            i11 |= i13;
        }
        s2.d dVar2 = dVar;
        if ((196608 & i10) == 0) {
            if (rVar2.i(dVar2)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i11 |= i12;
        }
        if ((74899 & i11) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            int i18 = i11 & 14;
            if (i18 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            Object Q = rVar2.Q();
            Object obj = k2.m.f5607a;
            if (z10 || Q == obj) {
                Q = new y(s1Var2);
                rVar2.m0(Q);
            }
            y yVar2 = (y) Q;
            if (i18 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            Object Q2 = rVar2.Q();
            Object obj2 = Q2;
            if (z11 || Q2 == obj) {
                Object[] objArr = {s1Var2.c()};
                w2.p pVar3 = new w2.p();
                pVar3.addAll(d8.l.p0(objArr));
                rVar2.m0(pVar3);
                obj2 = pVar3;
            }
            w2.p pVar4 = (w2.p) obj2;
            if (i18 == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            Object Q3 = rVar2.Q();
            if (z12 || Q3 == obj) {
                long[] jArr = y0.o0.f9596a;
                Q3 = new y0.h0();
                rVar2.m0(Q3);
            }
            y0.h0 h0Var = (y0.h0) Q3;
            Object c10 = s1Var2.c();
            k2.j1 j1Var = s1Var2.f668d;
            if (!pVar4.contains(c10)) {
                pVar4.clear();
                pVar4.add(s1Var2.c());
            }
            if (s8.j.b(s1Var2.c(), j1Var.getValue())) {
                if (pVar4.size() != 1 || !s8.j.b(pVar4.get(0), s1Var2.c())) {
                    pVar4.clear();
                    pVar4.add(s1Var2.c());
                }
                if (h0Var.e != 1 || h0Var.c(s1Var2.c())) {
                    h0Var.a();
                }
                yVar2.getClass();
            }
            if (!s8.j.b(s1Var2.c(), j1Var.getValue()) && !pVar4.contains(j1Var.getValue())) {
                ListIterator listIterator = pVar4.listIterator();
                int i19 = 0;
                while (true) {
                    e8.a aVar = (e8.a) listIterator;
                    if (aVar.hasNext()) {
                        if (s8.j.b(cVar2.g(aVar.next()), cVar2.g(j1Var.getValue()))) {
                            break;
                        } else {
                            i19++;
                        }
                    } else {
                        i19 = -1;
                        break;
                    }
                }
                if (i19 == -1) {
                    pVar4.add(j1Var.getValue());
                } else {
                    pVar4.set(i19, j1Var.getValue());
                }
            }
            if (h0Var.c(j1Var.getValue()) && h0Var.c(s1Var2.c())) {
                rVar2.c0(1925931827);
                rVar2.q(false);
                pVar = pVar4;
                yVar = yVar2;
                cVar3 = cVar;
            } else {
                rVar2.c0(1966410449);
                h0Var.a();
                int size = pVar4.size();
                int i20 = 0;
                while (i20 < size) {
                    Object obj3 = pVar4.get(i20);
                    y yVar3 = yVar2;
                    s2.d dVar3 = dVar2;
                    w2.p pVar5 = pVar4;
                    h0Var.m(obj3, s2.i.c(-23915175, new m(s1Var2, obj3, cVar, yVar3, pVar5, dVar3), rVar2));
                    i20++;
                    s1Var2 = s1Var;
                    yVar2 = yVar3;
                    pVar4 = pVar5;
                    dVar2 = dVar;
                }
                pVar = pVar4;
                yVar = yVar2;
                cVar3 = cVar;
                rVar2.q(false);
            }
            boolean g5 = rVar2.g(s1Var.f()) | rVar2.g(yVar);
            Object Q4 = rVar2.Q();
            if (g5 || Q4 == obj) {
                Q4 = (o0) cVar3.g(yVar);
                rVar2.m0(Q4);
            }
            o0 o0Var = (o0) Q4;
            s1 s1Var3 = yVar.f99a;
            boolean g10 = rVar2.g(yVar);
            Object Q5 = rVar2.Q();
            if (g10 || Q5 == obj) {
                Q5 = k2.s.x(Boolean.FALSE);
                rVar2.m0(Q5);
            }
            k2.z0 z0Var = (k2.z0) Q5;
            k2.z0 B = k2.s.B(o0Var.f67d, rVar2);
            if (s8.j.b(s1Var3.c(), s1Var3.f668d.getValue())) {
                z0Var.setValue(Boolean.FALSE);
            } else if (B.getValue() != null) {
                z0Var.setValue(Boolean.TRUE);
            }
            boolean booleanValue = ((Boolean) z0Var.getValue()).booleanValue();
            y2.r rVar4 = y2.o.f9663a;
            if (booleanValue) {
                rVar2.c0(1353077497);
                pVar2 = pVar;
                rVar3 = rVar2;
                l1Var = x1.b(yVar.f99a, b1.e.f592q, null, rVar3, 0, 2);
                boolean g11 = rVar3.g(l1Var);
                Object Q6 = rVar3.Q();
                if (g11 || Q6 == obj) {
                    Q6 = c3.h.b(rVar4);
                    rVar3.m0(Q6);
                }
                rVar4 = (y2.r) Q6;
                rVar3.q(false);
            } else {
                rVar3 = rVar2;
                pVar2 = pVar;
                rVar3.c0(1353343539);
                rVar3.q(false);
                l1Var = null;
            }
            y2.r e = rVar.e(rVar4.e(new u(l1Var, B, yVar)));
            Object Q7 = rVar3.Q();
            if (Q7 == obj) {
                Q7 = new r(yVar);
                rVar3.m0(Q7);
            }
            r rVar5 = (r) Q7;
            int hashCode = Long.hashCode(rVar3.T);
            k2.o1 m10 = rVar3.m();
            y2.r c11 = y2.a.c(rVar3, e);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar3.f0();
            if (rVar3.S) {
                rVar3.l(fVar);
            } else {
                rVar3.p0();
            }
            k2.s.D(rVar5, rVar3, x3.g.f9320f);
            k2.s.D(m10, rVar3, x3.g.e);
            k2.s.u(rVar3, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar3, x3.g.f9322h);
            k2.s.D(c11, rVar3, x3.g.f9319d);
            rVar3.c0(-860173498);
            int size2 = pVar2.size();
            for (int i21 = 0; i21 < size2; i21++) {
                Object obj4 = pVar2.get(i21);
                rVar3.a0(-2026002954, cVar2.g(obj4));
                r8.e eVar = (r8.e) h0Var.g(obj4);
                if (eVar == null) {
                    rVar3.c0(1618454323);
                    z13 = false;
                } else {
                    z13 = false;
                    rVar3.c0(-2026001778);
                    eVar.e(rVar3, 0);
                }
                rVar3.q(z13);
                rVar3.q(z13);
            }
            rVar3.q(false);
            rVar3.q(true);
        } else {
            cVar3 = cVar;
            rVar3 = rVar2;
            rVar3.W();
        }
        t1 u10 = rVar3.u();
        if (u10 != null) {
            u10.f5679d = new n(s1Var, rVar, cVar3, cVar2, dVar, i10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(java.lang.Object r13, y2.r r14, r8.c r15, y2.e r16, java.lang.String r17, r8.c r18, s2.d r19, k2.r r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.p.b(java.lang.Object, y2.r, r8.c, y2.e, java.lang.String, r8.c, s2.d, k2.r, int, int):void");
    }
}
