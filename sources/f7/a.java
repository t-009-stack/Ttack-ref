package f7;

import a7.j;
import a7.p;
import e7.b;
import f2.c;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final b f3710a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3711b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3712c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3713d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3714f;

    /* renamed from: g, reason: collision with root package name */
    public final int f3715g;

    public a(b bVar, int i10, int i11, int i12) {
        this.f3710a = bVar;
        int i13 = bVar.Q;
        this.f3711b = i13;
        int i14 = bVar.P;
        this.f3712c = i14;
        int i15 = i10 / 2;
        int i16 = i11 - i15;
        this.f3713d = i16;
        int i17 = i11 + i15;
        this.e = i17;
        int i18 = i12 - i15;
        this.f3715g = i18;
        int i19 = i12 + i15;
        this.f3714f = i19;
        if (i18 < 0 || i16 < 0 || i19 >= i13 || i17 >= i14) {
            throw j.a();
        }
    }

    public final boolean a(int i10, int i11, int i12, boolean z3) {
        b bVar = this.f3710a;
        if (z3) {
            while (i10 <= i11) {
                if (!bVar.b(i10, i12)) {
                    i10++;
                } else {
                    return true;
                }
            }
            return false;
        }
        while (i10 <= i11) {
            if (bVar.b(i12, i10)) {
                return true;
            }
            i10++;
        }
        return false;
    }

    public final p[] b() {
        int i10;
        int i11;
        int i12 = this.f3713d;
        int i13 = this.e;
        int i14 = this.f3715g;
        int i15 = this.f3714f;
        boolean z3 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = true;
        do {
            i10 = this.f3712c;
            if (!z14) {
                break;
            }
            boolean z15 = false;
            boolean z16 = true;
            while (true) {
                if ((z16 || !z10) && i13 < i10) {
                    z16 = a(i14, i15, i13, false);
                    if (z16) {
                        i13++;
                        z10 = true;
                        z15 = true;
                    } else if (!z10) {
                        i13++;
                    }
                }
            }
            if (i13 >= i10) {
                break;
            }
            boolean z17 = true;
            while (true) {
                i11 = this.f3711b;
                if ((z17 || !z11) && i15 < i11) {
                    z17 = a(i12, i13, i15, true);
                    if (z17) {
                        i15++;
                        z11 = true;
                        z15 = true;
                    } else if (!z11) {
                        i15++;
                    }
                }
            }
            if (i15 >= i11) {
                break;
            }
            boolean z18 = true;
            while (true) {
                if ((z18 || !z12) && i12 >= 0) {
                    z18 = a(i14, i15, i12, false);
                    if (z18) {
                        i12--;
                        z12 = true;
                        z15 = true;
                    } else if (!z12) {
                        i12--;
                    }
                }
            }
            if (i12 < 0) {
                break;
            }
            z14 = z15;
            boolean z19 = true;
            while (true) {
                if ((z19 || !z13) && i14 >= 0) {
                    z19 = a(i12, i13, i14, true);
                    if (z19) {
                        i14--;
                        z14 = true;
                        z13 = true;
                    } else if (!z13) {
                        i14--;
                    }
                }
            }
        } while (i14 >= 0);
        z3 = true;
        if (!z3) {
            int i16 = i13 - i12;
            p pVar = null;
            p pVar2 = null;
            for (int i17 = 1; pVar2 == null && i17 < i16; i17++) {
                pVar2 = c(i12, i15 - i17, i12 + i17, i15);
            }
            if (pVar2 != null) {
                p pVar3 = null;
                for (int i18 = 1; pVar3 == null && i18 < i16; i18++) {
                    pVar3 = c(i12, i14 + i18, i12 + i18, i14);
                }
                if (pVar3 != null) {
                    p pVar4 = null;
                    for (int i19 = 1; pVar4 == null && i19 < i16; i19++) {
                        pVar4 = c(i13, i14 + i19, i13 - i19, i14);
                    }
                    if (pVar4 != null) {
                        for (int i20 = 1; pVar == null && i20 < i16; i20++) {
                            pVar = c(i13, i15 - i20, i13 - i20, i15);
                        }
                        if (pVar != null) {
                            float f10 = pVar.f156a;
                            float f11 = pVar.f157b;
                            float f12 = pVar2.f156a;
                            float f13 = pVar2.f157b;
                            float f14 = pVar4.f156a;
                            float f15 = pVar4.f157b;
                            float f16 = pVar3.f156a;
                            float f17 = pVar3.f157b;
                            if (f10 < i10 / 2.0f) {
                                return new p[]{new p(f16 - 1.0f, f17 + 1.0f), new p(f12 + 1.0f, f13 + 1.0f), new p(f14 - 1.0f, f15 - 1.0f), new p(f10 + 1.0f, f11 - 1.0f)};
                            }
                            return new p[]{new p(f16 + 1.0f, f17 + 1.0f), new p(f12 + 1.0f, f13 - 1.0f), new p(f14 - 1.0f, f15 + 1.0f), new p(f10 - 1.0f, f11 - 1.0f)};
                        }
                        throw j.a();
                    }
                    throw j.a();
                }
                throw j.a();
            }
            throw j.a();
        }
        throw j.a();
    }

    public final p c(float f10, float f11, float f12, float f13) {
        int P = c.P(c.s(f10, f11, f12, f13));
        float f14 = P;
        float f15 = (f12 - f10) / f14;
        float f16 = (f13 - f11) / f14;
        for (int i10 = 0; i10 < P; i10++) {
            float f17 = i10;
            int P2 = c.P((f17 * f15) + f10);
            int P3 = c.P((f17 * f16) + f11);
            if (this.f3710a.b(P2, P3)) {
                return new p(P2, P3);
            }
        }
        return null;
    }

    public a(b bVar) {
        this(bVar, 10, bVar.P / 2, bVar.Q / 2);
    }
}
