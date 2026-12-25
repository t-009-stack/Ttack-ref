package d1;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class q1 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ q1(Object obj, int i10, Object obj2, int i11) {
        this.P = i11;
        this.R = obj;
        this.Q = i10;
        this.S = obj2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    @Override // r8.c
    public final Object g(Object obj) {
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z3;
        i4.l0 l0Var;
        switch (this.P) {
            case 0:
                s1 s1Var = (s1) this.R;
                v3.c1 c1Var = (v3.c1) this.S;
                v3.b1 b1Var = (v3.b1) obj;
                int h6 = s1Var.f2587d0.f2593a.h();
                if (h6 < 0) {
                    h6 = 0;
                }
                int i14 = this.Q;
                if (h6 > i14) {
                    h6 = i14;
                }
                int i15 = -h6;
                boolean z10 = s1Var.f2588e0;
                if (z10) {
                    i10 = 0;
                } else {
                    i10 = i15;
                }
                if (!z10) {
                    i15 = 0;
                }
                b1Var.P = true;
                v3.b1.m(b1Var, c1Var, i10, i15);
                b1Var.P = false;
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.t1 t1Var = (k2.t1) this.R;
                y0.c0 c0Var = (y0.c0) this.S;
                k2.v vVar = (k2.v) obj;
                int i16 = t1Var.e;
                int i17 = this.Q;
                if (i16 == i17 && s8.j.b(c0Var, t1Var.f5680f) && (vVar instanceof k2.z)) {
                    long[] jArr = c0Var.f9554a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i18 = 0;
                        while (true) {
                            long j7 = jArr[i18];
                            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i19 = 8;
                                int i20 = 8 - ((~(i18 - length)) >>> 31);
                                int i21 = 0;
                                while (i21 < i20) {
                                    if ((255 & j7) < 128) {
                                        int i22 = (i18 << 3) + i21;
                                        Object obj2 = c0Var.f9555b[i22];
                                        if (c0Var.f9556c[i22] != i17) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            k2.z zVar = (k2.z) vVar;
                                            i13 = i19;
                                            y0.h0 h0Var = zVar.V;
                                            f2.e.M(h0Var, obj2, t1Var);
                                            i12 = i17;
                                            if (obj2 instanceof k2.f0) {
                                                k2.f0 f0Var = (k2.f0) obj2;
                                                if (!h0Var.c(f0Var)) {
                                                    f2.e.N(zVar.Y, f0Var);
                                                }
                                                y0.h0 h0Var2 = t1Var.f5681g;
                                                if (h0Var2 != null) {
                                                    h0Var2.k(obj2);
                                                }
                                            }
                                        } else {
                                            i12 = i17;
                                            i13 = i19;
                                        }
                                        if (z3) {
                                            c0Var.f(i22);
                                        }
                                    } else {
                                        i12 = i17;
                                        i13 = i19;
                                    }
                                    j7 >>= i13;
                                    i21++;
                                    i19 = i13;
                                    i17 = i12;
                                }
                                i11 = i17;
                                if (i20 != i19) {
                                }
                            } else {
                                i11 = i17;
                            }
                            if (i18 != length) {
                                i18++;
                                i17 = i11;
                            }
                        }
                    }
                }
                return c8.a0.f1343a;
            default:
                s1.p1 p1Var = (s1.p1) this.R;
                v3.c1 c1Var2 = (v3.c1) this.S;
                v3.b1 b1Var2 = (v3.b1) obj;
                int i23 = p1Var.f8391b;
                s1.f1 f1Var = p1Var.f8390a;
                n4.b0 b0Var = p1Var.f8392c;
                s1.h1 h1Var = (s1.h1) p1Var.f8393d.a();
                if (h1Var != null) {
                    l0Var = h1Var.f8323a;
                } else {
                    l0Var = null;
                }
                f1Var.a(f1.n1.P, s1.m0.l(b1Var2, i23, b0Var, l0Var, false, c1Var2.P), this.Q, c1Var2.Q);
                v3.b1.l(b1Var2, c1Var2, 0, Math.round(-f1Var.f8305a.h()));
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ q1(s1.p1 p1Var, v3.c1 c1Var, int i10) {
        this.P = 2;
        this.R = p1Var;
        this.S = c1Var;
        this.Q = i10;
    }
}
