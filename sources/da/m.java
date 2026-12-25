package da;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m implements n {

    /* renamed from: a, reason: collision with root package name */
    public final l f2994a;

    /* renamed from: b, reason: collision with root package name */
    public n f2995b;

    public m(l lVar) {
        this.f2994a = lVar;
    }

    @Override // da.n
    public final boolean a(SSLSocket sSLSocket) {
        return this.f2994a.a(sSLSocket);
    }

    @Override // da.n
    public final String b(SSLSocket sSLSocket) {
        n e = e(sSLSocket);
        if (e != null) {
            return e.b(sSLSocket);
        }
        return null;
    }

    @Override // da.n
    public final boolean c() {
        return true;
    }

    @Override // da.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        s8.j.f("protocols", list);
        n e = e(sSLSocket);
        if (e != null) {
            e.d(sSLSocket, str, list);
        }
    }

    public final synchronized n e(SSLSocket sSLSocket) {
        try {
            if (this.f2995b == null && this.f2994a.a(sSLSocket)) {
                this.f2995b = this.f2994a.b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f2995b;
    }
}
