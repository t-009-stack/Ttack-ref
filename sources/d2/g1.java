package d2;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.n2;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class g1 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ u4.c Q;
    public final /* synthetic */ k2.z0 R;

    public /* synthetic */ g1(u4.c cVar, k2.z0 z0Var, int i10) {
        this.P = i10;
        this.Q = cVar;
        this.R = z0Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.P) {
            case 0:
                return d1.f1.a(new n2(2, (r8.a) obj), new g1(this.Q, this.R, 1));
            case BuildConfig.VERSION_CODE /* 1 */:
                float b10 = u4.h.b(((u4.h) obj).f8672a);
                u4.c cVar = this.Q;
                this.R.setValue(new u4.l((cVar.P(b10) << 32) | (cVar.P(u4.h.a(r7.f8672a)) & 4294967295L)));
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                return d1.f1.a(new n2(3, (r8.a) obj), new g1(this.Q, this.R, 3));
            default:
                float b11 = u4.h.b(((u4.h) obj).f8672a);
                u4.c cVar2 = this.Q;
                this.R.setValue(new u4.l((cVar2.P(b11) << 32) | (cVar2.P(u4.h.a(r7.f8672a)) & 4294967295L)));
                return c8.a0.f1343a;
        }
    }
}
