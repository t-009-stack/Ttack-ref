package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r4 {

    /* renamed from: a, reason: collision with root package name */
    public static final r4 f4338a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final float f4339b = 56;

    /* renamed from: c, reason: collision with root package name */
    public static final float f4340c = 280;

    /* renamed from: d, reason: collision with root package name */
    public static final float f4341d = 1;
    public static final float e = 2;

    /* JADX WARN: Removed duplicated region for block: B:102:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(final boolean r27, final boolean r28, final h1.k r29, y2.r r30, final h2.w6 r31, final f3.o0 r32, float r33, float r34, k2.r r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.r4.a(boolean, boolean, h1.k, y2.r, h2.w6, f3.o0, float, float, k2.r, int, int):void");
    }

    public final void b(final String str, final r8.e eVar, final boolean z3, final boolean z10, final n4.d0 d0Var, final h1.k kVar, final boolean z11, final r8.e eVar2, final r8.e eVar3, final r8.e eVar4, final w6 w6Var, j1.j1 j1Var, final s2.d dVar, k2.r rVar, final int i10) {
        int i11;
        boolean z12;
        boolean z13;
        final j1.j1 j1Var2;
        int i12;
        j1.j1 j1Var3;
        int i13;
        s2.d c10;
        rVar.d0(-1732281618);
        if ((i10 & 6) == 0) {
            i11 = (rVar.g(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= rVar.i(eVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            z12 = z3;
            i11 |= rVar.h(z12) ? 256 : 128;
        } else {
            z12 = z3;
        }
        if ((i10 & 3072) == 0) {
            z13 = z10;
            i11 |= rVar.h(z13) ? 2048 : 1024;
        } else {
            z13 = z10;
        }
        if ((i10 & 24576) == 0) {
            i11 |= rVar.g(d0Var) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= rVar.g(kVar) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i11 |= rVar.h(z11) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i11 |= rVar.i(eVar2) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i11 |= rVar.i(eVar3) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i11 |= rVar.i(null) ? 536870912 : 268435456;
        }
        int i14 = 14155776 | (rVar.i(null) ? 4 : 2) | (rVar.i(null) ? 32 : 16) | (rVar.i(null) ? 256 : 128) | (rVar.i(eVar4) ? 2048 : 1024) | (rVar.g(w6Var) ? 16384 : 8192) | 65536;
        if (rVar.T(i11 & 1, ((i11 & 306783379) == 306783378 && (4793491 & i14) == 4793490) ? false : true)) {
            rVar.Y();
            if ((i10 & 1) != 0 && !rVar.C()) {
                rVar.W();
                i12 = i14 & (-458753);
                j1Var3 = j1Var;
            } else {
                float f10 = i2.d1.f4573a;
                j1.j1 j1Var4 = new j1.j1(f10, f10, f10, f10);
                i12 = i14 & (-458753);
                j1Var3 = j1Var4;
            }
            rVar.r();
            boolean z14 = ((i11 & 14) == 4) | ((i11 & 57344) == 16384);
            Object Q = rVar.Q();
            if (z14 || Q == k2.m.f5607a) {
                Q = d0Var.b(new i4.g(str));
                rVar.m0(Q);
            }
            String str2 = ((n4.b0) Q).f6822a.Q;
            i2.e1[] e1VarArr = i2.e1.P;
            z6 z6Var = new z6();
            if (eVar2 == null) {
                rVar.c0(1927058812);
                rVar.q(false);
                i13 = i12;
                c10 = null;
            } else {
                rVar.c0(1927058813);
                i13 = i12;
                c10 = s2.i.c(-1459717586, new q4(0, eVar2), rVar);
                rVar.q(false);
            }
            int i15 = i11 >> 9;
            int i16 = i13 << 21;
            i2.d1.a(str2, eVar, z6Var, c10, eVar3, eVar4, z13, z12, z11, kVar, j1Var3, w6Var, dVar, rVar, ((i11 << 3) & 896) | 6 | (i15 & 458752) | (i15 & 3670016) | (i16 & 29360128) | (i16 & 234881024) | (i16 & 1879048192), (i11 & 896) | ((i13 >> 9) & 14) | ((i11 >> 6) & 112) | (i15 & 7168) | ((i11 >> 3) & 57344) | ((i13 << 6) & 3670016) | 12582912);
            j1Var2 = j1Var3;
        } else {
            rVar.W();
            j1Var2 = j1Var;
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: h2.o4
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(i10 | 1);
                    r4.this.b(str, eVar, z3, z10, d0Var, kVar, z11, eVar2, eVar3, eVar4, w6Var, j1Var2, dVar, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }
}
