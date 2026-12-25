package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class x4 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4453a = 4;

    public static final void a(final n4.v vVar, final r8.c cVar, final y2.r rVar, boolean z3, i4.p0 p0Var, final r8.e eVar, final r8.e eVar2, final r8.e eVar3, final boolean z10, final n4.d0 d0Var, final s1.p0 p0Var2, s1.o0 o0Var, final boolean z11, int i10, int i11, f3.o0 o0Var2, final w6 w6Var, k2.r rVar2, final int i12) {
        int i13;
        r8.c cVar2;
        y2.r rVar3;
        r8.e eVar4;
        k2.r rVar4;
        final boolean z12;
        final i4.p0 p0Var3;
        final s1.o0 o0Var3;
        final int i14;
        final int i15;
        final f3.o0 o0Var4;
        i4.p0 p0Var4;
        f3.o0 a10;
        int i16;
        s1.o0 o0Var5;
        int i17;
        long j7;
        rVar2.d0(2057288437);
        if ((i12 & 6) == 0) {
            i13 = (rVar2.g(vVar) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            cVar2 = cVar;
            i13 |= rVar2.i(cVar2) ? 32 : 16;
        } else {
            cVar2 = cVar;
        }
        if ((i12 & 384) == 0) {
            rVar3 = rVar;
            i13 |= rVar2.g(rVar3) ? 256 : 128;
        } else {
            rVar3 = rVar;
        }
        int i18 = i13 | 27648;
        if ((196608 & i12) == 0) {
            i18 = 93184 | i13;
        }
        if ((1572864 & i12) == 0) {
            i18 |= rVar2.i(eVar) ? 1048576 : 524288;
        }
        if ((12582912 & i12) == 0) {
            eVar4 = eVar2;
            i18 |= rVar2.i(eVar4) ? 8388608 : 4194304;
        } else {
            eVar4 = eVar2;
        }
        int i19 = i18 | 905969664;
        boolean z13 = true;
        if (rVar2.T(i19 & 1, ((i19 & 306783379) == 306783378 && (((((rVar2.h(z10) ? (char) 2048 : (char) 1024) | 438) | (rVar2.g(d0Var) ? 16384 : 8192)) | 840433664) & 306783379) == 306783378 && (((rVar2.g(w6Var) ? (char) 256 : (char) 128) | 22) & 147) == 146) ? false : true)) {
            rVar2.Y();
            if ((i12 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
                z13 = z3;
                p0Var4 = p0Var;
                o0Var5 = o0Var;
                i16 = i10;
                i17 = i11;
                a10 = o0Var2;
            } else {
                p0Var4 = (i4.p0) rVar2.k(c7.f4109a);
                int i20 = z11 ? 1 : Integer.MAX_VALUE;
                r4 r4Var = r4.f4338a;
                a10 = m5.a(j2.o.f5333b, rVar2);
                i16 = i20;
                o0Var5 = s1.o0.f8379g;
                i17 = 1;
            }
            rVar2.r();
            rVar2.c0(-502250010);
            Object Q = rVar2.Q();
            if (Q == k2.m.f5607a) {
                Q = new h1.k();
                rVar2.m0(Q);
            }
            h1.k kVar = (h1.k) Q;
            rVar2.q(false);
            rVar2.c0(1369277167);
            long b10 = p0Var4.b();
            if (b10 == 16) {
                boolean booleanValue = ((Boolean) f2.h.J(kVar, rVar2, 0).getValue()).booleanValue();
                if (!z13) {
                    j7 = w6Var.f4429c;
                } else if (z10) {
                    j7 = w6Var.f4430d;
                } else if (booleanValue) {
                    j7 = w6Var.f4427a;
                } else {
                    j7 = w6Var.f4428b;
                }
                b10 = j7;
            }
            long j9 = b10;
            rVar2.q(false);
            y2.r rVar5 = rVar3;
            boolean z14 = z13;
            rVar4 = rVar2;
            k2.s.a(d2.b2.f2646a.a(w6Var.f4436k), s2.i.c(-2094276683, new w4(rVar5, eVar, z10, w6Var, vVar, cVar2, z14, p0Var4.d(new i4.p0(j9, 0L, null, null, 0L, null, 0, 0L, null, 16777214)), p0Var2, o0Var5, z11, i16, i17, d0Var, kVar, eVar4, eVar3, a10), rVar4), rVar4, 56);
            z12 = z14;
            i14 = i16;
            i15 = i17;
            o0Var4 = a10;
            p0Var3 = p0Var4;
            o0Var3 = o0Var5;
        } else {
            rVar4 = rVar2;
            rVar4.W();
            z12 = z3;
            p0Var3 = p0Var;
            o0Var3 = o0Var;
            i14 = i10;
            i15 = i11;
            o0Var4 = o0Var2;
        }
        k2.t1 u10 = rVar4.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: h2.s4
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(i12 | 1);
                    x4.a(n4.v.this, cVar, rVar, z12, p0Var3, eVar, eVar2, eVar3, z10, d0Var, p0Var2, o0Var3, z11, i14, i15, o0Var4, w6Var, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:209:0x0546, code lost:
    
        if (r3.i(r0) != false) goto L251;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x059c  */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(final r8.e r40, r8.f r41, r8.e r42, final r8.e r43, final r8.e r44, final r8.e r45, final r8.e r46, final boolean r47, final h2.z6 r48, final i2.c1 r49, final r8.c r50, final s2.d r51, r8.e r52, final j1.j1 r53, k2.r r54, final int r55, final int r56) {
        /*
            Method dump skipped, instructions count: 1695
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.x4.b(r8.e, r8.f, r8.e, r8.e, r8.e, r8.e, r8.e, boolean, h2.z6, i2.c1, r8.c, s2.d, r8.e, j1.j1, k2.r, int, int):void");
    }
}
