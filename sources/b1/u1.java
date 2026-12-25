package b1;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.w5;
import h2.i3;
import h2.k8;
import h2.l5;
import h2.m4;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class u1 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    public /* synthetic */ u1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i10, int i11) {
        this.P = i11;
        this.R = obj;
        this.S = obj2;
        this.T = obj3;
        this.U = obj4;
        this.V = obj5;
        this.Q = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Integer) obj2).intValue();
                x1.a((s1) this.R, (o1) this.S, this.T, this.U, (b0) this.V, (k2.r) obj, k2.s.G(this.Q | 1));
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Integer) obj2).getClass();
                w5.j((String) this.R, (String) this.S, (String) this.T, (y2.r) this.U, (r8.a) this.V, (k2.r) obj, k2.s.G(7), this.Q);
                break;
            case Logger.VERBOSE /* 2 */:
                ((Integer) obj2).getClass();
                w5.h((String) this.R, (List) this.S, (String) this.T, (r8.a) this.U, (r8.c) this.V, (k2.r) obj, k2.s.G(this.Q | 1));
                break;
            case Logger.DEBUG /* 3 */:
                ((Integer) obj2).getClass();
                i3.a((h2.k0) this.R, (m4) this.S, (l5) this.T, (k8) this.U, (s2.d) this.V, (k2.r) obj, k2.s.G(this.Q | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                j1.d.b((y2.r) this.R, (j1.g) this.S, (j1.i) this.T, (j1.n0) this.U, (s2.d) this.V, (k2.r) obj, k2.s.G(this.Q | 1));
                break;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ u1(String str, String str2, String str3, y2.r rVar, r8.a aVar, int i10, int i11) {
        this.P = 1;
        this.R = str;
        this.S = str2;
        this.T = str3;
        this.U = rVar;
        this.V = aVar;
        this.Q = i11;
    }
}
