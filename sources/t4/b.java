package t4;

import f3.m0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements o {

    /* renamed from: a, reason: collision with root package name */
    public final m0 f8562a;

    /* renamed from: b, reason: collision with root package name */
    public final float f8563b;

    public b(m0 m0Var, float f10) {
        this.f8562a = m0Var;
        this.f8563b = f10;
    }

    @Override // t4.o
    public final long a() {
        int i10 = f3.s.f3587h;
        return f3.s.f3586g;
    }

    @Override // t4.o
    public final f3.p b() {
        return this.f8562a;
    }

    @Override // t4.o
    public final float c() {
        return this.f8563b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (s8.j.b(this.f8562a, bVar.f8562a) && Float.compare(this.f8563b, bVar.f8563b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8563b) + (this.f8562a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BrushStyle(value=");
        sb2.append(this.f8562a);
        sb2.append(", alpha=");
        return a1.a.n(sb2, this.f8563b, ')');
    }
}
