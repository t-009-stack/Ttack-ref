package s3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public long f8489a;

    /* renamed from: b, reason: collision with root package name */
    public float f8490b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f8489a == aVar.f8489a && Float.compare(this.f8490b, aVar.f8490b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8490b) + (Long.hashCode(this.f8489a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DataPointAtTime(time=");
        sb2.append(this.f8489a);
        sb2.append(", dataPoint=");
        return a1.a.n(sb2, this.f8490b, ')');
    }
}
