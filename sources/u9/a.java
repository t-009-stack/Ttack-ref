package u9;

import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import s.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final b f8821a;

    /* renamed from: b, reason: collision with root package name */
    public final SocketFactory f8822b;

    /* renamed from: c, reason: collision with root package name */
    public final SSLSocketFactory f8823c;

    /* renamed from: d, reason: collision with root package name */
    public final HostnameVerifier f8824d;
    public final e e;

    /* renamed from: f, reason: collision with root package name */
    public final b f8825f;

    /* renamed from: g, reason: collision with root package name */
    public final ProxySelector f8826g;

    /* renamed from: h, reason: collision with root package name */
    public final m f8827h;

    /* renamed from: i, reason: collision with root package name */
    public final List f8828i;

    /* renamed from: j, reason: collision with root package name */
    public final List f8829j;

    public a(String str, int i10, b bVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, ga.c cVar, e eVar, b bVar2, List list, List list2, ProxySelector proxySelector) {
        String str2;
        s8.j.f("uriHost", str);
        s8.j.f("dns", bVar);
        s8.j.f("socketFactory", socketFactory);
        s8.j.f("proxyAuthenticator", bVar2);
        s8.j.f("protocols", list);
        s8.j.f("connectionSpecs", list2);
        s8.j.f("proxySelector", proxySelector);
        this.f8821a = bVar;
        this.f8822b = socketFactory;
        this.f8823c = sSLSocketFactory;
        this.f8824d = cVar;
        this.e = eVar;
        this.f8825f = bVar2;
        this.f8826g = proxySelector;
        l lVar = new l();
        if (sSLSocketFactory == null) {
            str2 = "http";
        } else {
            str2 = "https";
        }
        if (str2.equalsIgnoreCase("http")) {
            lVar.f8889a = "http";
        } else if (str2.equalsIgnoreCase("https")) {
            lVar.f8889a = "https";
        } else {
            throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
        }
        String S = f2.e.S(b.e(0, 0, 7, str));
        if (S != null) {
            lVar.f8892d = S;
            if (1 <= i10 && i10 < 65536) {
                lVar.e = i10;
                this.f8827h = lVar.a();
                this.f8828i = v9.b.v(list);
                this.f8829j = v9.b.v(list2);
                return;
            }
            throw new IllegalArgumentException(y.c(i10, "unexpected port: ").toString());
        }
        throw new IllegalArgumentException("unexpected host: ".concat(str));
    }

    public final boolean a(a aVar) {
        s8.j.f("that", aVar);
        if (s8.j.b(this.f8821a, aVar.f8821a) && s8.j.b(this.f8825f, aVar.f8825f) && s8.j.b(this.f8828i, aVar.f8828i) && s8.j.b(this.f8829j, aVar.f8829j) && s8.j.b(this.f8826g, aVar.f8826g) && s8.j.b(this.f8823c, aVar.f8823c) && s8.j.b(this.f8824d, aVar.f8824d) && s8.j.b(this.e, aVar.e) && this.f8827h.e == aVar.f8827h.e) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (s8.j.b(this.f8827h, aVar.f8827h) && a(aVar)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.e) + ((Objects.hashCode(this.f8824d) + ((Objects.hashCode(this.f8823c) + ((this.f8826g.hashCode() + ((this.f8829j.hashCode() + ((this.f8828i.hashCode() + ((this.f8825f.hashCode() + ((this.f8821a.hashCode() + a1.a.e(527, 31, this.f8827h.f8903h)) * 31)) * 31)) * 31)) * 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Address{");
        m mVar = this.f8827h;
        sb2.append(mVar.f8900d);
        sb2.append(':');
        sb2.append(mVar.e);
        sb2.append(", ");
        sb2.append("proxySelector=" + this.f8826g);
        sb2.append('}');
        return sb2.toString();
    }
}
