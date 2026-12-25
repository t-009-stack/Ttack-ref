package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class j2 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ j2(h2.j8 j8Var, k2.z0 z0Var, s2.d dVar, int i10) {
        this.P = 6;
        this.R = j8Var;
        this.S = z0Var;
        this.T = dVar;
        this.Q = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Integer) obj2).intValue();
                x5.s((String) this.R, (r8.a) this.S, (r8.c) this.T, (k2.r) obj, k2.s.G(this.Q | 1));
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Integer) obj2).intValue();
                lk.b((t3) this.R, (np) this.S, (Integer) this.T, (k2.r) obj, k2.s.G(this.Q | 1));
                break;
            case Logger.VERBOSE /* 2 */:
                ((Integer) obj2).getClass();
                d2.f1.a((d2.p) this.R, (y2.e) this.S, (s2.d) this.T, (k2.r) obj, k2.s.G(this.Q | 1));
                break;
            case Logger.DEBUG /* 3 */:
                ((Integer) obj2).getClass();
                e1.g.b((y2.r) this.R, (e1.c) this.S, (r8.c) this.T, (k2.r) obj, k2.s.G(1), this.Q);
                break;
            case Logger.INFO /* 4 */:
                ((Integer) obj2).getClass();
                e1.g.a((e1.c) this.R, (y2.r) this.S, (s2.d) this.T, (k2.r) obj, k2.s.G(this.Q | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                int G = k2.s.G(7);
                h2.q2.f((y2.r) this.R, this.Q, (r8.c) this.T, (h2.a1) this.S, (k2.r) obj, G);
                break;
            case 6:
                ((Integer) obj2).getClass();
                i2.h.e((h2.j8) this.R, (k2.z0) this.S, (s2.d) this.T, (k2.r) obj, k2.s.G(this.Q | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                int G2 = k2.s.G(1);
                n1.m.d((n1.a0) this.R, this.S, this.Q, this.T, (k2.r) obj, G2);
                break;
            case 8:
                ((Integer) obj2).getClass();
                int G3 = k2.s.G(this.Q | 1);
                ((n1.z0) this.R).a(this.S, (s2.d) this.T, (k2.r) obj, G3);
                break;
            case j1.d.f4947d /* 9 */:
                ((Integer) obj2).intValue();
                ((s1.k1) this.R).b((Object[]) this.S, (r8.c) this.T, (k2.r) obj, k2.s.G(this.Q | 1));
                break;
            case j1.d.f4948f /* 10 */:
                ((Integer) obj2).intValue();
                int G4 = k2.s.G(this.Q) | 1;
                ((s2.d) this.R).h(this.S, this.T, (k2.r) obj, G4);
                break;
            case 11:
                ((Integer) obj2).getClass();
                int G5 = k2.s.G(this.Q | 1);
                ((v2.e) this.R).a(this.S, (s2.d) this.T, (k2.r) obj, G5);
                break;
            case 12:
                ((Integer) obj2).intValue();
                x1.i.c((v1.g) this.R, (z1.e) this.T, (r8.a) this.S, (k2.r) obj, k2.s.G(this.Q | 1));
                break;
            case 13:
                ((Integer) obj2).intValue();
                f2.d.c((androidx.lifecycle.t) this.R, (x5.c) this.S, (r8.c) this.T, (k2.r) obj, k2.s.G(this.Q | 1));
                break;
            case 14:
                ((Integer) obj2).intValue();
                f2.d.e((androidx.lifecycle.t) this.R, (x5.d) this.S, (r8.c) this.T, (k2.r) obj, k2.s.G(this.Q | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                f2.d.f((y2.r) this.R, (k2.r1) this.S, (s2.d) this.T, (k2.r) obj, k2.s.G(this.Q | 1));
                break;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ j2(Object obj, Object obj2, Object obj3, int i10, int i11) {
        this.P = i11;
        this.R = obj;
        this.S = obj2;
        this.T = obj3;
        this.Q = i10;
    }

    public /* synthetic */ j2(n1.a0 a0Var, Object obj, int i10, Object obj2, int i11) {
        this.P = 7;
        this.R = a0Var;
        this.S = obj;
        this.Q = i10;
        this.T = obj2;
    }

    public /* synthetic */ j2(v1.g gVar, z1.e eVar, r8.a aVar, int i10) {
        this.P = 12;
        this.R = gVar;
        this.T = eVar;
        this.S = aVar;
        this.Q = i10;
    }

    public /* synthetic */ j2(y2.r rVar, int i10, r8.c cVar, h2.a1 a1Var, int i11) {
        this.P = 5;
        this.R = rVar;
        this.Q = i10;
        this.T = cVar;
        this.S = a1Var;
    }

    public /* synthetic */ j2(y2.r rVar, e1.c cVar, r8.c cVar2, int i10, int i11) {
        this.P = 3;
        this.R = rVar;
        this.S = cVar;
        this.T = cVar2;
        this.Q = i11;
    }
}
