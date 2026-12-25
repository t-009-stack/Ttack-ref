package d2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final t4.j f2788a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2789b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2790c;

    public w(t4.j jVar, int i10, long j7) {
        this.f2788a = jVar;
        this.f2789b = i10;
        this.f2790c = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (this.f2788a == wVar.f2788a && this.f2789b == wVar.f2789b && this.f2790c == wVar.f2790c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2790c) + a1.a.c(this.f2789b, this.f2788a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AnchorInfo(direction=" + this.f2788a + ", offset=" + this.f2789b + ", selectableId=" + this.f2790c + ')';
    }
}
