package com.oxprobabillity.hardtack;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class GuidanceService extends Service {
    public static GuidanceService P = null;
    public static String Q = "";

    public final Notification a() {
        e9.e1(2, "guidance", e9.F1("Route guidance", new Object[0], null, null, 28));
        c8.j E1 = e9.E1();
        String str = (String) E1.P;
        String str2 = (String) E1.Q;
        PendingIntent service = PendingIntent.getService(this, 1, new Intent(this, (Class<?>) GuidanceService.class).setAction("end"), 67108864);
        b5.b bVar = new b5.b(this, "guidance");
        bVar.f821u.icon = 2131165285;
        bVar.e = b5.b.b(str);
        bVar.f806f = b5.b.b(str2);
        bVar.c(2);
        bVar.c(8);
        bVar.f822v = true;
        bVar.f815o = "navigation";
        bVar.f817q = 1;
        bVar.f819s = 1;
        bVar.f807g = e9.r1("map");
        bVar.f803b.add(new b5.a(e9.F1("End", new Object[0], null, null, 28), service));
        Notification a10 = bVar.a();
        s8.j.e("build(...)", a10);
        return a10;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        P = null;
        Q = BuildConfig.FLAVOR;
        super.onDestroy();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
    
        if (com.oxprobabillity.hardtack.rd.k() == false) goto L18;
     */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int onStartCommand(android.content.Intent r2, int r3, int r4) {
        /*
            r1 = this;
            if (r2 == 0) goto L7
            java.lang.String r2 = r2.getAction()
            goto L8
        L7:
            r2 = 0
        L8:
            java.lang.String r3 = "end"
            boolean r2 = s8.j.b(r2, r3)
            r3 = 2
            if (r2 == 0) goto L1a
            com.oxprobabillity.hardtack.rd r2 = com.oxprobabillity.hardtack.rd.f2111a
            com.oxprobabillity.hardtack.rd.g()
            r1.stopSelf()
            return r3
        L1a:
            com.oxprobabillity.hardtack.GuidanceService.P = r1
            android.app.Notification r2 = r1.a()     // Catch: java.lang.Throwable -> L2a
            r4 = 8
            r0 = 73
            h0.j.C(r1, r0, r2, r4)     // Catch: java.lang.Throwable -> L2a
            c8.a0 r2 = c8.a0.f1343a     // Catch: java.lang.Throwable -> L2a
            goto L2f
        L2a:
            r2 = move-exception
            c8.l r2 = za.b.d(r2)
        L2f:
            boolean r2 = r2 instanceof c8.l
            if (r2 != 0) goto L3b
            com.oxprobabillity.hardtack.rd r2 = com.oxprobabillity.hardtack.rd.f2111a
            boolean r2 = com.oxprobabillity.hardtack.rd.k()
            if (r2 != 0) goto L3e
        L3b:
            r1.stopSelf()
        L3e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.GuidanceService.onStartCommand(android.content.Intent, int, int):int");
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        rd rdVar = rd.f2111a;
        rd.g();
        stopSelf();
    }
}
