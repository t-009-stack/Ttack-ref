package m;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g1 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f6356a = true;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6357b;

    /* renamed from: c, reason: collision with root package name */
    public Object f6358c;

    /* renamed from: d, reason: collision with root package name */
    public Serializable f6359d;

    public u9.h a() {
        return new u9.h(this.f6356a, this.f6357b, (String[]) this.f6358c, (String[]) this.f6359d);
    }

    public void b(String... strArr) {
        s8.j.f("cipherSuites", strArr);
        if (this.f6356a) {
            if (strArr.length != 0) {
                this.f6358c = (String[]) strArr.clone();
                return;
            }
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
        throw new IllegalArgumentException("no cipher suites for cleartext connections");
    }

    public void c(u9.g... gVarArr) {
        s8.j.f("cipherSuites", gVarArr);
        if (this.f6356a) {
            ArrayList arrayList = new ArrayList(gVarArr.length);
            for (u9.g gVar : gVarArr) {
                arrayList.add(gVar.f8867a);
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            b((String[]) Arrays.copyOf(strArr, strArr.length));
            return;
        }
        throw new IllegalArgumentException("no cipher suites for cleartext connections");
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String[], java.io.Serializable] */
    public void d(String... strArr) {
        s8.j.f("tlsVersions", strArr);
        if (this.f6356a) {
            if (strArr.length != 0) {
                this.f6359d = (String[]) strArr.clone();
                return;
            }
            throw new IllegalArgumentException("At least one TLS version is required");
        }
        throw new IllegalArgumentException("no TLS versions for cleartext connections");
    }

    public void e(u9.w... wVarArr) {
        if (this.f6356a) {
            ArrayList arrayList = new ArrayList(wVarArr.length);
            for (u9.w wVar : wVarArr) {
                arrayList.add(wVar.P);
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            d((String[]) Arrays.copyOf(strArr, strArr.length));
            return;
        }
        throw new IllegalArgumentException("no TLS versions for cleartext connections");
    }
}
