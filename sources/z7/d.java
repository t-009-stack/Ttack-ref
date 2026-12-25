package z7;

import android.bluetooth.BluetoothDevice;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.nsd.NsdManager;
import android.os.Build;
import android.os.SystemClock;
import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class d implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
    }

    @Override // r8.a
    public final Object a() {
        NsdManager.ResolveListener resolveListener;
        List<LinkAddress> linkAddresses;
        switch (this.P) {
            case 0:
                byte[] bArr = (byte[]) this.Q;
                g gVar = (g) this.R;
                if (bArr.length == 0) {
                    gVar.close();
                } else {
                    ArrayList arrayList = gVar.f10652q;
                    if (arrayList != null) {
                        arrayList.add(bArr);
                    } else {
                        r8.c cVar = gVar.f10639c;
                        if (cVar != null) {
                            cVar.g(bArr);
                        }
                    }
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                s sVar = (s) this.Q;
                i iVar = (i) this.R;
                if (sVar.f10677f.get(iVar.f10654a.getAddress()) == iVar) {
                    iVar.d();
                }
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                s sVar2 = (s) this.Q;
                BluetoothDevice bluetoothDevice = (BluetoothDevice) this.R;
                sVar2.f10693v.remove(bluetoothDevice.getAddress());
                i iVar2 = (i) sVar2.f10677f.remove(bluetoothDevice.getAddress());
                if (iVar2 != null) {
                    iVar2.e();
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                s sVar3 = (s) this.Q;
                if (sVar3.f10692u == ((p) this.R)) {
                    sVar3.f10692u = null;
                }
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                s sVar4 = (s) this.Q;
                if (sVar4.f10687p == ((r) this.R)) {
                    sVar4.f10687p = null;
                }
                return c8.a0.f1343a;
            case 5:
                b0 b0Var = (b0) this.Q;
                a0 a0Var = (a0) this.R;
                c8.j jVar = b0Var.f10636p;
                if (jVar != null) {
                    resolveListener = (NsdManager.ResolveListener) jVar.Q;
                } else {
                    resolveListener = null;
                }
                if (resolveListener == a0Var) {
                    if (Build.VERSION.SDK_INT >= 34) {
                        try {
                            t.b(b0Var.f10624c, a0Var);
                        } catch (Exception unused) {
                        }
                    }
                    b0Var.f10636p = null;
                    b0Var.i();
                }
                return c8.a0.f1343a;
            default:
                ServerSocket serverSocket = (ServerSocket) this.Q;
                b0 b0Var2 = (b0) this.R;
                while (!serverSocket.isClosed()) {
                    try {
                        Socket accept = serverSocket.accept();
                        s8.j.c(accept);
                        boolean z3 = false;
                        try {
                            ArrayList g5 = b0Var2.g(0);
                            if (!g5.isEmpty()) {
                                int size = g5.size();
                                int i10 = 0;
                                while (true) {
                                    if (i10 < size) {
                                        Object obj = g5.get(i10);
                                        i10++;
                                        LinkProperties linkProperties = b0Var2.f10625d.getLinkProperties((Network) obj);
                                        if (linkProperties != null && (linkAddresses = linkProperties.getLinkAddresses()) != null && !linkAddresses.isEmpty()) {
                                            Iterator<T> it = linkAddresses.iterator();
                                            while (it.hasNext()) {
                                                if (s8.j.b(((LinkAddress) it.next()).getAddress(), accept.getLocalAddress())) {
                                                    z3 = true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (RuntimeException unused2) {
                        }
                        b0Var2.f10623b.b(new a8.q(b0Var2, z3, accept));
                    } catch (IOException unused3) {
                        if (!serverSocket.isClosed()) {
                            SystemClock.sleep(1000L);
                        }
                    }
                }
                return c8.a0.f1343a;
        }
    }
}
