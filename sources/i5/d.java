package i5;

import android.util.Base64;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f4822a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4823b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4824c;

    /* renamed from: d, reason: collision with root package name */
    public final List f4825d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final String f4826f;

    /* renamed from: g, reason: collision with root package name */
    public final String f4827g;

    public d(String str, String str2, String str3, List list, String str4, String str5) {
        str.getClass();
        this.f4822a = str;
        str2.getClass();
        this.f4823b = str2;
        this.f4824c = str3;
        list.getClass();
        this.f4825d = list;
        this.e = str4;
        this.f4826f = str5;
        this.f4827g = str + "-" + str2 + "-" + str3 + "-" + str4 + "-" + str5;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f4822a + ", mProviderPackage: " + this.f4823b + ", mQuery: " + this.f4824c + ", mSystemFont: " + this.e + ", mVariationSettings: " + this.f4826f + ", mCertificates:");
        int i10 = 0;
        while (true) {
            List list = this.f4825d;
            if (i10 < list.size()) {
                sb2.append(" [");
                List list2 = (List) list.get(i10);
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    sb2.append(" \"");
                    sb2.append(Base64.encodeToString((byte[]) list2.get(i11), 0));
                    sb2.append("\"");
                }
                sb2.append(" ]");
                i10++;
            } else {
                sb2.append("}mCertificatesArray: 0");
                return sb2.toString();
            }
        }
    }
}
