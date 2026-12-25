package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d3 {

    /* renamed from: a, reason: collision with root package name */
    public static final y2.r f4112a = j1.u1.m(y2.o.f9663a, j2.v.f5415d);

    public static final void a(final j3.b bVar, final String str, final y2.r rVar, final long j7, k2.r rVar2, final int i10) {
        j3.b bVar2;
        int i11;
        boolean z3;
        boolean z10;
        y2.r rVar3;
        y2.r rVar4;
        boolean z11;
        int i12;
        int i13;
        int i14;
        int i15;
        rVar2.d0(-2142239481);
        if ((i10 & 6) == 0) {
            bVar2 = bVar;
            if (rVar2.i(bVar2)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i11 = i15 | i10;
        } else {
            bVar2 = bVar;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.g(str)) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i11 |= i14;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.g(rVar)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i11 |= i13;
        }
        if ((i10 & 3072) == 0) {
            if (rVar2.f(j7)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i11 |= i12;
        }
        if ((i11 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
            }
            rVar2.r();
            if ((((i11 & 7168) ^ 3072) > 2048 && rVar2.f(j7)) || (i11 & 3072) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (z10 || Q == fVar) {
                if (f3.s.c(j7, f3.s.f3586g)) {
                    Q = null;
                } else {
                    Q = new f3.m(j7, 5);
                }
                rVar2.m0(Q);
            }
            f3.m mVar = (f3.m) Q;
            y2.o oVar = y2.o.f9663a;
            if (str != null) {
                rVar2.c0(-536990979);
                if ((i11 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                Object Q2 = rVar2.Q();
                if (z11 || Q2 == fVar) {
                    Q2 = new com.oxprobabillity.hardtack.x2(str, 14);
                    rVar2.m0(Q2);
                }
                y2.r b10 = f4.p.b(oVar, false, (r8.c) Q2);
                rVar2.q(false);
                rVar3 = b10;
            } else {
                rVar2.c0(-536832197);
                rVar2.q(false);
                rVar3 = oVar;
            }
            if (!e3.e.a(bVar2.d(), 9205357640488583168L)) {
                long d10 = bVar2.d();
                if (!Float.isInfinite(Float.intBitsToFloat((int) (d10 >> 32))) || !Float.isInfinite(Float.intBitsToFloat((int) (d10 & 4294967295L)))) {
                    rVar4 = oVar;
                    j1.q.a(c3.h.f(rVar.e(rVar4), bVar2, null, v3.h.f9028b, 0.0f, mVar, 22).e(rVar3), rVar2, 0);
                }
            }
            rVar4 = f4112a;
            j1.q.a(c3.h.f(rVar.e(rVar4), bVar2, null, v3.h.f9028b, 0.0f, mVar, 22).e(rVar3), rVar2, 0);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: h2.c3
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    d3.a(j3.b.this, str, rVar, j7, (k2.r) obj, k2.s.G(i10 | 1));
                    return c8.a0.f1343a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
    
        if ((r15 & 8) != 0) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(k3.e r8, java.lang.String r9, y2.r r10, long r11, k2.r r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 193
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.d3.b(k3.e, java.lang.String, y2.r, long, k2.r, int, int):void");
    }
}
