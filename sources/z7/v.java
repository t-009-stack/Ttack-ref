package z7;

import android.net.wifi.WifiManager;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.u1;
import java.net.ServerSocket;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class v implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ b0 Q;

    public /* synthetic */ v(b0 b0Var, int i10) {
        this.P = i10;
        this.Q = b0Var;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        b0 b0Var = this.Q;
        switch (i10) {
            case 0:
                if (b0Var.f10631k) {
                    b0Var.f10631k = false;
                    z zVar = b0Var.f10627g;
                    if (zVar != null) {
                        try {
                            b0Var.f10624c.unregisterService(zVar);
                        } catch (Exception unused) {
                        }
                    }
                    b0Var.f10627g = null;
                    b0Var.k();
                    try {
                        ServerSocket serverSocket = b0Var.f10626f;
                        if (serverSocket != null) {
                            serverSocket.close();
                        }
                    } catch (Exception unused2) {
                    }
                    b0Var.f10626f = null;
                    try {
                        WifiManager.MulticastLock multicastLock = b0Var.e;
                        if (multicastLock != null) {
                            multicastLock.release();
                        }
                    } catch (Exception unused3) {
                    }
                    b0Var.f10622a.d(a8.p.P);
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                if (!b0Var.f10631k) {
                    b0Var.f10631k = true;
                    b0Var.f10632l++;
                    try {
                        WifiManager.MulticastLock multicastLock2 = b0Var.e;
                        if (multicastLock2 != null) {
                            multicastLock2.acquire();
                        }
                    } catch (Exception unused4) {
                    }
                    b0Var.f();
                    b0Var.c();
                    b0Var.f10623b.a(3000L, new u(b0Var, b0Var.f10632l, 1));
                }
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                if (b0Var.f10628h == null) {
                    b0Var.c();
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                u1 u1Var = b0Var.f10634n;
                if (u1Var != null) {
                    u1Var.g(Boolean.TRUE);
                }
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                b0Var.f10628h = null;
                b0Var.a(new v(b0Var, 5));
                return c8.a0.f1343a;
            default:
                if (b0Var.f10628h == null) {
                    b0Var.c();
                }
                return c8.a0.f1343a;
        }
    }
}
