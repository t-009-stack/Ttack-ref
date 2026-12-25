package a1;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.id;
import com.oxprobabillity.hardtack.im;
import com.oxprobabillity.hardtack.jd;
import com.oxprobabillity.hardtack.rd;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j implements k2.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f50b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f51c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f52d;

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, int i10) {
        this.f49a = i10;
        this.f50b = obj;
        this.f51c = obj2;
        this.f52d = obj3;
    }

    @Override // k2.h0
    public final void a() {
        switch (this.f49a) {
            case 0:
                w2.p pVar = (w2.p) this.f50b;
                Object obj = this.f51c;
                pVar.remove(obj);
                ((y) this.f52d).f101c.k(obj);
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((s8.q) this.f50b).P = true;
                t0.g gVar = (t0.g) ((a9.l) this.f51c).Q;
                if (gVar != null) {
                    gVar.f8557a.f();
                }
                ((ExecutorService) this.f52d).shutdown();
                return;
            case Logger.VERBOSE /* 2 */:
                ((androidx.lifecycle.t) this.f50b).g().f((jd) this.f51c);
                id idVar = rd.f2112b;
                id idVar2 = (id) this.f52d;
                if (idVar == idVar2) {
                    rd.f2112b = null;
                }
                idVar2.f1780h.a();
                return;
            case Logger.DEBUG /* 3 */:
                ((r8.a) this.f50b).a();
                ((androidx.lifecycle.t) this.f51c).g().f((jd) this.f52d);
                return;
            case Logger.INFO /* 4 */:
                v2.e eVar = (v2.e) this.f50b;
                y0.h0 h0Var = eVar.Q;
                Object obj2 = this.f51c;
                Object k10 = h0Var.k(obj2);
                v2.k kVar = (v2.k) this.f52d;
                if (k10 == kVar) {
                    Map map = eVar.P;
                    Map d10 = kVar.d();
                    if (d10.isEmpty()) {
                        map.remove(obj2);
                        return;
                    } else {
                        map.put(obj2, d10);
                        return;
                    }
                }
                return;
            case 5:
                ((androidx.lifecycle.t) this.f50b).g().f((x5.a) this.f51c);
                im imVar = (im) ((a9.l) this.f52d).Q;
                if (imVar != null) {
                    imVar.f1801a.unregisterListener(imVar.f1802b);
                    return;
                }
                return;
            default:
                ((androidx.lifecycle.t) this.f50b).g().f((x5.a) this.f51c);
                c.f fVar = (c.f) ((a9.l) this.f52d).Q;
                if (fVar != null) {
                    fVar.a();
                    return;
                }
                return;
        }
    }
}
