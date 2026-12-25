package ca;

import d8.p;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import u9.r;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends m {

    /* renamed from: c, reason: collision with root package name */
    public final Method f1359c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f1360d;
    public final Method e;

    /* renamed from: f, reason: collision with root package name */
    public final Class f1361f;

    /* renamed from: g, reason: collision with root package name */
    public final Class f1362g;

    public i(Method method, Method method2, Method method3, Class cls, Class cls2) {
        this.f1359c = method;
        this.f1360d = method2;
        this.e = method3;
        this.f1361f = cls;
        this.f1362g = cls2;
    }

    @Override // ca.m
    public final void a(SSLSocket sSLSocket) {
        try {
            this.e.invoke(null, sSLSocket);
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to remove ALPN", e);
        } catch (InvocationTargetException e10) {
            throw new AssertionError("failed to remove ALPN", e10);
        }
    }

    @Override // ca.m
    public final void d(SSLSocket sSLSocket, String str, List list) {
        s8.j.f("protocols", list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((r) obj) != r.Q) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p.T(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            arrayList2.add(((r) obj2).P);
        }
        try {
            this.f1359c.invoke(null, sSLSocket, Proxy.newProxyInstance(m.class.getClassLoader(), new Class[]{this.f1361f, this.f1362g}, new h(arrayList2)));
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to set ALPN", e);
        } catch (InvocationTargetException e10) {
            throw new AssertionError("failed to set ALPN", e10);
        }
    }

    @Override // ca.m
    public final String f(SSLSocket sSLSocket) {
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f1360d.invoke(null, sSLSocket));
            s8.j.d("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider", invocationHandler);
            h hVar = (h) invocationHandler;
            boolean z3 = hVar.f1357b;
            if (!z3 && hVar.f1358c == null) {
                m.i("ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 4, null);
                return null;
            }
            if (z3) {
                return null;
            }
            return hVar.f1358c;
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to get ALPN selected protocol", e);
        } catch (InvocationTargetException e10) {
            throw new AssertionError("failed to get ALPN selected protocol", e10);
        }
    }
}
