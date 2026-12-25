package y3;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j0 implements ComponentCallbacks2 {
    public final /* synthetic */ d4.d P;

    public j0(d4.d dVar) {
        this.P = dVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        d4.d dVar = this.P;
        synchronized (dVar) {
            dVar.f2858a.c();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        d4.d dVar = this.P;
        synchronized (dVar) {
            dVar.f2858a.c();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        d4.d dVar = this.P;
        synchronized (dVar) {
            dVar.f2858a.c();
        }
    }
}
