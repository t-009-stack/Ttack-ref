package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class c5 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ float Q;

    public /* synthetic */ c5(float f10, int i10) {
        this.P = i10;
        this.Q = f10;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        long j7;
        long j9;
        float f10;
        double d10;
        long j10;
        float f11;
        float f12;
        double d11;
        int i10;
        int i11;
        int i12;
        int i13;
        long d12;
        float f13;
        switch (this.P) {
            case 0:
                f3.l0 l0Var = (f3.l0) obj;
                s8.j.f("$this$graphicsLayer", l0Var);
                l0Var.d(this.Q);
                return c8.a0.f1343a;
            default:
                h3.e eVar = (h3.e) obj;
                s8.j.f("$this$Canvas", eVar);
                f3.s sVar = new f3.s(f3.y.d(4278849047L));
                float f14 = this.Q;
                if (f14 > 0.5f) {
                    j7 = 4279507490L;
                } else {
                    j7 = 4280952352L;
                }
                h3.e.i0(eVar, f3.i0.b(z.c.K(sVar, new f3.s(f3.y.d(j7)))), 0L, 0L, 0.0f, null, 126);
                float z3 = eVar.z(1);
                char c10 = ' ';
                float intBitsToFloat = Float.intBitsToFloat((int) (eVar.c() >> 32)) / z3;
                long j11 = 4294967295L;
                float intBitsToFloat2 = Float.intBitsToFloat((int) (eVar.c() & 4294967295L)) / z3;
                k7 k7Var = new k7(7L);
                int i14 = 0;
                while (i14 < 110) {
                    double a10 = k7Var.a() * intBitsToFloat;
                    double a11 = k7Var.a() * intBitsToFloat2 * 0.75d;
                    double a12 = (k7Var.a() * 1.1d) + 0.5d;
                    long j12 = j11;
                    char c11 = c10;
                    float f15 = z3;
                    float f16 = ((float) (a11 + a12)) * f15;
                    eVar = eVar;
                    h3.e.g0(eVar, f3.s.b((float) (Math.max(0.06d, f14) * ((k7Var.a() * 0.65d) + 0.35d)), f3.s.f3583c), ((float) a12) * f15, (Float.floatToRawIntBits(((float) (a10 + a12)) * f15) << c11) | (Float.floatToRawIntBits(f16) & j12), null, 0, 120);
                    i14++;
                    j11 = j12;
                    k7Var = k7Var;
                    c10 = c11;
                    intBitsToFloat = intBitsToFloat;
                    z3 = f15;
                }
                float f17 = z3;
                float f18 = intBitsToFloat;
                int i15 = 0;
                while (true) {
                    int i16 = 2;
                    if (i15 < 2) {
                        if (i15 == 0) {
                            j9 = 21;
                        } else {
                            j9 = 5;
                        }
                        k7 k7Var2 = new k7(j9);
                        double d13 = -8.0d;
                        while (true) {
                            f10 = f18;
                            if (d13 < f10) {
                                double a13 = (k7Var2.a() * 26) + 30;
                                double d14 = intBitsToFloat2;
                                if (i15 == 0) {
                                    d10 = 0.42d;
                                } else {
                                    d10 = 0.2d;
                                }
                                double a14 = ((k7Var2.a() * 0.3d) + d10) * d14;
                                if (i15 == 0) {
                                    j10 = 4279375389L;
                                } else {
                                    j10 = 4278782735L;
                                }
                                double d15 = d14 - a14;
                                int i17 = i15;
                                float f19 = f17;
                                int i18 = i16;
                                k7 k7Var3 = k7Var2;
                                f18 = f10;
                                float f20 = intBitsToFloat2;
                                eVar = eVar;
                                nn.d(eVar, f19, f3.y.d(j10), d13, d15, a13, a14 + i16, 0.0d);
                                double d16 = d13;
                                double d17 = 8;
                                int i19 = (int) ((a13 - d17) / 9);
                                int i20 = 0;
                                while (i20 < i19) {
                                    int i21 = (int) ((a14 - 10) / 12);
                                    int i22 = 0;
                                    while (i22 < i21) {
                                        double a15 = k7Var3.a();
                                        double a16 = k7Var3.a();
                                        if (a15 < 0.62d) {
                                            if (a16 > f14) {
                                                long d18 = f3.y.d(4294956170L);
                                                if (i17 == 0) {
                                                    f13 = 0.5f;
                                                } else {
                                                    f13 = 0.85f;
                                                }
                                                d12 = f3.s.b(f13, d18);
                                            } else {
                                                d12 = f3.y.d(4279967783L);
                                            }
                                            f11 = f14;
                                            f12 = f20;
                                            i10 = i19;
                                            i11 = i20;
                                            i12 = i21;
                                            i13 = i22;
                                            d11 = d17;
                                            nn.d(eVar, f19, d12, d16 + 6 + (i20 * 9), d15 + d17 + (i22 * 12), 4.5d, 6.0d, 1.0d);
                                        } else {
                                            f11 = f14;
                                            f12 = f20;
                                            d11 = d17;
                                            i10 = i19;
                                            i11 = i20;
                                            i12 = i21;
                                            i13 = i22;
                                        }
                                        i22 = i13 + 1;
                                        i19 = i10;
                                        i20 = i11;
                                        i21 = i12;
                                        d17 = d11;
                                        f14 = f11;
                                        f20 = f12;
                                    }
                                    i20++;
                                    f20 = f20;
                                    f14 = f14;
                                }
                                d13 = a13 + 3 + d16;
                                f17 = f19;
                                i16 = i18;
                                f14 = f14;
                                intBitsToFloat2 = f20;
                                i15 = i17;
                                k7Var2 = k7Var3;
                            }
                        }
                        f18 = f10;
                        i15++;
                    } else {
                        return c8.a0.f1343a;
                    }
                }
                break;
        }
    }
}
