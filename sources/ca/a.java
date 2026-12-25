package ca;

import android.net.http.X509TrustManagerExtensions;
import android.security.NetworkSecurityPolicy;
import da.n;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends m {

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f1345d = a4.a.k();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f1346c;

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        Object obj;
        if (a4.a.k()) {
            obj = new Object();
        } else {
            obj = null;
        }
        int i10 = 0;
        ArrayList f02 = d8.l.f0(new n[]{obj, new da.m(da.f.f2984f), new da.m(da.k.f2993a), new da.m(da.h.f2989a)});
        ArrayList arrayList = new ArrayList();
        int size = f02.size();
        while (i10 < size) {
            Object obj2 = f02.get(i10);
            i10++;
            if (((n) obj2).c()) {
                arrayList.add(obj2);
            }
        }
        this.f1346c = arrayList;
    }

    @Override // ca.m
    public final f2.f b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        da.b bVar = null;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        if (x509TrustManagerExtensions != null) {
            bVar = new da.b(x509TrustManager, x509TrustManagerExtensions);
        }
        if (bVar != null) {
            return bVar;
        }
        return new ga.a(c(x509TrustManager));
    }

    @Override // ca.m
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        s8.j.f("protocols", list);
        ArrayList arrayList = this.f1346c;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 < size) {
                obj = arrayList.get(i10);
                i10++;
                if (((n) obj).a(sSLSocket)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        n nVar = (n) obj;
        if (nVar != null) {
            nVar.d(sSLSocket, str, list);
        }
    }

    @Override // ca.m
    public final String f(SSLSocket sSLSocket) {
        Object obj;
        ArrayList arrayList = this.f1346c;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 < size) {
                obj = arrayList.get(i10);
                i10++;
                if (((n) obj).a(sSLSocket)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        n nVar = (n) obj;
        if (nVar == null) {
            return null;
        }
        return nVar.b(sSLSocket);
    }

    @Override // ca.m
    public final boolean h(String str) {
        s8.j.f("hostname", str);
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
