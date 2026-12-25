package com.oxprobabillity.hardtack;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class fg extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i3 f1646a;

    public fg(i3 i3Var) {
        this.f1646a = i3Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        s8.j.f("n", network);
        s8.j.f("c", networkCapabilities);
        boolean z3 = true;
        if (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(3)) {
            z3 = false;
        }
        d9.z.r(h7.f1718b, null, null, new eg(z3, networkCapabilities.hasCapability(12), this.f1646a, null), 3);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        s8.j.f("n", network);
        d9.z.r(h7.f1718b, null, null, new n1(this.f1646a, null, 6), 3);
    }
}
