package y9;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final List f10321a;

    /* renamed from: b, reason: collision with root package name */
    public int f10322b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f10323c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f10324d;

    public b(List list) {
        s8.j.f("connectionSpecs", list);
        this.f10321a = list;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.String[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v8, types: [m.g1, java.lang.Object] */
    public final u9.h a(SSLSocket sSLSocket) {
        u9.h hVar;
        int i10;
        boolean z3;
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        int i11 = this.f10322b;
        List list = this.f10321a;
        int size = list.size();
        while (true) {
            if (i11 < size) {
                hVar = (u9.h) list.get(i11);
                if (hVar.b(sSLSocket)) {
                    this.f10322b = i11 + 1;
                    break;
                }
                i11++;
            } else {
                hVar = null;
                break;
            }
        }
        if (hVar != null) {
            int i12 = this.f10322b;
            int size2 = list.size();
            while (true) {
                i10 = 0;
                if (i12 < size2) {
                    if (((u9.h) list.get(i12)).b(sSLSocket)) {
                        z3 = true;
                        break;
                    }
                    i12++;
                } else {
                    z3 = false;
                    break;
                }
            }
            this.f10323c = z3;
            boolean z10 = this.f10324d;
            ?? r02 = hVar.f8872d;
            String[] strArr = hVar.f8871c;
            if (strArr != null) {
                String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
                s8.j.e("sslSocket.enabledCipherSuites", enabledCipherSuites2);
                enabledCipherSuites = v9.b.o(enabledCipherSuites2, strArr, u9.g.f8850c);
            } else {
                enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            }
            if (r02 != 0) {
                String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
                s8.j.e("sslSocket.enabledProtocols", enabledProtocols2);
                enabledProtocols = v9.b.o(enabledProtocols2, r02, f8.b.Q);
            } else {
                enabledProtocols = sSLSocket.getEnabledProtocols();
            }
            String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
            s8.j.e("supportedCipherSuites", supportedCipherSuites);
            u9.f fVar = u9.g.f8850c;
            byte[] bArr = v9.b.f9108a;
            int length = supportedCipherSuites.length;
            while (true) {
                if (i10 < length) {
                    if (fVar.compare(supportedCipherSuites[i10], "TLS_FALLBACK_SCSV") == 0) {
                        break;
                    }
                    i10++;
                } else {
                    i10 = -1;
                    break;
                }
            }
            if (z10 && i10 != -1) {
                s8.j.e("cipherSuitesIntersection", enabledCipherSuites);
                String str = supportedCipherSuites[i10];
                s8.j.e("supportedCipherSuites[indexOfFallbackScsv]", str);
                Object[] copyOf = Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
                s8.j.e("copyOf(this, newSize)", copyOf);
                enabledCipherSuites = (String[]) copyOf;
                enabledCipherSuites[enabledCipherSuites.length - 1] = str;
            }
            ?? obj = new Object();
            obj.f6356a = hVar.f8869a;
            obj.f6358c = strArr;
            obj.f6359d = r02;
            obj.f6357b = hVar.f8870b;
            s8.j.e("cipherSuitesIntersection", enabledCipherSuites);
            obj.b((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
            s8.j.e("tlsVersionsIntersection", enabledProtocols);
            obj.d((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length));
            u9.h a10 = obj.a();
            if (a10.c() != null) {
                sSLSocket.setEnabledProtocols(a10.f8872d);
            }
            if (a10.a() != null) {
                sSLSocket.setEnabledCipherSuites(a10.f8871c);
            }
            return hVar;
        }
        StringBuilder sb2 = new StringBuilder("Unable to find acceptable protocols. isFallback=");
        sb2.append(this.f10324d);
        sb2.append(", modes=");
        sb2.append(list);
        sb2.append(", supported protocols=");
        String[] enabledProtocols3 = sSLSocket.getEnabledProtocols();
        s8.j.c(enabledProtocols3);
        String arrays = Arrays.toString(enabledProtocols3);
        s8.j.e("toString(this)", arrays);
        sb2.append(arrays);
        throw new UnknownServiceException(sb2.toString());
    }
}
