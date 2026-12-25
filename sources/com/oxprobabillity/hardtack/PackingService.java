package com.oxprobabillity.hardtack;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class PackingService extends Service {
    public static PackingService P;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        P = null;
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        P = this;
        h0.j.C(this, 72, x5.P(), 1);
        b8 b8Var = b8.f1465a;
        if (!b8.n()) {
            fe feVar = fe.f1630a;
            sd k10 = fe.k();
            if (k10 != null && k10.e == null) {
                return 1;
            }
            stopSelf();
        }
        return 1;
    }
}
