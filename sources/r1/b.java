package r1;

import u4.f;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final float f7861a;

    public b(float f10) {
        this.f7861a = f10;
    }

    @Override // r1.a
    public final float a(long j7, u4.c cVar) {
        return cVar.z(this.f7861a);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof b) || !f.b(this.f7861a, ((b) obj).f7861a)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7861a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f7861a + ".dp)";
    }
}
