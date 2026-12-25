package da;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class f implements n {

    /* renamed from: f, reason: collision with root package name */
    public static final e f2984f = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Class f2985a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f2986b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f2987c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f2988d;
    public final Method e;

    public f(Class cls) {
        this.f2985a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        s8.j.e("sslSocketClass.getDeclar…:class.javaPrimitiveType)", declaredMethod);
        this.f2986b = declaredMethod;
        this.f2987c = cls.getMethod("setHostname", String.class);
        this.f2988d = cls.getMethod("getAlpnSelectedProtocol", null);
        this.e = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // da.n
    public final boolean a(SSLSocket sSLSocket) {
        return this.f2985a.isInstance(sSLSocket);
    }

    @Override // da.n
    public final String b(SSLSocket sSLSocket) {
        if (this.f2985a.isInstance(sSLSocket)) {
            try {
                byte[] bArr = (byte[]) this.f2988d.invoke(sSLSocket, null);
                if (bArr != null) {
                    return new String(bArr, a9.b.f263a);
                }
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e10) {
                Throwable cause = e10.getCause();
                if (!(cause instanceof NullPointerException) || !s8.j.b(((NullPointerException) cause).getMessage(), "ssl == null")) {
                    throw new AssertionError(e10);
                }
            }
        }
        return null;
    }

    @Override // da.n
    public final boolean c() {
        boolean z3 = ca.c.e;
        return ca.c.e;
    }

    @Override // da.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        s8.j.f("protocols", list);
        if (this.f2985a.isInstance(sSLSocket)) {
            try {
                this.f2986b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f2987c.invoke(sSLSocket, str);
                }
                Method method = this.e;
                ca.m mVar = ca.m.f1387a;
                method.invoke(sSLSocket, a4.a.h(list));
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e10) {
                throw new AssertionError(e10);
            }
        }
    }
}
