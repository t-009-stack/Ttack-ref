package g3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f3811a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3812b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3813c;

    public c(long j7, int i10, String str) {
        this.f3811a = str;
        this.f3812b = j7;
        this.f3813c = i10;
        if (str.length() != 0) {
            if (i10 >= -1 && i10 <= 63) {
                return;
            } else {
                throw new IllegalArgumentException("The id must be between -1 and 63");
            }
        }
        throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
    }

    public abstract float a(int i10);

    public abstract float b(int i10);

    public boolean c() {
        return false;
    }

    public abstract long d(float f10, float f11, float f12);

    public abstract float e(float f10, float f11, float f12);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f3813c != cVar.f3813c || !s8.j.b(this.f3811a, cVar.f3811a)) {
            return false;
        }
        return b.a(this.f3812b, cVar.f3812b);
    }

    public abstract long f(float f10, float f11, float f12, float f13, c cVar);

    public int hashCode() {
        int hashCode = this.f3811a.hashCode() * 31;
        int i10 = b.e;
        return a1.a.g(this.f3812b, hashCode, 31) + this.f3813c;
    }

    public final String toString() {
        return this.f3811a + " (id=" + this.f3813c + ", model=" + ((Object) b.b(this.f3812b)) + ')';
    }
}
