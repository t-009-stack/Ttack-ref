package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z6 {

    /* renamed from: a, reason: collision with root package name */
    public final y2.h f4486a;

    /* renamed from: b, reason: collision with root package name */
    public final y2.h f4487b;

    public z6() {
        y2.h hVar = y2.c.f9650b0;
        this.f4486a = hVar;
        this.f4487b = hVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof z6) {
                z6 z6Var = (z6) obj;
                if (!s8.j.b(this.f4486a, z6Var.f4486a) || !s8.j.b(this.f4487b, z6Var.f4487b)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4487b.f9656a) + a1.a.b(this.f4486a.f9656a, Boolean.hashCode(false) * 31, 31);
    }

    public final String toString() {
        return "Attached(alwaysMinimize=false, minimizedAlignment=" + this.f4486a + ", expandedAlignment=" + this.f4487b + ')';
    }
}
