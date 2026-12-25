package org.maplibre.android.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends BroadcastReceiver {
    public static b e;

    /* renamed from: a, reason: collision with root package name */
    public CopyOnWriteArrayList f7493a;

    /* renamed from: b, reason: collision with root package name */
    public Context f7494b;

    /* renamed from: c, reason: collision with root package name */
    public int f7495c;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f7496d;

    /* JADX WARN: Type inference failed for: r1v1, types: [org.maplibre.android.net.b, android.content.BroadcastReceiver] */
    /* JADX WARN: Type inference failed for: r3v4, types: [org.maplibre.android.net.NativeConnectivityListener, java.lang.Object] */
    public static synchronized b a(Context context) {
        b bVar;
        synchronized (b.class) {
            try {
                if (e == null) {
                    Context applicationContext = context.getApplicationContext();
                    ?? broadcastReceiver = new BroadcastReceiver();
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    broadcastReceiver.f7493a = copyOnWriteArrayList;
                    broadcastReceiver.f7494b = applicationContext;
                    e = broadcastReceiver;
                    ?? obj = new Object();
                    obj.initialize();
                    copyOnWriteArrayList.add(obj);
                }
                bVar = e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public final boolean b() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f7494b.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    public final void c(boolean z3) {
        String str;
        if (z3) {
            str = "connected - true";
        } else {
            str = "connected - false";
        }
        Logger.v("Mbgl-ConnectivityReceiver", str);
        Iterator it = this.f7493a.iterator();
        while (it.hasNext()) {
            ((NativeConnectivityListener) ((a) it.next())).nativeOnConnectivityStateChanged(z3);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.f7496d != null) {
            return;
        }
        c(b());
    }
}
