package g4;

import a1.c0;
import a8.l0;
import android.os.Handler;
import d2.h;
import f3.y;
import u4.j;
import u4.l;
import x3.c1;
import x3.f0;
import x3.l1;
import x3.v0;
import x3.z0;
import y0.d0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final h f3878a;

    /* renamed from: b, reason: collision with root package name */
    public final e f3879b;

    /* renamed from: c, reason: collision with root package name */
    public final d0 f3880c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3881d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3882f;

    /* renamed from: g, reason: collision with root package name */
    public l0 f3883g;

    /* renamed from: h, reason: collision with root package name */
    public long f3884h;

    /* renamed from: i, reason: collision with root package name */
    public final c0 f3885i;

    /* renamed from: j, reason: collision with root package name */
    public final e3.a f3886j;

    public b() {
        h hVar = new h(1);
        hVar.f2681c = new long[192];
        hVar.f2682d = new long[192];
        this.f3878a = hVar;
        this.f3879b = new e();
        this.f3880c = new d0();
        this.f3884h = -1L;
        this.f3885i = new c0(2, this);
        this.f3886j = new e3.a();
    }

    public static long f(f0 f0Var) {
        z0 z0Var = f0Var.v0;
        c1 c1Var = z0Var.f9445d;
        long j7 = 0;
        for (c1 c1Var2 = z0Var.f9444c; c1Var2 != null && c1Var2 != c1Var; c1Var2 = c1Var2.f9266f0) {
            l1 l1Var = c1Var2.A0;
            if (l1Var != null && !y.q(((y3.l1) l1Var).b())) {
                return 9223372034707292159L;
            }
            j7 = j.c(j7, c1Var2.f9275o0);
        }
        return j7;
    }

    public static void h(f0 f0Var) {
        if (f0Var.R) {
            l1 l1Var = f0Var.v0.f9445d.A0;
            if (l1Var != null && !y.q(((y3.l1) l1Var).b())) {
                return;
            }
            f0Var.R = false;
            if (f0Var.V) {
                f0Var.U = f(f0Var);
                f0Var.V = false;
            }
            if (!j.a(f0Var.U, 9223372034707292159L)) {
                m2.e y5 = f0Var.y();
                Object[] objArr = y5.P;
                int i10 = y5.R;
                for (int i11 = 0; i11 < i10; i11++) {
                    h((f0) objArr[i11]);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x021f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g4.b.a():void");
    }

    public final long b(f0 f0Var) {
        long j7;
        int i10 = f0Var.Q & 33554431;
        h hVar = this.f3878a;
        long[] jArr = (long[]) hVar.f2681c;
        int i11 = hVar.f2680b;
        for (int i12 = 0; i12 < jArr.length - 2 && i12 < i11; i12 += 3) {
            if ((((int) jArr[i12 + 2]) & 33554431) == i10) {
                j7 = jArr[i12];
                break;
            }
        }
        j7 = Long.MAX_VALUE;
        if (j7 == Long.MAX_VALUE) {
            return 9223372034707292159L;
        }
        return (((int) j7) & 4294967295L) | (((int) (j7 >> 32)) << 32);
    }

    public final void c(f0 f0Var) {
        char c10;
        boolean z3;
        int i10;
        boolean z10 = true;
        f0Var.R = true;
        f0Var.S = 9223372034707292159L;
        z0 z0Var = f0Var.v0;
        c1 c1Var = z0Var.f9445d;
        v0 v0Var = f0Var.f9312w0.f9347p;
        int h02 = v0Var.h0();
        float e02 = v0Var.e0();
        e3.a aVar = this.f3886j;
        aVar.f3038b = 0.0f;
        aVar.f3039c = 0.0f;
        aVar.f3040d = h02;
        aVar.e = e02;
        while (true) {
            c10 = ' ';
            if (c1Var == null) {
                break;
            }
            f0 f0Var2 = c1Var.f9264d0;
            if (c1Var == f0Var2.v0.f9445d && !f0Var2.R) {
                long b10 = b(f0Var2);
                if (!j.a(b10, 9223372034707292159L)) {
                    float f10 = (int) (b10 & 4294967295L);
                    aVar.h((Float.floatToRawIntBits(f10) & 4294967295L) | (Float.floatToRawIntBits((int) (b10 >> 32)) << 32));
                    break;
                }
            }
            l1 l1Var = c1Var.A0;
            if (l1Var != null) {
                float[] b11 = ((y3.l1) l1Var).b();
                if (!y.q(b11)) {
                    f3.d0.c(b11, aVar);
                }
            }
            long j7 = c1Var.f9275o0;
            aVar.h((4294967295L & Float.floatToRawIntBits((int) (j7 & 4294967295L))) | (Float.floatToRawIntBits((int) (j7 >> 32)) << 32));
            c1Var = c1Var.f9266f0;
        }
        int i11 = (int) aVar.f3038b;
        int i12 = (int) aVar.f3039c;
        int i13 = (int) aVar.f3040d;
        int i14 = (int) aVar.e;
        int i15 = f0Var.Q;
        boolean z11 = f0Var.W;
        f0Var.W = true;
        h hVar = this.f3878a;
        if (z11) {
            int i16 = i15 & 33554431;
            long[] jArr = (long[]) hVar.f2681c;
            int i17 = hVar.f2680b;
            int i18 = 0;
            while (i18 < jArr.length - 2 && i18 < i17) {
                int i19 = i18 + 2;
                char c11 = c10;
                h hVar2 = hVar;
                long j9 = jArr[i19];
                z3 = z10;
                if ((((int) j9) & 33554431) == i16) {
                    jArr[i18] = (i11 << c11) | (i12 & 4294967295L);
                    jArr[i18 + 1] = (i14 & 4294967295L) | (i13 << c11);
                    jArr[i19] = (((j9 >> 63) & 1) << 60) | j9;
                    break;
                }
                i18 += 3;
                c10 = c11;
                hVar = hVar2;
                z10 = z3;
            }
        }
        z3 = z10;
        h hVar3 = hVar;
        f0 u10 = f0Var.u();
        if (u10 != null) {
            i10 = u10.Q;
        } else {
            i10 = -1;
        }
        h.g(hVar3, i15, i11, i12, i13, i14, i10, z0Var.d(1024), z0Var.d(16), this.f3879b.f3900a.a(i15), 512);
        this.f3881d = z3;
        m2.e y5 = f0Var.y();
        Object[] objArr = y5.P;
        int i20 = y5.R;
        for (int i21 = 0; i21 < i20; i21++) {
            f0 f0Var3 = (f0) objArr[i21];
            if (f0Var3.I()) {
                c(f0Var3);
            }
        }
    }

    public final void d(f0 f0Var) {
        if (f0Var.W) {
            this.f3881d = true;
            int i10 = f0Var.Q & 33554431;
            h hVar = this.f3878a;
            long[] jArr = (long[]) hVar.f2681c;
            int i11 = hVar.f2680b;
            int i12 = 0;
            while (true) {
                if (i12 >= jArr.length - 2 || i12 >= i11) {
                    break;
                }
                int i13 = i12 + 2;
                long j7 = jArr[i13];
                if ((((int) j7) & 33554431) == i10) {
                    jArr[i13] = (((j7 >> 63) & 1) << 60) | j7;
                    break;
                }
                i12 += 3;
            }
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(f0 f0Var, boolean z3) {
        long j7;
        l1 l1Var;
        boolean z10;
        boolean z11;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean I = f0Var.I();
        z0 z0Var = f0Var.v0;
        if (!I) {
            return;
        }
        f0 u10 = f0Var.u();
        if (u10 != null && !u10.R) {
            if (u10.V) {
                u10.V = false;
                u10.U = f(u10);
            }
            j7 = u10.U;
        } else if (u10 == null) {
            j7 = 0;
        } else {
            j7 = 9223372034707292159L;
        }
        c1 c1Var = z0Var.f9445d;
        if (!j.a(j7, 9223372034707292159L) && ((l1Var = c1Var.A0) == null || y.q(((y3.l1) l1Var).b()))) {
            if (!f0Var.R) {
                long c10 = j.c(j7, c1Var.f9275o0);
                v0 v0Var = f0Var.f9312w0.f9347p;
                int h02 = v0Var.h0();
                int e02 = v0Var.e0();
                long j9 = (h02 << 32) | (e02 & 4294967295L);
                int i14 = f0Var.Q;
                boolean z12 = f0Var.W;
                int i15 = 33554431;
                h hVar = this.f3878a;
                if (z12) {
                    if (z3 || !j.a(c10, f0Var.S) || !l.a(j9, f0Var.T)) {
                        if (u10 != null) {
                            int i16 = u10.Q;
                            int i17 = (int) (c10 >> 32);
                            int i18 = (int) (c10 & 4294967295L);
                            int i19 = i14 & 33554431;
                            long[] jArr = (long[]) hVar.f2681c;
                            int i20 = hVar.f2680b;
                            int i21 = 0;
                            while (true) {
                                if (i21 >= jArr.length - 2 || i21 >= i20) {
                                    break;
                                }
                                int i22 = h02;
                                if ((((int) jArr[i21 + 2]) & 33554431) == i16) {
                                    long j10 = jArr[i21];
                                    i12 = i17;
                                    i13 = i18;
                                    int i23 = ((int) (j10 >> 32)) + i12;
                                    int i24 = ((int) j10) + i13;
                                    int i25 = i23 + i22;
                                    int i26 = i24 + e02;
                                    int i27 = i21 + 3;
                                    i10 = i16;
                                    while (i27 < jArr.length - 2 && i27 < i20) {
                                        int i28 = i27 + 2;
                                        int i29 = i20;
                                        long j11 = jArr[i28];
                                        int i30 = i27;
                                        if ((((int) j11) & 33554431) == i19) {
                                            long j12 = jArr[i30];
                                            int i31 = i23 - ((int) (j12 >> 32));
                                            int i32 = i24 - ((int) j12);
                                            jArr[i30] = (i23 << 32) | (i24 & 4294967295L);
                                            jArr[i30 + 1] = (i25 << 32) | (i26 & 4294967295L);
                                            jArr[i28] = j11 | (((j11 >> 63) & 1) << 60);
                                            if (i31 != 0 || i32 != 0) {
                                                hVar.k((j11 & a.f3876b) | (((i30 + 3) & 33554431) << 25), i31, i32);
                                            }
                                        } else {
                                            i27 = i30 + 3;
                                            i20 = i29;
                                        }
                                    }
                                    i11 = i20;
                                    i21 = i27;
                                } else {
                                    i10 = i16;
                                    i11 = i20;
                                    i12 = i17;
                                    i13 = i18;
                                }
                                i21 += 3;
                                h02 = i22;
                                i17 = i12;
                                i18 = i13;
                                i16 = i10;
                                i20 = i11;
                            }
                        } else {
                            int i33 = (int) (c10 >> 32);
                            int i34 = (int) (c10 & 4294967295L);
                            int i35 = i33 + h02;
                            int i36 = i34 + e02;
                            int i37 = i14 & 33554431;
                            long[] jArr2 = (long[]) hVar.f2681c;
                            int i38 = hVar.f2680b;
                            int i39 = 0;
                            while (true) {
                                if (i39 >= jArr2.length - 2 || i39 >= i38) {
                                    break;
                                }
                                int i40 = i39 + 2;
                                long[] jArr3 = jArr2;
                                int i41 = i38;
                                long j13 = jArr3[i40];
                                int i42 = i39;
                                if ((((int) j13) & 33554431) == i37) {
                                    long j14 = jArr3[i42];
                                    jArr3[i42] = (i33 << 32) | (i34 & 4294967295L);
                                    jArr3[i42 + 1] = (i35 << 32) | (i36 & 4294967295L);
                                    jArr3[i40] = j13 | (((j13 >> 63) & 1) << 60);
                                    int i43 = i33 - ((int) (j14 >> 32));
                                    int i44 = i34 - ((int) j14);
                                    if (i43 != 0) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (i44 != 0) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z10 | z11) {
                                        hVar.k((j13 & a.f3876b) | (((i42 + 3) & 33554431) << 25), i43, i44);
                                    }
                                } else {
                                    i39 = i42 + 3;
                                    jArr2 = jArr3;
                                    i38 = i41;
                                }
                            }
                        }
                        this.f3881d = true;
                    }
                } else {
                    f0Var.W = true;
                    boolean d10 = z0Var.d(1024);
                    boolean d11 = z0Var.d(16);
                    boolean a10 = this.f3879b.f3900a.a(i14);
                    if (u10 != null) {
                        int i45 = u10.Q;
                        int i46 = (int) (c10 >> 32);
                        int i47 = (int) (c10 & 4294967295L);
                        Object[] objArr = 32;
                        int i48 = i14 & 33554431;
                        long[] jArr4 = (long[]) hVar.f2681c;
                        int i49 = hVar.f2680b;
                        int i50 = 0;
                        while (true) {
                            if (i50 >= jArr4.length - 2 || i50 >= i49) {
                                break;
                            }
                            Object[] objArr2 = objArr;
                            long[] jArr5 = jArr4;
                            if ((((int) jArr5[i50 + 2]) & i15) == i45) {
                                long j15 = jArr5[i50];
                                int i51 = ((int) (j15 >> (objArr2 == true ? 1L : 0L))) + i46;
                                int i52 = ((int) j15) + i47;
                                hVar.f(i48, i51, i52, i51 + h02, i52 + e02, i45, d10, d11, a10, i50);
                                break;
                            }
                            i50 += 3;
                            objArr = objArr2 == true ? 1 : 0;
                            jArr4 = jArr5;
                            i15 = i15;
                            i45 = i45;
                        }
                    } else {
                        int i53 = (int) (c10 >> 32);
                        int i54 = (int) (c10 & 4294967295L);
                        h.g(hVar, i14, i53, i54, i53 + h02, i54 + e02, 0, d10, d11, a10, 544);
                    }
                    this.f3881d = true;
                }
                f0Var.T = j9;
                f0Var.S = c10;
                return;
            }
            c(f0Var);
            h(f0Var);
            return;
        }
        c(f0Var);
    }

    public final void g(f0 f0Var) {
        if (f0Var.W) {
            int i10 = f0Var.Q & 33554431;
            h hVar = this.f3878a;
            long[] jArr = (long[]) hVar.f2681c;
            int i11 = hVar.f2680b;
            int i12 = 0;
            while (true) {
                if (i12 >= jArr.length - 2 || i12 >= i11) {
                    break;
                }
                int i13 = i12 + 2;
                if ((((int) jArr[i13]) & 33554431) == i10) {
                    jArr[i12] = -1;
                    jArr[i12 + 1] = -1;
                    jArr[i13] = a.f3877c;
                    break;
                }
                i12 += 3;
            }
            f0Var.W = false;
            this.f3881d = true;
            this.f3882f = true;
        }
    }

    public final void i() {
        boolean z3;
        l0 l0Var = this.f3883g;
        if (l0Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        long j7 = this.f3879b.f3902c;
        if (j7 >= 0 || !z3) {
            if (this.f3884h == j7 && z3) {
                return;
            }
            if (l0Var != null) {
                Handler handler = y2.b.f9648a;
                y2.b.f9648a.removeCallbacks(l0Var);
            }
            Handler handler2 = y2.b.f9648a;
            long currentTimeMillis = System.currentTimeMillis();
            long max = Math.max(j7, 16 + currentTimeMillis);
            this.f3884h = max;
            long j9 = max - currentTimeMillis;
            l0 l0Var2 = new l0(4, this.f3885i);
            y2.b.f9648a.postDelayed(l0Var2, j9);
            this.f3883g = l0Var2;
        }
    }
}
