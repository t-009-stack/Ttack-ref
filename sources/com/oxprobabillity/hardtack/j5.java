package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.io.File;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class j5 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ j5(Object obj, int i10, n1.l0 l0Var, s2.d dVar, int i11) {
        this.P = 4;
        this.S = obj;
        this.Q = i10;
        this.T = l0Var;
        this.U = dVar;
        this.R = i11;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Integer) obj2).getClass();
                w5.v(this.S, (r8.a) this.T, (r8.a) this.U, (k2.r) obj, k2.s.G(this.Q | 1), this.R);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Integer) obj2).getClass();
                e9.r0((File) this.S, (String) this.T, (r8.f) this.U, (k2.r) obj, k2.s.G(this.Q | 1), this.R);
                break;
            case Logger.VERBOSE /* 2 */:
                ((Integer) obj2).getClass();
                int G = k2.s.G(3079);
                h2.y7.k((y2.r) this.S, this.Q, (h2.a8) this.T, this.R, (h2.g7) this.U, (k2.r) obj, G);
                break;
            case Logger.DEBUG /* 3 */:
                ((Integer) obj2).getClass();
                j1.d.a((y2.r) this.S, (y2.e) this.T, (s2.d) this.U, (k2.r) obj, k2.s.G(this.Q | 1), this.R);
                break;
            default:
                ((Integer) obj2).getClass();
                n1.m.b(this.S, this.Q, (n1.l0) this.T, (s2.d) this.U, (k2.r) obj, k2.s.G(this.R | 1));
                break;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ j5(Object obj, Object obj2, c8.e eVar, int i10, int i11, int i12) {
        this.P = i12;
        this.S = obj;
        this.T = obj2;
        this.U = eVar;
        this.Q = i10;
        this.R = i11;
    }

    public /* synthetic */ j5(y2.r rVar, int i10, h2.a8 a8Var, int i11, h2.g7 g7Var, int i12) {
        this.P = 2;
        this.S = rVar;
        this.Q = i10;
        this.T = a8Var;
        this.R = i11;
        this.U = g7Var;
    }
}
