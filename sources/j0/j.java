package j0;

import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Map f4923a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4924b;

    public j(int i10, Map map) {
        s8.j.f("streamSpecs", map);
        this.f4923a = map;
        this.f4924b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (s8.j.b(this.f4923a, jVar.f4923a) && this.f4924b == jVar.f4924b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4924b) + (this.f4923a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StreamSpecQueryResult(streamSpecs=");
        sb2.append(this.f4923a);
        sb2.append(", maxSupportedFrameRate=");
        return a1.a.o(sb2, this.f4924b, ')');
    }
}
