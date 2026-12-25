package y7;

import java.nio.charset.Charset;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b2 {
    public static final byte[][] S = j.n("streets", "street_polygons");
    public static final byte[][] T = j.n("kind", "link", "tunnel", "bridge", "oneway", "oneway_reverse", "bicycle", "foot", "motorcar", "surface", "rail", "service");
    public static final byte[][] U = j.n("kind", "bridge", "tunnel");
    public static final byte[][] V = j.n("unpaved", "gravel", "dirt", "ground", "earth", "grass", "sand", "mud", "pebblestone", "rock", "stone", "fine_gravel", "compacted", "wood", "woodchips", "snow", "ice", "salt", "clay");
    public static final byte[] W;
    public static final byte[] X;
    public static final byte[] Y;
    public static final byte[] Z;
    public float J;
    public int K;
    public int M;
    public int N;
    public int O;
    public int P;
    public double Q;

    /* renamed from: v, reason: collision with root package name */
    public boolean f9962v;

    /* renamed from: a, reason: collision with root package name */
    public final k2.o0 f9942a = new k2.o0(1024, 2);

    /* renamed from: b, reason: collision with root package name */
    public final k2.o0 f9943b = new k2.o0(1024, 2);

    /* renamed from: c, reason: collision with root package name */
    public final k2.o0 f9944c = new k2.o0(1024, 2);

    /* renamed from: d, reason: collision with root package name */
    public final k2.o0 f9945d = new k2.o0(1024, 2);
    public final k2.o0 e = new k2.o0(1024, 2);

    /* renamed from: f, reason: collision with root package name */
    public final k2.o0 f9946f = new k2.o0(1024, 2);

    /* renamed from: g, reason: collision with root package name */
    public final k2.o0 f9947g = new k2.o0(8192, 2);

    /* renamed from: h, reason: collision with root package name */
    public final k2.o0 f9948h = new k2.o0(8192, 2);

    /* renamed from: i, reason: collision with root package name */
    public final v2.h f9949i = new v2.h(3);

    /* renamed from: j, reason: collision with root package name */
    public final o0 f9950j = new o0();

    /* renamed from: k, reason: collision with root package name */
    public final k2.o0 f9951k = new k2.o0(256, 2);

    /* renamed from: l, reason: collision with root package name */
    public final k2.o0 f9952l = new k2.o0(256, 2);

    /* renamed from: m, reason: collision with root package name */
    public final k2.o0 f9953m = new k2.o0(256, 2);

    /* renamed from: n, reason: collision with root package name */
    public final k2.o0 f9954n = new k2.o0(256, 2);

    /* renamed from: o, reason: collision with root package name */
    public float[] f9955o = new float[256];

    /* renamed from: p, reason: collision with root package name */
    public final m0 f9956p = new m0(16384);

    /* renamed from: q, reason: collision with root package name */
    public final b1.e2 f9957q = new b1.e2();

    /* renamed from: r, reason: collision with root package name */
    public final k2.o0 f9958r = new k2.o0(8192, 2);

    /* renamed from: s, reason: collision with root package name */
    public final k2.o0 f9959s = new k2.o0(8192, 2);

    /* renamed from: t, reason: collision with root package name */
    public final k2.o0 f9960t = new k2.o0(256, 2);

    /* renamed from: u, reason: collision with root package name */
    public final boolean[] f9961u = new boolean[256];

    /* renamed from: w, reason: collision with root package name */
    public final m0 f9963w = new m0(4096);

    /* renamed from: x, reason: collision with root package name */
    public final k2.o0 f9964x = new k2.o0(4096, 2);

    /* renamed from: y, reason: collision with root package name */
    public final k2.o0 f9965y = new k2.o0(8192, 2);

    /* renamed from: z, reason: collision with root package name */
    public final k2.o0 f9966z = new k2.o0(4096, 2);
    public final k2.o0 A = new k2.o0(4096, 2);
    public final k2.o0 B = new k2.o0(4096, 2);
    public final k2.o0 C = new k2.o0(4096, 2);
    public final k2.o0 D = new k2.o0(4096, 2);
    public final k2.o0 E = new k2.o0(4096, 2);
    public final k2.o0 F = new k2.o0(4096, 2);
    public float[] G = new float[4096];
    public final k2.o0 H = new k2.o0(256, 2);
    public final k2.o0 I = new k2.o0(256, 2);
    public boolean L = true;
    public double R = 1.0d;

    static {
        Charset charset = a9.b.f263a;
        byte[] bytes = "emergency_access".getBytes(charset);
        s8.j.e("getBytes(...)", bytes);
        W = bytes;
        byte[] bytes2 = "pedestrian".getBytes(charset);
        s8.j.e("getBytes(...)", bytes2);
        X = bytes2;
        byte[] bytes3 = "no".getBytes(charset);
        s8.j.e("getBytes(...)", bytes3);
        Y = bytes3;
        byte[] bytes4 = "yes".getBytes(charset);
        s8.j.e("getBytes(...)", bytes4);
        Z = bytes4;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(y7.p0 r2, int r3, int r4, int r5, int r6) {
        /*
            int r0 = r2.c(r3)
            r1 = 1
            if (r0 != r1) goto L1a
            byte[] r0 = y7.b2.Y
            boolean r0 = r2.a(r3, r0)
            if (r0 == 0) goto L10
            goto L21
        L10:
            byte[] r4 = y7.b2.Z
            boolean r2 = r2.a(r3, r4)
            if (r2 == 0) goto L19
            goto L20
        L19:
            return r6
        L1a:
            boolean r2 = r2.b(r3)
            if (r2 == 0) goto L21
        L20:
            return r5
        L21:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.b2.a(y7.p0, int, int, int, int):int");
    }

    public static double c(k2.o0 o0Var, k2.o0 o0Var2, int i10, int i11) {
        int i12 = i11 - 1;
        double d10 = 0.0d;
        while (i10 < i11) {
            double d11 = o0Var.f5616a[i12];
            int[] iArr = o0Var2.f5616a;
            d10 += (d11 * iArr[i10]) - (r3[i10] * iArr[i12]);
            i12 = i10;
            i10++;
        }
        return d10 / 2;
    }

    public static final int f(double d10, double d11, int i10) {
        return (int) f2.e.j(j.h((d10 * d11) + i10), 0.0d, 4096.0d);
    }

    public static boolean l(int i10, int i11) {
        if (i10 >= 0 && i11 >= 0 && i10 <= 4096 && i11 <= 4096) {
            return true;
        }
        return false;
    }

    public static boolean m(k2.o0 o0Var, k2.o0 o0Var2, int i10, int i11) {
        if (i11 - i10 >= 6) {
            double d10 = 0.0d;
            int i12 = i11 - 1;
            for (int i13 = i10; i13 < i11; i13++) {
                int[] iArr = o0Var.f5616a;
                double d11 = iArr[i13] - iArr[i12];
                int[] iArr2 = o0Var2.f5616a;
                d10 += j.e(d11, iArr2[i13] - iArr2[i12]);
                i12 = i13;
            }
            if (d10 > 20.0d && d10 < 1200.0d && (Math.abs(c(o0Var, o0Var2, i10, i11)) * 12.566370614359172d) / (d10 * d10) > 0.84d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean n(b2 b2Var, int[] iArr, int i10) {
        int i11;
        int i12;
        int i13 = b2Var.E.f5616a[i10];
        if (i13 <= 7 && i13 != 0 && b2Var.G[i10] < 160.0f && (i11 = b2Var.f9966z.f5616a[i10]) != (i12 = b2Var.A.f5616a[i10]) && iArr[i11] > 2 && iArr[i12] > 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(int r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.b2.b(int, int, int):void");
    }

    public final int d(boolean z3) {
        int i10;
        int i11;
        k2.o0 o0Var = this.H;
        int i12 = o0Var.f5617b;
        int i13 = 0;
        if (z3) {
            i10 = i12 - 1;
        } else {
            i10 = 0;
        }
        int i14 = 1;
        int i15 = 0;
        while (true) {
            if (i14 < i12) {
                if (z3) {
                    i11 = (i12 - 1) - i14;
                } else {
                    i11 = i14;
                }
                int[] iArr = o0Var.f5616a;
                int i16 = iArr[i11] - iArr[i10];
                int[] iArr2 = this.I.f5616a;
                int i17 = iArr2[i11] - iArr2[i10];
                if (j.f(i16, i17) < 24.0f) {
                    i14++;
                    i15 = i17;
                    i13 = i16;
                } else {
                    i15 = i17;
                    i13 = i16;
                    break;
                }
            } else {
                break;
            }
        }
        return ((int) j.i((((float) Math.atan2(i13, -i15)) / 6.283185f) * 256)) & 255;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x072f, code lost:
    
        if (java.lang.Math.abs(r2 - r21) > 2) goto L303;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:75:0x020f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ec A[LOOP:2: B:12:0x00af->B:23:0x00ec, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f5 A[EDGE_INSN: B:24:0x00f5->B:25:0x00f5 BREAK  A[LOOP:2: B:12:0x00af->B:23:0x00ec], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x05f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final y7.z1 e(int r55, int r56, y7.k r57, y7.a2 r58) {
        /*
            Method dump skipped, instructions count: 2786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.b2.e(int, int, y7.k, y7.a2):y7.z1");
    }

    public final boolean g(double d10, double d11) {
        if (d10 == 0.0d) {
            if (d11 >= 0.0d) {
                return true;
            }
            return false;
        }
        double d12 = d11 / d10;
        if (d10 < 0.0d) {
            this.Q = Math.max(this.Q, d12);
        } else {
            this.R = Math.min(this.R, d12);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        if (r7 > r3) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x03e4, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0078, code lost:
    
        if (r7 > r3) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0083, code lost:
    
        if (r3[r15] > r3[r16]) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final y7.z1 h(int r50, int r51) {
        /*
            Method dump skipped, instructions count: 1387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.b2.h(int, int):y7.z1");
    }

    public final void i(int i10, int i11, int i12, boolean z3) {
        k2.o0 o0Var = this.f9947g;
        int i13 = o0Var.f5617b;
        int i14 = this.K;
        int i15 = 2;
        if (i13 - i14 >= 2) {
            this.f9942a.a(i14);
            this.f9943b.a(o0Var.f5617b);
            this.f9944c.a(i10);
            this.f9945d.a(i11);
            this.e.a(i12);
            boolean z10 = this.L;
            if (!z3) {
                i15 = 0;
            }
            this.f9946f.a((z10 ? 1 : 0) | i15);
        } else {
            o0Var.f5617b = i14;
            this.f9948h.f5617b = i14;
        }
        this.K = o0Var.f5617b;
    }

    public final void j(int i10) {
        int i11;
        int i12;
        k2.o0 o0Var = this.H;
        int i13 = o0Var.f5617b;
        k2.o0 o0Var2 = this.I;
        int i14 = 0;
        if (2 <= i13 && i13 < 65535) {
            float f10 = 0.0f;
            for (int i15 = 1; i15 < i13; i15++) {
                int[] iArr = o0Var.f5616a;
                float f11 = iArr[i15] - iArr[i15 - 1];
                int[] iArr2 = o0Var2.f5616a;
                f10 += j.f(f11, iArr2[i15] - iArr2[r10]);
            }
            int o10 = o(0);
            int o11 = o(i13 - 1);
            if (o10 == o11 && f10 < 8.0f) {
                i11 = 0;
                o0Var.f5617b = i11;
                o0Var2.f5617b = i11;
            }
            k2.o0 o0Var3 = this.f9966z;
            int i16 = o0Var3.f5617b;
            float[] fArr = this.G;
            if (i16 == fArr.length) {
                float[] copyOf = Arrays.copyOf(fArr, i16 * 2);
                s8.j.e("copyOf(...)", copyOf);
                this.G = copyOf;
            }
            this.G[i16] = f10 * this.J;
            o0Var3.a(o10);
            this.A.a(o11);
            k2.o0 o0Var4 = this.B;
            k2.o0 o0Var5 = this.f9965y;
            o0Var4.a(o0Var5.f5617b);
            this.C.a(i13);
            int i17 = this.f9945d.f5616a[i10];
            int i18 = o0Var.f5617b;
            int i19 = 0;
            int i20 = 0;
            int i21 = 1;
            while (i21 < i18) {
                int[] iArr3 = o0Var.f5616a;
                int i22 = i21 - 1;
                int i23 = iArr3[i21] - iArr3[i22];
                int[] iArr4 = o0Var2.f5616a;
                int i24 = iArr4[i21] - iArr4[i22];
                int f12 = ((int) (j.f(i23, i24) / 128)) + 1;
                int i25 = i14;
                while (i25 < f12) {
                    int i26 = (i25 * 2) + 1;
                    int i27 = f12 * 2;
                    int i28 = ((i23 * i26) / i27) + o0Var.f5616a[i22];
                    int i29 = f12;
                    int i30 = ((i26 * i24) / i27) + o0Var2.f5616a[i22];
                    i20++;
                    int i31 = i17;
                    int i32 = i18;
                    if (this.f9961u[((f2.e.l(i30, 0, 4095) >> 8) << 4) | (f2.e.l(i28, 0, 4095) >> 8)]) {
                        i19++;
                    }
                    i25++;
                    i17 = i31;
                    f12 = i29;
                    i18 = i32;
                }
                i21++;
                i14 = 0;
            }
            int i33 = i17;
            if (i19 * 3 < i20) {
                i12 = 16384;
            } else {
                i12 = 0;
            }
            this.D.a(i33 | i12);
            this.E.a(this.f9944c.f5616a[i10]);
            this.F.a((d(false) << 8) | d(true));
            for (int i34 = 0; i34 < i13; i34++) {
                o0Var5.a((o0Var.f5616a[i34] << 16) | o0Var2.f5616a[i34]);
            }
        }
        i11 = 0;
        o0Var.f5617b = i11;
        o0Var2.f5617b = i11;
    }

    public final boolean k(int i10, int i11) {
        if ((this.D.f5616a[i10] & i11) != 0) {
            return true;
        }
        return false;
    }

    public final int o(int i10) {
        k2.o0 o0Var = this.H;
        int i11 = o0Var.f5616a[i10];
        k2.o0 o0Var2 = this.I;
        int i12 = (i11 << 13) | o0Var2.f5616a[i10];
        m0 m0Var = this.f9963w;
        int b10 = m0Var.b(i12, -1);
        if (b10 >= 0) {
            return b10;
        }
        k2.o0 o0Var3 = this.f9964x;
        int i13 = o0Var3.f5617b;
        o0Var3.a(o0Var2.f5616a[i10] | (o0Var.f5616a[i10] << 16));
        m0Var.c(i12, i13);
        return i13;
    }

    public final void p(int i10, int i11) {
        k2.o0 o0Var = this.f9947g;
        int i12 = o0Var.f5617b;
        int i13 = this.K;
        k2.o0 o0Var2 = this.f9948h;
        if (i12 != i13) {
            int i14 = i12 - 1;
            if (o0Var.f5616a[i14] == i10 && o0Var2.f5616a[i14] == i11) {
                return;
            }
        }
        o0Var.a(i10);
        o0Var2.a(i11);
    }

    public final void q(int i10, int i11, float f10, int i12, int i13) {
        k2.o0 o0Var = this.f9951k;
        int i14 = o0Var.f5617b;
        float[] fArr = this.f9955o;
        if (i14 == fArr.length) {
            float[] copyOf = Arrays.copyOf(fArr, i14 * 2);
            s8.j.e("copyOf(...)", copyOf);
            this.f9955o = copyOf;
        }
        this.f9955o[o0Var.f5617b] = f10;
        o0Var.a(i10);
        this.f9952l.a(i11);
        this.f9953m.a(i12);
        this.f9954n.a(i13);
    }

    public final int r(int i10) {
        int i11 = i10 & 1;
        k2.o0 o0Var = this.F;
        int i12 = i10 >> 1;
        if (i11 == 0) {
            return o0Var.f5616a[i12] >> 8;
        }
        return o0Var.f5616a[i12] & 255;
    }

    public final int s(int i10) {
        int i11 = i10 & 1;
        int i12 = i10 >> 1;
        if (i11 == 0) {
            return this.A.f5616a[i12];
        }
        return this.f9966z.f5616a[i12];
    }

    public final void t(int i10, int i11, int i12, boolean z3) {
        k2.o0 o0Var = this.H;
        int i13 = o0Var.f5617b;
        k2.o0 o0Var2 = this.I;
        if (i13 > 0) {
            int i14 = i13 - 1;
            if (o0Var.f5616a[i14] == i11 && o0Var2.f5616a[i14] == i12) {
                return;
            }
        }
        o0Var.a(i11);
        o0Var2.a(i12);
        if (z3 && i13 > 0) {
            j(i10);
            o0Var.a(i11);
            o0Var2.a(i12);
        }
    }
}
