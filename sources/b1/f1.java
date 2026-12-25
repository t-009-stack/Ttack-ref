package b1;

import com.github.luben.zstd.BuildConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class f1 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ r8.c Q;

    public /* synthetic */ f1(r8.c cVar, int i10) {
        this.P = i10;
        this.Q = cVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        int i10 = this.P;
        r8.c cVar = this.Q;
        switch (i10) {
            case 0:
                Long l10 = (Long) obj;
                l10.longValue();
                return cVar.g(l10);
            case BuildConfig.VERSION_CODE /* 1 */:
                d3.z zVar = (d3.z) obj;
                s8.j.f("it", zVar);
                cVar.g(Boolean.valueOf(((d3.a0) zVar).b()));
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                Map map = (Map) obj;
                s8.j.f("r", map);
                Collection values = map.values();
                boolean z3 = true;
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!((Boolean) it.next()).booleanValue()) {
                                z3 = false;
                            }
                        }
                    }
                }
                cVar.g(Boolean.valueOf(z3));
                return c8.a0.f1343a;
            default:
                w2.f fVar = (w2.f) cVar.g((w2.j) obj);
                synchronized (w2.l.f9156c) {
                    w2.l.f9157d = w2.l.f9157d.e(fVar.g());
                }
                return fVar;
        }
    }
}
