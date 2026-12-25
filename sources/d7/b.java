package d7;

import a1.p1;
import a7.j;
import a7.p;
import ca.k;
import e7.g;
import f2.c;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f2922g = {3808, 476, 2107, 1799};

    /* renamed from: a, reason: collision with root package name */
    public final e7.b f2923a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2924b;

    /* renamed from: c, reason: collision with root package name */
    public int f2925c;

    /* renamed from: d, reason: collision with root package name */
    public int f2926d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f2927f;

    public b(e7.b bVar) {
        this.f2923a = bVar;
    }

    public static p[] b(p[] pVarArr, int i10, int i11) {
        float f10 = i11 / (i10 * 2.0f);
        p pVar = pVarArr[0];
        float f11 = pVar.f156a;
        p pVar2 = pVarArr[2];
        float f12 = pVar2.f156a;
        float f13 = f11 - f12;
        float f14 = pVar.f157b;
        float f15 = pVar2.f157b;
        float f16 = f14 - f15;
        float f17 = (f11 + f12) / 2.0f;
        float f18 = (f14 + f15) / 2.0f;
        float f19 = f13 * f10;
        float f20 = f16 * f10;
        p pVar3 = new p(f17 + f19, f18 + f20);
        p pVar4 = new p(f17 - f19, f18 - f20);
        p pVar5 = pVarArr[1];
        float f21 = pVar5.f156a;
        p pVar6 = pVarArr[3];
        float f22 = pVar6.f156a;
        float f23 = f21 - f22;
        float f24 = pVar5.f157b;
        float f25 = pVar6.f157b;
        float f26 = f24 - f25;
        float f27 = (f21 + f22) / 2.0f;
        float f28 = (f24 + f25) / 2.0f;
        float f29 = f23 * f10;
        float f30 = f10 * f26;
        return new p[]{pVar3, new p(f27 + f29, f28 + f30), pVar4, new p(f27 - f29, f28 - f30)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final b7.a a(boolean z3) {
        p a10;
        p pVar;
        p pVar2;
        p pVar3;
        char c10;
        p a11;
        p a12;
        p pVar4;
        p pVar5;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z10;
        int i15;
        int i16;
        long j7;
        int i17;
        a aVar;
        e7.b bVar = this.f2923a;
        int i18 = -1;
        int i19 = 1;
        try {
            p[] b10 = new f7.a(bVar).b();
            pVar2 = b10[0];
            pVar3 = b10[1];
            pVar = b10[2];
            a10 = b10[3];
        } catch (j unused) {
            int i20 = bVar.P / 2;
            int i21 = bVar.Q / 2;
            int i22 = i20 + 7;
            int i23 = i21 - 7;
            p a13 = e(new a(i22, i23, 0), false, 1, -1).a();
            int i24 = i21 + 7;
            p a14 = e(new a(i22, i24, 0), false, 1, 1).a();
            int i25 = i20 - 7;
            p a15 = e(new a(i25, i24, 0), false, -1, 1).a();
            a10 = e(new a(i25, i23, 0), false, -1, -1).a();
            pVar = a15;
            pVar2 = a13;
            pVar3 = a14;
        }
        int P = c.P((((pVar2.f156a + a10.f156a) + pVar3.f156a) + pVar.f156a) / 4.0f);
        int P2 = c.P((((pVar2.f157b + a10.f157b) + pVar3.f157b) + pVar.f157b) / 4.0f);
        char c11 = 15;
        try {
            p[] b11 = new f7.a(bVar, 15, P, P2).b();
            pVar5 = b11[0];
            pVar4 = b11[1];
            a11 = b11[2];
            a12 = b11[3];
            c10 = 3;
        } catch (j unused2) {
            int i26 = P + 7;
            int i27 = P2 - 7;
            p a16 = e(new a(i26, i27, 0), false, 1, -1).a();
            int i28 = P2 + 7;
            c10 = 3;
            p a17 = e(new a(i26, i28, 0), false, 1, 1).a();
            int i29 = P - 7;
            a11 = e(new a(i29, i28, 0), false, -1, 1).a();
            a12 = e(new a(i29, i27, 0), false, -1, -1).a();
            pVar4 = a17;
            pVar5 = a16;
        }
        a aVar2 = new a(c.P((((pVar5.f156a + a12.f156a) + pVar4.f156a) + a11.f156a) / 4.0f), c.P((((pVar5.f157b + a12.f157b) + pVar4.f157b) + a11.f157b) / 4.0f), 0);
        this.e = 1;
        boolean z11 = true;
        a aVar3 = aVar2;
        a aVar4 = aVar3;
        a aVar5 = aVar4;
        while (true) {
            i10 = aVar5.f2921c;
            i11 = aVar5.f2920b;
            i12 = aVar2.f2921c;
            char c12 = c11;
            i13 = aVar2.f2920b;
            if (this.e < 9) {
                a e = e(aVar2, z11, i19, i18);
                int i30 = e.f2921c;
                int i31 = e.f2920b;
                a e10 = e(aVar3, z11, i19, i19);
                a e11 = e(aVar4, z11, i18, i19);
                a e12 = e(aVar5, z11, i18, i18);
                int i32 = e12.f2921c;
                i14 = i19;
                int i33 = e12.f2920b;
                boolean z12 = z11;
                if (this.e > 2) {
                    double t3 = (c.t(i33, i32, i31, i30) * this.e) / (c.t(i11, i10, i13, i12) * (this.e + 2));
                    if (t3 < 0.75d || t3 > 1.25d) {
                        break;
                    }
                    a aVar6 = new a(Math.max(0, i31 - 3), Math.min(bVar.Q - 1, i30 + 3), 0);
                    a aVar7 = new a(Math.max(0, e10.f2920b - 3), Math.max(0, e10.f2921c - 3), 0);
                    aVar = e10;
                    a aVar8 = new a(Math.min(bVar.P - 1, e11.f2920b + 3), Math.max(0, Math.min(bVar.Q - 1, e11.f2921c - 3)), 0);
                    a aVar9 = new a(Math.min(bVar.P - 1, i33 + 3), Math.min(bVar.Q - 1, i32 + 3), 0);
                    int c13 = c(aVar9, aVar6);
                    if (c13 == 0 || c(aVar6, aVar7) != c13 || c(aVar7, aVar8) != c13 || c(aVar8, aVar9) != c13) {
                        break;
                    }
                } else {
                    aVar = e10;
                }
                z11 = !z12;
                this.e++;
                aVar4 = e11;
                c11 = c12;
                aVar2 = e;
                i19 = i14;
                aVar5 = e12;
                aVar3 = aVar;
                i18 = -1;
            } else {
                i14 = i19;
                break;
            }
        }
        int i34 = this.e;
        if (i34 != 5 && i34 != 7) {
            throw j.a();
        }
        if (i34 == 5) {
            z10 = i14;
        } else {
            z10 = 0;
        }
        this.f2924b = z10;
        int i35 = i34 * 2;
        p[] b12 = b(new p[]{new p(i13 + 0.5f, i12 - 0.5f), new p(aVar3.f2920b + 0.5f, aVar3.f2921c + 0.5f), new p(aVar4.f2920b - 0.5f, aVar4.f2921c + 0.5f), new p(i11 - 0.5f, i10 - 0.5f)}, i35 - 3, i35);
        if (z3) {
            p pVar6 = b12[0];
            b12[0] = b12[2];
            b12[2] = pVar6;
        }
        if (g(b12[0]) && g(b12[i14]) && g(b12[2]) && g(b12[c10])) {
            int i36 = this.e * 2;
            int[] iArr = {h(b12[0], b12[i14], i36), h(b12[i14], b12[2], i36), h(b12[2], b12[c10], i36), h(b12[c10], b12[0], i36)};
            int i37 = 0;
            for (int i38 = 0; i38 < 4; i38++) {
                int i39 = iArr[i38];
                i37 = (i37 << 3) + ((i39 >> (i36 - 2)) << 1) + (i39 & 1);
            }
            int i40 = ((i37 & 1) << 11) + (i37 >> 1);
            for (int i41 = 0; i41 < 4; i41++) {
                if (Integer.bitCount(f2922g[i41] ^ i40) <= 2) {
                    this.f2927f = i41;
                    long j9 = 0;
                    int i42 = 0;
                    while (true) {
                        i15 = 10;
                        if (i42 >= 4) {
                            break;
                        }
                        int i43 = iArr[(this.f2927f + i42) % 4];
                        if (this.f2924b) {
                            j7 = j9 << 7;
                            i17 = (i43 >> 1) & 127;
                        } else {
                            j7 = j9 << 10;
                            i17 = ((i43 >> 2) & 992) + ((i43 >> 1) & 31);
                        }
                        j9 = j7 + i17;
                        i42++;
                    }
                    if (this.f2924b) {
                        i15 = 7;
                        i16 = 2;
                    } else {
                        i16 = 4;
                    }
                    int i44 = i15 - i16;
                    int[] iArr2 = new int[i15];
                    for (int i45 = i15 - 1; i45 >= 0; i45--) {
                        iArr2[i45] = ((int) j9) & 15;
                        j9 >>= 4;
                    }
                    try {
                        int G = new p1(26, g7.a.f3916k).G(i44, iArr2);
                        int i46 = 0;
                        for (int i47 = 0; i47 < i16; i47++) {
                            i46 = (i46 << 4) + iArr2[i47];
                        }
                        if (this.f2924b) {
                            this.f2925c = (i46 >> 6) + 1;
                            this.f2926d = (i46 & 63) + 1;
                        } else {
                            this.f2925c = (i46 >> 11) + 1;
                            this.f2926d = (i46 & 2047) + 1;
                        }
                        int i48 = this.f2927f;
                        p pVar7 = b12[i48 % 4];
                        p pVar8 = b12[(i48 + 1) % 4];
                        p pVar9 = b12[(i48 + 2) % 4];
                        p pVar10 = b12[(i48 + 3) % 4];
                        int d10 = d();
                        float f10 = d10 / 2.0f;
                        float f11 = this.e;
                        float f12 = f10 - f11;
                        float f13 = f10 + f11;
                        return new b7.a(k.C(bVar, d10, d10, g.a(f12, f12, f13, f12, f13, f13, f12, f13, pVar7.f156a, pVar7.f157b, pVar8.f156a, pVar8.f157b, pVar9.f156a, pVar9.f157b, pVar10.f156a, pVar10.f157b)), b(b12, this.e * 2, d()), this.f2924b, this.f2926d, this.f2925c, G);
                    } catch (g7.c unused3) {
                        throw j.a();
                    }
                }
            }
            throw j.a();
        }
        throw j.a();
    }

    public final int c(a aVar, a aVar2) {
        int i10 = aVar.f2920b;
        int i11 = aVar.f2921c;
        float t3 = c.t(i10, i11, aVar2.f2920b, aVar2.f2921c);
        boolean z3 = false;
        if (t3 != 0.0f) {
            float f10 = (r1 - i10) / t3;
            float f11 = (r12 - i11) / t3;
            float f12 = i10;
            float f13 = i11;
            e7.b bVar = this.f2923a;
            boolean b10 = bVar.b(i10, i11);
            int floor = (int) Math.floor(t3);
            int i12 = 0;
            for (int i13 = 0; i13 < floor; i13++) {
                if (bVar.b(c.P(f12), c.P(f13)) != b10) {
                    i12++;
                }
                f12 += f10;
                f13 += f11;
            }
            float f14 = i12 / t3;
            if (f14 <= 0.1f || f14 >= 0.9f) {
                if (f14 <= 0.1f) {
                    z3 = true;
                }
                if (z3 == b10) {
                    return 1;
                }
                return -1;
            }
        }
        return 0;
    }

    public final int d() {
        if (this.f2924b) {
            return (this.f2925c * 4) + 11;
        }
        int i10 = this.f2925c;
        return ((((i10 * 2) + 6) / 15) * 2) + (i10 * 4) + 15;
    }

    public final a e(a aVar, boolean z3, int i10, int i11) {
        e7.b bVar;
        int i12 = aVar.f2920b + i10;
        int i13 = aVar.f2921c;
        while (true) {
            i13 += i11;
            boolean f10 = f(i12, i13);
            bVar = this.f2923a;
            if (!f10 || bVar.b(i12, i13) != z3) {
                break;
            }
            i12 += i10;
        }
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        while (f(i14, i15) && bVar.b(i14, i15) == z3) {
            i14 += i10;
        }
        int i16 = i14 - i10;
        while (f(i16, i15) && bVar.b(i16, i15) == z3) {
            i15 += i11;
        }
        return new a(i16, i15 - i11, 0);
    }

    public final boolean f(int i10, int i11) {
        if (i10 >= 0) {
            e7.b bVar = this.f2923a;
            if (i10 < bVar.P && i11 >= 0 && i11 < bVar.Q) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(p pVar) {
        return f(c.P(pVar.f156a), c.P(pVar.f157b));
    }

    public final int h(p pVar, p pVar2, int i10) {
        float f10 = pVar.f156a;
        float f11 = pVar.f157b;
        float f12 = pVar2.f156a;
        float f13 = pVar2.f157b;
        float s10 = c.s(f10, f11, f12, f13);
        float f14 = s10 / i10;
        float f15 = pVar.f156a;
        float f16 = ((pVar2.f156a - f15) * f14) / s10;
        float f17 = ((f13 - f11) * f14) / s10;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            float f18 = i12;
            if (this.f2923a.b(c.P((f18 * f16) + f15), c.P((f18 * f17) + f11))) {
                i11 |= 1 << ((i10 - i12) - 1);
            }
        }
        return i11;
    }
}
