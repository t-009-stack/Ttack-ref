package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class g1 {

    /* renamed from: a, reason: collision with root package name */
    public static final j1.j1 f4143a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f4144b;

    /* renamed from: c, reason: collision with root package name */
    public static final float f4145c = 12;

    static {
        float f10 = 8;
        f4143a = j1.d.f(0.0f, 0.0f, 6, f10, 3);
        f4144b = f10;
    }

    public static final void a(final r8.a aVar, final s2.d dVar, y2.r rVar, final r8.e eVar, f3.o0 o0Var, float f10, final a1 a1Var, y4.t tVar, final s2.d dVar2, k2.r rVar2, final int i10) {
        r8.a aVar2;
        int i11;
        r8.e eVar2;
        boolean z3;
        final y2.r rVar3;
        final f3.o0 o0Var2;
        final float f11;
        final y4.t tVar2;
        int i12;
        f3.o0 o0Var3;
        float f12;
        y4.t tVar3;
        y2.r rVar4;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        rVar2.d0(219718641);
        if ((i10 & 6) == 0) {
            aVar2 = aVar;
            if (rVar2.i(aVar2)) {
                i17 = 4;
            } else {
                i17 = 2;
            }
            i11 = i17 | i10;
        } else {
            aVar2 = aVar;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.i(dVar)) {
                i16 = 32;
            } else {
                i16 = 16;
            }
            i11 |= i16;
        }
        int i18 = i11 | 384;
        if ((i10 & 3072) == 0) {
            eVar2 = eVar;
            if (rVar2.i(eVar2)) {
                i15 = 2048;
            } else {
                i15 = 1024;
            }
            i18 |= i15;
        } else {
            eVar2 = eVar;
        }
        if ((i10 & 24576) == 0) {
            i18 |= 8192;
        }
        int i19 = i18 | 196608;
        if ((1572864 & i10) == 0) {
            if (rVar2.g(a1Var)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i19 |= i14;
        }
        int i20 = i19 | 12582912;
        if ((100663296 & i10) == 0) {
            if (rVar2.i(dVar2)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i20 |= i13;
        }
        if ((38347923 & i20) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i20 & 1, z3)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
                i12 = i20 & (-57345);
                rVar4 = rVar;
                o0Var3 = o0Var;
                f12 = f10;
                tVar3 = tVar;
            } else {
                c1 c1Var = c1.f4101a;
                f3.o0 a10 = m5.a(j2.g.f5285c, rVar2);
                i12 = i20 & (-57345);
                float f13 = c1.f4103c;
                o0Var3 = a10;
                f12 = f13;
                tVar3 = new y4.t(3);
                rVar4 = y2.o.f9663a;
            }
            rVar2.r();
            int i21 = i12;
            i.d(aVar2, j1.u1.s(rVar4), tVar3, s2.i.c(1108953335, new f1(o0Var3, a1Var, f12, dVar2, eVar2, dVar), rVar2), rVar2, ((i21 >> 15) & 896) | (i21 & 14) | 3072);
            tVar2 = tVar3;
            rVar3 = rVar4;
            o0Var2 = o0Var3;
            f11 = f12;
        } else {
            rVar2.W();
            rVar3 = rVar;
            o0Var2 = o0Var;
            f11 = f10;
            tVar2 = tVar;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: h2.d1
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    g1.a(r8.a.this, dVar, rVar3, eVar, o0Var2, f11, a1Var, tVar2, dVar2, (k2.r) obj, k2.s.G(i10 | 1));
                    return c8.a0.f1343a;
                }
            };
        }
    }
}
