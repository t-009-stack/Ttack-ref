package z7;

import a8.e1;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a0 implements NsdManager.ResolveListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f10621a;

    public a0(b0 b0Var) {
        this.f10621a = b0Var;
    }

    @Override // android.net.nsd.NsdManager.ResolveListener
    public final void onResolveFailed(NsdServiceInfo nsdServiceInfo, int i10) {
        s8.j.f("i", nsdServiceInfo);
        b0 b0Var = this.f10621a;
        b0Var.f10623b.b(new e1(b0Var, (Object) null, this, 24));
    }

    @Override // android.net.nsd.NsdManager.ResolveListener
    public final void onServiceResolved(NsdServiceInfo nsdServiceInfo) {
        s8.j.f("i", nsdServiceInfo);
        b0 b0Var = this.f10621a;
        b0Var.f10623b.b(new e1(b0Var, nsdServiceInfo, this, 24));
    }
}
