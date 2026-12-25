package ca;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements ga.d {

    /* renamed from: a, reason: collision with root package name */
    public final X509TrustManager f1347a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f1348b;

    public b(X509TrustManager x509TrustManager, Method method) {
        this.f1347a = x509TrustManager;
        this.f1348b = method;
    }

    @Override // ga.d
    public final X509Certificate a(X509Certificate x509Certificate) {
        try {
            Object invoke = this.f1348b.invoke(this.f1347a, x509Certificate);
            s8.j.d("null cannot be cast to non-null type java.security.cert.TrustAnchor", invoke);
            return ((TrustAnchor) invoke).getTrustedCert();
        } catch (IllegalAccessException e) {
            throw new AssertionError("unable to get issues and signature", e);
        } catch (InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (s8.j.b(this.f1347a, bVar.f1347a) && s8.j.b(this.f1348b, bVar.f1348b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1348b.hashCode() + (this.f1347a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomTrustRootIndex(trustManager=" + this.f1347a + ", findByIssuerAndSignatureMethod=" + this.f1348b + ')';
    }
}
