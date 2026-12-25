package h2;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class l0 {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.v2 f4279a = new k2.r1(new f.c(5));

    /* renamed from: b, reason: collision with root package name */
    public static final k2.v2 f4280b = new k2.r1(new f.c(6));

    public static final long a(long j7, k2.r rVar) {
        rVar.c0(89374938);
        k0 k0Var = (k0) rVar.k(f4279a);
        long j9 = k0Var.f4201a;
        long j10 = k0Var.U;
        long j11 = k0Var.Q;
        long j12 = k0Var.M;
        long j13 = k0Var.f4220q;
        if (f3.s.c(j7, j9)) {
            j10 = k0Var.f4203b;
        } else if (f3.s.c(j7, k0Var.f4209f)) {
            j10 = k0Var.f4210g;
        } else if (f3.s.c(j7, k0Var.f4213j)) {
            j10 = k0Var.f4214k;
        } else if (f3.s.c(j7, k0Var.f4217n)) {
            j10 = k0Var.f4218o;
        } else if (f3.s.c(j7, k0Var.f4226w)) {
            j10 = k0Var.f4227x;
        } else if (f3.s.c(j7, k0Var.f4205c)) {
            j10 = k0Var.f4207d;
        } else if (f3.s.c(j7, k0Var.f4211h)) {
            j10 = k0Var.f4212i;
        } else if (f3.s.c(j7, k0Var.f4215l)) {
            j10 = k0Var.f4216m;
        } else if (f3.s.c(j7, k0Var.f4228y)) {
            j10 = k0Var.f4229z;
        } else if (f3.s.c(j7, k0Var.f4224u)) {
            j10 = k0Var.f4225v;
        } else {
            if (!f3.s.c(j7, k0Var.f4219p)) {
                if (f3.s.c(j7, k0Var.f4221r)) {
                    j10 = k0Var.f4222s;
                } else if (!f3.s.c(j7, k0Var.D) && !f3.s.c(j7, k0Var.F) && !f3.s.c(j7, k0Var.G) && !f3.s.c(j7, k0Var.H) && !f3.s.c(j7, k0Var.I) && !f3.s.c(j7, k0Var.J) && !f3.s.c(j7, k0Var.E)) {
                    if (f3.s.c(j7, k0Var.K) || f3.s.c(j7, k0Var.L)) {
                        j10 = j12;
                    } else if (f3.s.c(j7, k0Var.O) || f3.s.c(j7, k0Var.P)) {
                        j10 = j11;
                    } else if (!f3.s.c(j7, k0Var.S) && !f3.s.c(j7, k0Var.T)) {
                        j10 = f3.s.f3586g;
                    }
                }
            }
            j10 = j13;
        }
        if (j10 == 16) {
            j10 = ((f3.s) rVar.k(s0.f4347a)).f3588a;
        }
        rVar.q(false);
        return j10;
    }

    public static final long b(k0 k0Var, j2.f fVar) {
        switch (fVar.ordinal()) {
            case 0:
                return k0Var.f4217n;
            case BuildConfig.VERSION_CODE /* 1 */:
                return k0Var.f4226w;
            case Logger.VERBOSE /* 2 */:
                return k0Var.f4228y;
            case Logger.DEBUG /* 3 */:
                return k0Var.f4225v;
            case Logger.INFO /* 4 */:
                return k0Var.e;
            case 5:
                return k0Var.f4224u;
            case 6:
                return k0Var.f4218o;
            case 7:
                return k0Var.f4227x;
            case 8:
                return k0Var.f4229z;
            case j1.d.f4947d /* 9 */:
                return k0Var.f4203b;
            case j1.d.f4948f /* 10 */:
                return k0Var.f4207d;
            case 11:
                return k0Var.M;
            case 12:
                return k0Var.N;
            case 13:
                return k0Var.f4210g;
            case 14:
                return k0Var.f4212i;
            case j1.d.f4950h /* 15 */:
                return k0Var.Q;
            case 16:
                return k0Var.R;
            case 17:
                return k0Var.f4220q;
            case 18:
                return k0Var.f4222s;
            case 19:
                return k0Var.f4214k;
            case 20:
                return k0Var.f4216m;
            case 21:
                return k0Var.U;
            case 22:
                return k0Var.V;
            case 23:
                return k0Var.A;
            case 24:
                return k0Var.B;
            case 25:
                return k0Var.f4201a;
            case 26:
                return k0Var.f4205c;
            case 27:
                return k0Var.K;
            case 28:
                return k0Var.L;
            case 29:
                return k0Var.C;
            case 30:
                return k0Var.f4209f;
            case 31:
                return k0Var.f4211h;
            case 32:
                return k0Var.O;
            case 33:
                return k0Var.P;
            case 34:
                return k0Var.f4219p;
            case 35:
                return k0Var.D;
            case 36:
                return k0Var.F;
            case 37:
                return k0Var.G;
            case 38:
                return k0Var.H;
            case 39:
                return k0Var.I;
            case 40:
                return k0Var.J;
            case 41:
                return k0Var.E;
            case 42:
                return k0Var.f4223t;
            case 43:
                return k0Var.f4221r;
            case 44:
                return k0Var.f4213j;
            case 45:
                return k0Var.f4215l;
            case 46:
                return k0Var.S;
            case 47:
                return k0Var.T;
            default:
                throw new RuntimeException();
        }
    }

    public static final long c(j2.f fVar, k2.r rVar) {
        return b((k0) rVar.k(f4279a), fVar);
    }

    public static k0 d() {
        long j7 = j2.e.f5256z;
        return new k0(j7, j2.e.f5240j, j2.e.A, j2.e.f5241k, j2.e.e, j2.e.E, j2.e.f5244n, j2.e.F, j2.e.f5245o, j2.e.R, j2.e.f5250t, j2.e.S, j2.e.f5251u, j2.e.f5232a, j2.e.f5237g, j2.e.I, j2.e.f5248r, j2.e.Q, j2.e.f5249s, j7, j2.e.f5236f, j2.e.f5235d, j2.e.f5233b, j2.e.f5238h, j2.e.f5234c, j2.e.f5239i, j2.e.f5254x, j2.e.f5255y, j2.e.D, j2.e.J, j2.e.P, j2.e.K, j2.e.L, j2.e.M, j2.e.N, j2.e.O, j2.e.B, j2.e.C, j2.e.f5242l, j2.e.f5243m, j2.e.G, j2.e.H, j2.e.f5246p, j2.e.f5247q, j2.e.T, j2.e.U, j2.e.f5252v, j2.e.f5253w);
    }
}
