package b6;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f825a;

    /* renamed from: b, reason: collision with root package name */
    public final float f826b;

    /* renamed from: c, reason: collision with root package name */
    public final float f827c;

    /* renamed from: d, reason: collision with root package name */
    public final float f828d;
    public final long e;

    public b(int i10, float f10, float f11, float f12, long j7) {
        this.f825a = i10;
        this.f826b = f10;
        this.f827c = f11;
        this.f828d = f12;
        this.e = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f827c == bVar.f827c && this.f828d == bVar.f828d && this.f826b == bVar.f826b && this.f825a == bVar.f825a && this.e == bVar.e) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + a1.a.c(this.f825a, a1.a.b(this.f826b, a1.a.b(this.f828d, Float.hashCode(this.f827c) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "NavigationEvent(touchX=" + this.f827c + ", touchY=" + this.f828d + ", progress=" + this.f826b + ", swipeEdge=" + this.f825a + ", frameTimeMillis=" + this.e + ')';
    }
}
