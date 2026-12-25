package z7;

import a8.e1;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y implements NsdManager.DiscoveryListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f10696a;

    public y(b0 b0Var) {
        this.f10696a = b0Var;
    }

    public final void a(r8.a aVar) {
        b0 b0Var = this.f10696a;
        b0Var.f10623b.b(new e1(b0Var, this, aVar, 25));
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onDiscoveryStarted(String str) {
        s8.j.f("type", str);
        a(new v(this.f10696a, 3));
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onDiscoveryStopped(String str) {
        s8.j.f("type", str);
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onServiceFound(NsdServiceInfo nsdServiceInfo) {
        s8.j.f("i", nsdServiceInfo);
        a(new x(nsdServiceInfo, this.f10696a, 0));
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onServiceLost(NsdServiceInfo nsdServiceInfo) {
        s8.j.f("i", nsdServiceInfo);
        a(new x(nsdServiceInfo, this.f10696a, 1));
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onStartDiscoveryFailed(String str, int i10) {
        s8.j.f("type", str);
        a(new v(this.f10696a, 4));
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onStopDiscoveryFailed(String str, int i10) {
        s8.j.f("type", str);
    }
}
