package x3;

import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class n0 extends v3.c1 implements x0, v3.p0 {
    public k0 U;
    public r8.c V;
    public q1 W;
    public boolean X;
    public boolean Y;
    public boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    public final v3.k0 f9363a0 = new v3.k0(0, this);

    /* renamed from: b0, reason: collision with root package name */
    public m.n f9364b0;

    /* renamed from: c0, reason: collision with root package name */
    public y0.h0 f9365c0;

    public static void J0(c1 c1Var) {
        f0 f0Var;
        g0 g0Var;
        c1 c1Var2 = c1Var.f9265e0;
        f0 f0Var2 = c1Var.f9264d0;
        if (c1Var2 != null) {
            f0Var = c1Var2.f9264d0;
        } else {
            f0Var = null;
        }
        if (!s8.j.b(f0Var, f0Var2)) {
            f0Var2.f9312w0.f9347p.f9425m0.f();
            return;
        }
        a w10 = f0Var2.f9312w0.f9347p.w();
        if (w10 != null && (g0Var = ((v0) w10).f9425m0) != null) {
            g0Var.f();
        }
    }

    public abstract v3.u C0();

    public abstract boolean D0();

    public abstract f0 E0();

    public abstract v3.o0 F0();

    public abstract n0 G0();

    public abstract long H0();

    public final k0 I0() {
        k0 k0Var = this.U;
        if (k0Var == null) {
            k0 k0Var2 = new k0(this);
            this.U = k0Var2;
            return k0Var2;
        }
        return k0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K0(y0.i0 i0Var) {
        f0 f0Var;
        Object[] objArr = i0Var.f9577b;
        long[] jArr = i0Var.f9576a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128 && (f0Var = (f0) ((c2) objArr[(i10 << 3) + i12]).get()) != null) {
                            if (o()) {
                                f0Var.U(false);
                            } else {
                                f0Var.W(false);
                            }
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        return;
                    }
                }
                if (i10 != length) {
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    public abstract void L0();

    @Override // v3.p0
    public final v3.o0 Q(int i10, int i11, Map map, r8.c cVar, r8.c cVar2) {
        if ((i10 & (-16777216)) != 0 || ((-16777216) & i11) != 0) {
            u3.a.b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new m0(i10, i11, map, cVar, cVar2, this);
    }

    @Override // v3.c1
    public final int d0(v3.a aVar) {
        int u02;
        long j7;
        if (!D0() || (u02 = u0(aVar)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        if (aVar instanceof v3.q1) {
            j7 = this.T >> 32;
        } else {
            j7 = this.T & 4294967295L;
        }
        return u02 + ((int) j7);
    }

    @Override // x3.x0
    public final void m(boolean z3) {
        f0 f0Var;
        b0 b0Var;
        n0 G0 = G0();
        b0 b0Var2 = null;
        if (G0 != null) {
            f0Var = G0.E0();
        } else {
            f0Var = null;
        }
        if (s8.j.b(f0Var, E0())) {
            this.X = z3;
            return;
        }
        if (f0Var != null) {
            b0Var = f0Var.f9312w0.f9336d;
        } else {
            b0Var = null;
        }
        if (b0Var != b0.R) {
            if (f0Var != null) {
                b0Var2 = f0Var.f9312w0.f9336d;
            }
            if (b0Var2 != b0.S) {
                return;
            }
        }
        this.X = z3;
    }

    @Override // v3.p
    public boolean o() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s0(x3.f0 r32, v3.m r33) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.n0.s0(x3.f0, v3.m):void");
    }

    public abstract int u0(v3.a aVar);

    /* JADX WARN: Multi-variable type inference failed */
    public final void v0(q1 q1Var, long j7, long j9) {
        boolean z3;
        char c10;
        long j10;
        long j11;
        long j12;
        f0 f0Var;
        boolean z10;
        int i10;
        char c11;
        long j13;
        n0 n0Var;
        y0.i0 i0Var;
        o1 snapshotObserver;
        y0.h0 h0Var = this.f9365c0;
        m.n nVar = this.f9364b0;
        if (nVar == null) {
            nVar = new m.n();
            this.f9364b0 = nVar;
        }
        m.n nVar2 = nVar;
        m1 m1Var = E0().f9294d0;
        if (m1Var != null && (snapshotObserver = ((y3.t) m1Var).getSnapshotObserver()) != null) {
            snapshotObserver.f9372a.c(q1Var, d.S, new l0(this, j7, j9, q1Var));
        }
        boolean o10 = o();
        y0.i0 i0Var2 = (y0.i0) nVar2.e;
        y0.i0 i0Var3 = (y0.i0) nVar2.f6401f;
        int i11 = nVar2.f6397a;
        for (int i12 = 0; i12 < i11; i12++) {
            byte b10 = ((byte[]) nVar2.f6400d)[i12];
            if (b10 == 3) {
                v3.m mVar = ((v3.m[]) nVar2.f6398b)[i12];
                s8.j.c(mVar);
                i0Var3.j(mVar);
            } else if (b10 != 0 && h0Var != null) {
                v3.m mVar2 = ((v3.m[]) nVar2.f6398b)[i12];
                s8.j.c(mVar2);
                y0.i0 i0Var4 = (y0.i0) h0Var.k(mVar2);
                if (i0Var4 != null) {
                    i0Var2.k(i0Var4);
                }
            }
        }
        int i13 = nVar2.f6397a;
        int i14 = 0;
        for (int i15 = 0; i15 < i13; i15++) {
            byte[] bArr = (byte[]) nVar2.f6400d;
            if (bArr[i15] == 2) {
                i14++;
            } else if (i14 > 0) {
                v3.m[] mVarArr = (v3.m[]) nVar2.f6398b;
                mVarArr[i15 - i14] = mVarArr[i15];
            }
            bArr[i15] = 2;
        }
        int i16 = nVar2.f6397a;
        for (int i17 = i16 - i14; i17 < i16; i17++) {
            ((v3.m[]) nVar2.f6398b)[i17] = null;
        }
        nVar2.f6397a -= i14;
        n0 G0 = G0();
        Object[] objArr = i0Var3.f9577b;
        long[] jArr = i0Var3.f9576a;
        int length = jArr.length - 2;
        char c12 = 7;
        long j14 = -9187201950435737472L;
        int i18 = 8;
        if (length >= 0) {
            j11 = 128;
            int i19 = 0;
            while (true) {
                long j15 = jArr[i19];
                j12 = 255;
                if ((((~j15) << c12) & j15 & j14) != j14) {
                    int i20 = 8 - ((~(i19 - length)) >>> 31);
                    int i21 = 0;
                    while (i21 < i20) {
                        if ((j15 & 255) < 128) {
                            c11 = c12;
                            v3.m mVar3 = (v3.m) objArr[(i19 << 3) + i21];
                            j13 = j14;
                            if (G0 == null) {
                                n0Var = this;
                            } else {
                                n0Var = G0;
                            }
                            i10 = i18;
                            n0 n0Var2 = n0Var;
                            while (true) {
                                m.n nVar3 = n0Var2.f9364b0;
                                if (nVar3 != null) {
                                    z10 = o10;
                                    if (d8.l.Q((v3.m[]) nVar3.f6398b, mVar3)) {
                                        break;
                                    }
                                } else {
                                    z10 = o10;
                                }
                                n0 G02 = n0Var2.G0();
                                if (G02 == null) {
                                    break;
                                }
                                n0Var2 = G02;
                                o10 = z10;
                            }
                            y0.h0 h0Var2 = n0Var2.f9365c0;
                            if (h0Var2 != null) {
                                i0Var = (y0.i0) h0Var2.k(mVar3);
                            } else {
                                i0Var = null;
                            }
                            if (i0Var != null) {
                                n0Var.K0(i0Var);
                            }
                        } else {
                            z10 = o10;
                            i10 = i18;
                            c11 = c12;
                            j13 = j14;
                        }
                        j15 >>= i10;
                        i21++;
                        c12 = c11;
                        j14 = j13;
                        i18 = i10;
                        o10 = z10;
                    }
                    z3 = o10;
                    c10 = c12;
                    j10 = j14;
                    if (i20 != i18) {
                        break;
                    }
                } else {
                    z3 = o10;
                    c10 = c12;
                    j10 = j14;
                }
                if (i19 == length) {
                    break;
                }
                i19++;
                c12 = c10;
                j14 = j10;
                o10 = z3;
                i18 = 8;
            }
        } else {
            z3 = o10;
            c10 = 7;
            j10 = -9187201950435737472L;
            j11 = 128;
            j12 = 255;
        }
        i0Var3.b();
        Object[] objArr2 = i0Var2.f9577b;
        long[] jArr2 = i0Var2.f9576a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i22 = 0;
            while (true) {
                long j16 = jArr2[i22];
                if ((((~j16) << c10) & j16 & j10) != j10) {
                    int i23 = 8 - ((~(i22 - length2)) >>> 31);
                    for (int i24 = 0; i24 < i23; i24++) {
                        if ((j16 & j12) < j11 && (f0Var = (f0) ((c2) objArr2[(i22 << 3) + i24]).get()) != null) {
                            if (z3) {
                                f0Var.U(false);
                            } else {
                                f0Var.W(false);
                            }
                        }
                        j16 >>= 8;
                    }
                    if (i23 != 8) {
                        break;
                    }
                }
                if (i22 == length2) {
                    break;
                } else {
                    i22++;
                }
            }
        }
        i0Var2.b();
    }

    public final void w0(v3.o0 o0Var) {
        boolean z3;
        long j7;
        long j9;
        y0.h0 h0Var = this.f9365c0;
        if (!this.Z) {
            r8.c f10 = o0Var.f();
            boolean z10 = false;
            if (f10 == null) {
                if (h0Var != null) {
                    Object[] objArr = h0Var.f9572c;
                    long[] jArr = h0Var.f9570a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j10 = jArr[i10];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i11 = 8 - ((~(i10 - length)) >>> 31);
                                for (int i12 = 0; i12 < i11; i12++) {
                                    if ((255 & j10) < 128) {
                                        K0((y0.i0) objArr[(i10 << 3) + i12]);
                                    }
                                    j10 >>= 8;
                                }
                                if (i11 != 8) {
                                    break;
                                }
                            }
                            if (i10 == length) {
                                break;
                            } else {
                                i10++;
                            }
                        }
                    }
                    h0Var.a();
                    return;
                }
                return;
            }
            if (this.V != f10) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3 && I0().P) {
                v3.u C0 = C0();
                long l02 = f2.h.l0(C0.a(0L));
                long M = C0.M();
                if (!u4.j.a(l02, I0().Q) || !u4.l.a(M, I0().R)) {
                    z10 = true;
                }
                j9 = l02;
                j7 = M;
                z3 = z10;
            } else {
                j7 = 0;
                j9 = 9223372034707292159L;
            }
            if (z3) {
                q1 q1Var = this.W;
                if (q1Var != null) {
                    q1Var.P = o0Var;
                } else {
                    q1Var = new q1(o0Var, this);
                    this.W = q1Var;
                }
                v0(q1Var, j9, j7);
                this.V = o0Var.f();
            }
        }
    }

    public abstract n0 y0();
}
