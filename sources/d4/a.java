package d4;

import k3.e;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final e f2853a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2854b;

    public a(e eVar, int i10) {
        this.f2853a = eVar;
        this.f2854b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (j.b(this.f2853a, aVar.f2853a) && this.f2854b == aVar.f2854b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2854b) + (this.f2853a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ImageVectorEntry(imageVector=");
        sb2.append(this.f2853a);
        sb2.append(", configFlags=");
        return a1.a.o(sb2, this.f2854b, ')');
    }
}
