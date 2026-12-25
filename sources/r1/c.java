package r1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements a {

    /* renamed from: a, reason: collision with root package name */
    public final float f7862a;

    public c(float f10) {
        this.f7862a = f10;
        if (f10 >= 0.0f && f10 <= 100.0f) {
            return;
        }
        i1.b.a("The percent should be in the range of [0, 100]");
    }

    @Override // r1.a
    public final float a(long j7, u4.c cVar) {
        return (this.f7862a / 100.0f) * e3.e.b(j7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof c) && Float.compare(this.f7862a, ((c) obj).f7862a) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7862a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f7862a + "%)";
    }
}
