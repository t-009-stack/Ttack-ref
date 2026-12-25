package ca;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import da.n;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends m {
    public static final boolean e;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f1349c;

    /* renamed from: d, reason: collision with root package name */
    public final da.i f1350d;

    static {
        boolean z3 = false;
        if (a4.a.k() && Build.VERSION.SDK_INT < 30) {
            z3 = true;
        }
        e = z3;
    }

    public c() {
        da.f fVar;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            fVar = new da.f(cls);
        } catch (Exception e10) {
            m.f1387a.getClass();
            m.i("unable to load android socket classes", 5, e10);
            fVar = null;
        }
        int i10 = 0;
        ArrayList f02 = d8.l.f0(new n[]{fVar, new da.m(da.f.f2984f), new da.m(da.k.f2993a), new da.m(da.h.f2989a)});
        ArrayList arrayList = new ArrayList();
        int size = f02.size();
        while (i10 < size) {
            Object obj = f02.get(i10);
            i10++;
            if (((n) obj).c()) {
                arrayList.add(obj);
            }
        }
        this.f1349c = arrayList;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.f1350d = new da.i(method3, method2, method);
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
    public final ga.d c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
    }

    @Override // ca.m
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        s8.j.f("protocols", list);
        ArrayList arrayList = this.f1349c;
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
    public final void e(Socket socket, InetSocketAddress inetSocketAddress, int i10) {
        s8.j.f("address", inetSocketAddress);
        socket.connect(inetSocketAddress, i10);
    }

    @Override // ca.m
    public final String f(SSLSocket sSLSocket) {
        Object obj;
        ArrayList arrayList = this.f1349c;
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
    public final Object g() {
        da.i iVar = this.f1350d;
        iVar.getClass();
        Method method = iVar.f2990a;
        if (method != null) {
            try {
                Object invoke = method.invoke(null, null);
                Method method2 = iVar.f2991b;
                s8.j.c(method2);
                method2.invoke(invoke, "response.body().close()");
                return invoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // ca.m
    public final boolean h(String str) {
        s8.j.f("hostname", str);
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // ca.m
    public final void j(String str, Object obj) {
        s8.j.f("message", str);
        da.i iVar = this.f1350d;
        iVar.getClass();
        if (obj != null) {
            try {
                Method method = iVar.f2992c;
                s8.j.c(method);
                method.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        m.i(str, 5, null);
    }
}
