package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class a4 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;

    public /* synthetic */ a4(r8.a aVar, boolean z3, s2.d dVar, int i10) {
        this.P = 1;
        this.Q = aVar;
        this.R = z3;
        this.T = dVar;
        this.S = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Integer) obj2).intValue();
                int G = k2.s.G(this.S | 1);
                w5.t(this.R, (r8.a) this.Q, (List) this.T, (k2.r) obj, G);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Integer) obj2).getClass();
                int G2 = k2.s.G(this.S | 1);
                w5.D((r8.a) this.Q, this.R, (s2.d) this.T, (k2.r) obj, G2);
                break;
            case Logger.VERBOSE /* 2 */:
                ((Integer) obj2).getClass();
                int G3 = k2.s.G(this.S | 1);
                d2.f1.e((y2.r) this.T, (r8.a) this.Q, this.R, (k2.r) obj, G3);
                break;
            case Logger.DEBUG /* 3 */:
                ((Integer) obj2).getClass();
                int G4 = k2.s.G(this.S | 1);
                d2.f1.g(this.R, (t4.j) this.Q, (d2.v1) this.T, (k2.r) obj, G4);
                break;
            default:
                ((Integer) obj2).getClass();
                int G5 = k2.s.G(1);
                h2.y7.d((y2.r) this.Q, (h2.l) this.T, this.S, this.R, (k2.r) obj, G5);
                break;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ a4(y2.r rVar, h2.l lVar, int i10, boolean z3, int i11) {
        this.P = 4;
        this.Q = rVar;
        this.T = lVar;
        this.S = i10;
        this.R = z3;
    }

    public /* synthetic */ a4(y2.r rVar, r8.a aVar, boolean z3, int i10) {
        this.P = 2;
        this.T = rVar;
        this.Q = aVar;
        this.R = z3;
        this.S = i10;
    }

    public /* synthetic */ a4(boolean z3, Object obj, Object obj2, int i10, int i11) {
        this.P = i11;
        this.R = z3;
        this.Q = obj;
        this.T = obj2;
        this.S = i10;
    }
}
