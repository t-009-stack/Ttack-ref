package u9;

import a1.c0;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final w f8885a;

    /* renamed from: b, reason: collision with root package name */
    public final g f8886b;

    /* renamed from: c, reason: collision with root package name */
    public final List f8887c;

    /* renamed from: d, reason: collision with root package name */
    public final c8.o f8888d;

    public j(w wVar, g gVar, List list, r8.a aVar) {
        this.f8885a = wVar;
        this.f8886b = gVar;
        this.f8887c = list;
        this.f8888d = z.c.I(new c0(aVar));
    }

    public final List a() {
        return (List) this.f8888d.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (jVar.f8885a == this.f8885a && s8.j.b(jVar.f8886b, this.f8886b) && s8.j.b(jVar.a(), a()) && s8.j.b(jVar.f8887c, this.f8887c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8887c.hashCode() + ((a().hashCode() + ((this.f8886b.hashCode() + ((this.f8885a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String type;
        String type2;
        List<Certificate> a10 = a();
        ArrayList arrayList = new ArrayList(d8.p.T(a10, 10));
        for (Certificate certificate : a10) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                s8.j.e("type", type2);
            }
            arrayList.add(type2);
        }
        String obj = arrayList.toString();
        StringBuilder sb2 = new StringBuilder("Handshake{tlsVersion=");
        sb2.append(this.f8885a);
        sb2.append(" cipherSuite=");
        sb2.append(this.f8886b);
        sb2.append(" peerCertificates=");
        sb2.append(obj);
        sb2.append(" localCertificates=");
        List<Certificate> list = this.f8887c;
        ArrayList arrayList2 = new ArrayList(d8.p.T(list, 10));
        for (Certificate certificate2 : list) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                s8.j.e("type", type);
            }
            arrayList2.add(type);
        }
        sb2.append(arrayList2);
        sb2.append('}');
        return sb2.toString();
    }
}
