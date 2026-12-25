package e0;

import a8.u0;
import com.github.luben.zstd.BuildConfig;
import f0.x0;
import java.util.Map;
import n0.k;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class d implements k5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3010a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3011b;

    public /* synthetic */ d(int i10, Object obj) {
        this.f3010a = i10;
        this.f3011b = obj;
    }

    @Override // k5.a
    public final void accept(Object obj) {
        int i10 = this.f3010a;
        Object obj2 = this.f3011b;
        switch (i10) {
            case 0:
                ((u0) obj2).getClass();
                f2.a.e();
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                z.j jVar = (z.j) obj;
                for (Map.Entry entry : ((Map) obj2).entrySet()) {
                    int i11 = jVar.f10492b - ((p0.b) entry.getKey()).f7514f;
                    if (((p0.b) entry.getKey()).f7515g) {
                        i11 = -i11;
                    }
                    int i12 = g0.f.i(i11);
                    k kVar = (k) entry.getValue();
                    kVar.getClass();
                    f2.a.I(new n0.i(kVar, i12, -1));
                }
                return;
            case Logger.VERBOSE /* 2 */:
                x0 x0Var = (x0) obj2;
                f2.c.q("SurfaceViewImpl", "Safe to release surface.");
                if (x0Var != null) {
                    x0Var.c();
                    return;
                }
                return;
            default:
                ((z4.i) obj2).a((z.i) obj);
                return;
        }
    }
}
