package z7;

import a8.e1;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import com.oxprobabillity.hardtack.kn;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z implements NsdManager.RegistrationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f10697a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10698b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f10699c;

    public z(b0 b0Var, String str, u uVar) {
        this.f10697a = b0Var;
        this.f10698b = str;
        this.f10699c = uVar;
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onRegistrationFailed(NsdServiceInfo nsdServiceInfo, int i10) {
        s8.j.f("i", nsdServiceInfo);
        b0 b0Var = this.f10697a;
        b0Var.f10623b.b(new e1(b0Var, this, this.f10699c, 26));
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onServiceRegistered(NsdServiceInfo nsdServiceInfo) {
        s8.j.f("i", nsdServiceInfo);
        b0 b0Var = this.f10697a;
        b0Var.f10623b.b(new kn(b0Var, this, nsdServiceInfo, this.f10698b, this.f10699c));
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onServiceUnregistered(NsdServiceInfo nsdServiceInfo) {
        s8.j.f("i", nsdServiceInfo);
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onUnregistrationFailed(NsdServiceInfo nsdServiceInfo, int i10) {
        s8.j.f("i", nsdServiceInfo);
    }
}
