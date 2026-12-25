package u9;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final a f8958a;

    /* renamed from: b, reason: collision with root package name */
    public final Proxy f8959b;

    /* renamed from: c, reason: collision with root package name */
    public final InetSocketAddress f8960c;

    public v(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        s8.j.f("socketAddress", inetSocketAddress);
        this.f8958a = aVar;
        this.f8959b = proxy;
        this.f8960c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            v vVar = (v) obj;
            if (s8.j.b(vVar.f8958a, this.f8958a) && s8.j.b(vVar.f8959b, this.f8959b) && s8.j.b(vVar.f8960c, this.f8960c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8960c.hashCode() + ((this.f8959b.hashCode() + ((this.f8958a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.f8960c + '}';
    }
}
