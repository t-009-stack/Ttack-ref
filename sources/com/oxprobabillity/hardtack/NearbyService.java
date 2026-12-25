package com.oxprobabillity.hardtack;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class NearbyService extends Service {
    public static NearbyService P;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.app.Notification a() {
        /*
            r9 = this;
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r2 = "Nearby chat and beacon"
            r3 = 0
            r4 = 28
            java.lang.String r1 = com.oxprobabillity.hardtack.e9.F1(r2, r1, r3, r3, r4)
            r2 = 1
            java.lang.String r5 = "nearby"
            com.oxprobabillity.hardtack.e9.e1(r2, r5, r1)
            com.oxprobabillity.hardtack.h0 r1 = com.oxprobabillity.hardtack.h0.f1687a
            boolean r1 = com.oxprobabillity.hardtack.h0.a()
            if (r1 == 0) goto L2e
            com.oxprobabillity.hardtack.uk r1 = com.oxprobabillity.hardtack.uk.f2252a
            r1.getClass()
            boolean r1 = com.oxprobabillity.hardtack.uk.c()
            if (r1 == 0) goto L2e
            java.lang.String r1 = "Beacon and nearby chat are on"
            java.lang.Object[] r6 = new java.lang.Object[r0]
            java.lang.String r1 = com.oxprobabillity.hardtack.e9.F1(r1, r6, r3, r3, r4)
            goto L45
        L2e:
            boolean r1 = com.oxprobabillity.hardtack.h0.a()
            if (r1 == 0) goto L3d
            java.lang.String r1 = "The beacon is on"
            java.lang.Object[] r6 = new java.lang.Object[r0]
            java.lang.String r1 = com.oxprobabillity.hardtack.e9.F1(r1, r6, r3, r3, r4)
            goto L45
        L3d:
            java.lang.String r1 = "Nearby chat is on"
            java.lang.Object[] r6 = new java.lang.Object[r0]
            java.lang.String r1 = com.oxprobabillity.hardtack.e9.F1(r1, r6, r3, r3, r4)
        L45:
            android.content.Intent r6 = new android.content.Intent
            java.lang.Class<com.oxprobabillity.hardtack.NearbyService> r7 = com.oxprobabillity.hardtack.NearbyService.class
            r6.<init>(r9, r7)
            java.lang.String r7 = "stop"
            android.content.Intent r6 = r6.setAction(r7)
            r7 = 67108864(0x4000000, float:1.5046328E-36)
            r8 = 2
            android.app.PendingIntent r6 = android.app.PendingIntent.getService(r9, r8, r6, r7)
            b5.b r7 = new b5.b
            r7.<init>(r9, r5)
            r9 = 2131165285(0x7f070065, float:1.7944783E38)
            android.app.Notification r5 = r7.f821u
            r5.icon = r9
            java.lang.CharSequence r9 = b5.b.b(r1)
            r7.e = r9
            boolean r9 = com.oxprobabillity.hardtack.h0.a()
            if (r9 == 0) goto L7a
            java.lang.String r9 = "People nearby can read your library"
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r9 = com.oxprobabillity.hardtack.e9.F1(r9, r1, r3, r3, r4)
            goto L82
        L7a:
            java.lang.String r9 = "Messages reach you while the phone is locked"
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r9 = com.oxprobabillity.hardtack.e9.F1(r9, r1, r3, r3, r4)
        L82:
            java.lang.CharSequence r9 = b5.b.b(r9)
            r7.f806f = r9
            r7.c(r8)
            r7.f822v = r2
            r7.f809i = r0
            r9 = -2
            r7.f808h = r9
            boolean r9 = com.oxprobabillity.hardtack.h0.a()
            if (r9 == 0) goto L9b
            java.lang.String r9 = "beacon"
            goto L9d
        L9b:
            java.lang.String r9 = "chat"
        L9d:
            android.app.PendingIntent r9 = com.oxprobabillity.hardtack.e9.r1(r9)
            r7.f807g = r9
            java.lang.String r9 = "Stop running in the background"
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r9 = com.oxprobabillity.hardtack.e9.F1(r9, r0, r3, r3, r4)
            b5.a r0 = new b5.a
            r0.<init>(r9, r6)
            java.util.ArrayList r9 = r7.f803b
            r9.add(r0)
            android.app.Notification r9 = r7.a()
            java.lang.String r0 = "build(...)"
            s8.j.e(r0, r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.NearbyService.a():android.app.Notification");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:7|8|9|10|11|12))|17|8|9|10|11|12) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        r3 = za.b.d(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b() {
        /*
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 >= r1) goto L20
            com.oxprobabillity.hardtack.uk r0 = com.oxprobabillity.hardtack.uk.f2252a
            r0.getClass()
            boolean r0 = com.oxprobabillity.hardtack.uk.c()
            if (r0 == 0) goto L20
            java.lang.String r0 = "android.permission.ACCESS_FINE_LOCATION"
            android.app.Application r1 = com.oxprobabillity.hardtack.h7.g()
            int r0 = r1.checkSelfPermission(r0)
            if (r0 != 0) goto L20
            r0 = 8
            goto L21
        L20:
            r0 = 0
        L21:
            r1 = 16
            r0 = r0 | r1
            android.app.Notification r1 = r3.a()     // Catch: java.lang.Throwable -> L30
            r2 = 74
            h0.j.C(r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L30
            c8.a0 r3 = c8.a0.f1343a     // Catch: java.lang.Throwable -> L30
            goto L35
        L30:
            r3 = move-exception
            c8.l r3 = za.b.d(r3)
        L35:
            boolean r3 = r3 instanceof c8.l
            r3 = r3 ^ 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.NearbyService.b():boolean");
    }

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
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (s8.j.b(str, "stop")) {
            h0 h0Var = h0.f1687a;
            h0.e();
            uk.f2252a.getClass();
            if (uk.c()) {
                uk.F.E(uk.f2253b[29], Boolean.FALSE);
            }
            stopSelf();
            return 2;
        }
        P = this;
        if (b()) {
            if (!h0.a()) {
                uk.f2252a.getClass();
                if (uk.c() && uk.b()) {
                    return 1;
                }
            } else {
                return 1;
            }
        }
        stopSelf();
        return 2;
    }
}
