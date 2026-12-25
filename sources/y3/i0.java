package y3;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i0 implements ComponentCallbacks2 {
    public final /* synthetic */ Configuration P;
    public final /* synthetic */ d4.c Q;

    public i0(Configuration configuration, d4.c cVar) {
        this.P = configuration;
        this.Q = cVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.P;
        int updateFrom = configuration2.updateFrom(configuration);
        Iterator it = this.Q.f2857a.entrySet().iterator();
        while (it.hasNext()) {
            d4.a aVar = (d4.a) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (aVar == null || Configuration.needNewResources(updateFrom, aVar.f2854b)) {
                it.remove();
            }
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.Q.f2857a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        this.Q.f2857a.clear();
    }
}
