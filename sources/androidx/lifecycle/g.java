package androidx.lifecycle;

import com.github.luben.zstd.BuildConfig;
import java.util.HashMap;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g implements r {
    public final /* synthetic */ int P = 0;
    public final Object Q;
    public final Object R;

    public g(e eVar, r rVar) {
        s8.j.f("defaultLifecycleObserver", eVar);
        this.Q = eVar;
        this.R = rVar;
    }

    @Override // androidx.lifecycle.r
    public final void g(t tVar, n nVar) {
        switch (this.P) {
            case 0:
                e eVar = (e) this.Q;
                switch (f.f475a[nVar.ordinal()]) {
                    case BuildConfig.VERSION_CODE /* 1 */:
                        eVar.getClass();
                        break;
                    case Logger.VERBOSE /* 2 */:
                        eVar.onStart(tVar);
                        break;
                    case Logger.DEBUG /* 3 */:
                        eVar.onResume(tVar);
                        break;
                    case Logger.INFO /* 4 */:
                        eVar.getClass();
                        break;
                    case 5:
                        eVar.onStop(tVar);
                        break;
                    case 6:
                        eVar.getClass();
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                    default:
                        throw new RuntimeException();
                }
                r rVar = (r) this.R;
                if (rVar != null) {
                    rVar.g(tVar, nVar);
                    return;
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                if (nVar == n.ON_START) {
                    ((v) this.Q).f(this);
                    ((b2.s) this.R).F();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((b) this.R).f468a;
                List list = (List) hashMap.get(nVar);
                Object obj = this.Q;
                b.a(list, tVar, nVar, obj);
                b.a((List) hashMap.get(n.ON_ANY), tVar, nVar, obj);
                return;
        }
    }

    public g(s sVar) {
        this.Q = sVar;
        d dVar = d.f472c;
        Class<?> cls = sVar.getClass();
        b bVar = (b) dVar.f473a.get(cls);
        this.R = bVar == null ? dVar.a(cls, null) : bVar;
    }

    public g(v vVar, b2.s sVar) {
        this.Q = vVar;
        this.R = sVar;
    }
}
