package p0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f7506a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7507b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7508c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7509d;

    public a(String str, String str2, String str3, String str4) {
        this.f7506a = str;
        this.f7507b = str2;
        this.f7508c = str3;
        this.f7509d = str4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f7506a.equals(aVar.f7506a) && this.f7507b.equals(aVar.f7507b) && this.f7508c.equals(aVar.f7508c) && this.f7509d.equals(aVar.f7509d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7509d.hashCode() ^ ((((((this.f7506a.hashCode() ^ 1000003) * 1000003) ^ this.f7507b.hashCode()) * 1000003) ^ this.f7508c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GraphicDeviceInfo{glVersion=");
        sb2.append(this.f7506a);
        sb2.append(", eglVersion=");
        sb2.append(this.f7507b);
        sb2.append(", glExtensions=");
        sb2.append(this.f7508c);
        sb2.append(", eglExtensions=");
        return a1.a.p(sb2, this.f7509d, "}");
    }
}
