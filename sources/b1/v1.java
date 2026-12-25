package b1;

import android.app.ActivityManager;
import android.app.NotificationManager;
import android.content.Intent;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.PowerManager;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.NearbyService;
import com.oxprobabillity.hardtack.e3;
import com.oxprobabillity.hardtack.e9;
import com.oxprobabillity.hardtack.h7;
import com.oxprobabillity.hardtack.jn;
import com.oxprobabillity.hardtack.l8;
import com.oxprobabillity.hardtack.p8;
import com.oxprobabillity.hardtack.rc;
import com.oxprobabillity.hardtack.rk;
import com.oxprobabillity.hardtack.uk;
import com.oxprobabillity.hardtack.ym;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class v1 implements r8.a {
    public final /* synthetic */ int P;

    public /* synthetic */ v1(int i10) {
        this.P = i10;
    }

    @Override // r8.a
    public final Object a() {
        Object d10;
        int i10 = this.P;
        int i11 = 3;
        Object obj = d8.v.P;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i10) {
            case 0:
                w2.u uVar = new w2.u(new a8.g(3));
                uVar.d();
                return uVar;
            case BuildConfig.VERSION_CODE /* 1 */:
                return UUID.randomUUID().toString();
            case Logger.VERBOSE /* 2 */:
                return a0Var;
            case Logger.DEBUG /* 3 */:
                k2.c0 c0Var = c.i.f1171a;
                return null;
            case Logger.INFO /* 4 */:
                k2.c0 c0Var2 = c.j.f1172a;
                return null;
            case 5:
                k2.c0 c0Var3 = c6.a.f1335a;
                return null;
            case 6:
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                Object systemService = h7.g().getSystemService("activity");
                s8.j.d("null cannot be cast to non-null type android.app.ActivityManager", systemService);
                ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                return Integer.valueOf((int) Math.ceil(memoryInfo.totalMem / 1.073741824E9d));
            case 7:
                rk.c(null);
                return a0Var;
            case 8:
                k2.j1 j1Var = rk.f2143a;
                rk.d(jn.R);
                return a0Var;
            case j1.d.f4947d /* 9 */:
                return new HashMap();
            case j1.d.f4948f /* 10 */:
                com.oxprobabillity.hardtack.r rVar = com.oxprobabillity.hardtack.r.f2083a;
                rc rcVar = l8.f1894c;
                if (rcVar != null) {
                    rcVar.a();
                }
                d9.p1 p1Var = com.oxprobabillity.hardtack.r.e;
                if (p1Var != null) {
                    p1Var.e(null);
                }
                com.oxprobabillity.hardtack.r.f2084b.setValue(obj);
                c8.o oVar = ym.f2412a;
                ym.c("ask.json", h7.f1719c.b(new q9.d(p8.Companion.serializer(), 0), com.oxprobabillity.hardtack.r.c()));
                return a0Var;
            case 11:
                return k2.s.x(BuildConfig.FLAVOR);
            case 12:
                PowerManager.WakeLock newWakeLock = ((PowerManager) h7.g().getSystemService(PowerManager.class)).newWakeLock(1, "hardtack:beacon");
                newWakeLock.setReferenceCounted(false);
                return newWakeLock;
            case 13:
                WifiManager wifiManager = (WifiManager) h7.g().getSystemService(WifiManager.class);
                if (Build.VERSION.SDK_INT >= 34) {
                    i11 = 4;
                }
                WifiManager.WifiLock createWifiLock = wifiManager.createWifiLock(i11, "hardtack:beacon");
                createWifiLock.setReferenceCounted(false);
                return createWifiLock;
            case 14:
                return new ByteArrayInputStream(new byte[0]);
            case j1.d.f4950h /* 15 */:
                try {
                    r9.q qVar = h7.f1719c;
                    String a10 = ym.a("Data/own.json");
                    qVar.getClass();
                    d10 = (List) qVar.a(a10, new q9.d(com.oxprobabillity.hardtack.s1.Companion.serializer(), 0));
                } catch (Throwable th) {
                    d10 = za.b.d(th);
                }
                if (!(d10 instanceof c8.l)) {
                    obj = d10;
                }
                return (List) obj;
            case 16:
                return (NotificationManager) h7.g().getSystemService(NotificationManager.class);
            case 17:
                new File(ym.b(), "chat.json").delete();
                return a0Var;
            case 18:
                return q9.q0.d("com.oxprobabillity.hardtack.Chat.Message.State", com.oxprobabillity.hardtack.y1.values());
            case 19:
                return new q9.h0(q9.c1.f7711a, com.oxprobabillity.hardtack.a2.f1437a);
            case 20:
                return new q9.h0(q9.c1.f7711a, new q9.d(com.oxprobabillity.hardtack.w1.f2322a, 0));
            case 21:
                return new q9.h0(q9.c1.f7711a, q9.l0.f7754a);
            case 22:
                com.oxprobabillity.hardtack.p.h(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + h7.g().getPackageName())));
                return a0Var;
            case 23:
                return k2.s.x(BuildConfig.FLAVOR);
            case 24:
                return q9.q0.d("com.oxprobabillity.hardtack.ChatTurn.Role", e3.values());
            case 25:
                com.oxprobabillity.hardtack.h2 h2Var = com.oxprobabillity.hardtack.h2.f1698a;
                com.oxprobabillity.hardtack.h2.f1707k.setValue(null);
                return a0Var;
            case 26:
                uk.f2252a.getClass();
                uk.F.E(uk.f2253b[29], Boolean.valueOf(!uk.b()));
                NearbyService nearbyService = NearbyService.P;
                e9.H1();
                return a0Var;
            case 27:
                com.oxprobabillity.hardtack.h2 h2Var2 = com.oxprobabillity.hardtack.h2.f1698a;
                uk.f2252a.getClass();
                uk.D.E(uk.f2253b[27], Boolean.FALSE);
                com.oxprobabillity.hardtack.h2.u(true);
                return a0Var;
            case 28:
                com.oxprobabillity.hardtack.p.j("https://oxdev.net/hardtack/privacy#chat-rules");
                return a0Var;
            default:
                com.oxprobabillity.hardtack.p.h(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
                return a0Var;
        }
    }
}
