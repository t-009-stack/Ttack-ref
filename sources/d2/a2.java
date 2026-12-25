package d2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a2 {

    /* renamed from: a, reason: collision with root package name */
    public final long f2641a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2642b;

    public a2(long j7, long j9) {
        this.f2641a = j7;
        this.f2642b = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a2)) {
            return false;
        }
        a2 a2Var = (a2) obj;
        if (f3.s.c(this.f2641a, a2Var.f2641a) && f3.s.c(this.f2642b, a2Var.f2642b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = f3.s.f3587h;
        return Long.hashCode(this.f2642b) + (Long.hashCode(this.f2641a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionColors(selectionHandleColor=");
        a1.a.r(this.f2641a, sb2, ", selectionBackgroundColor=");
        sb2.append((Object) f3.s.i(this.f2642b));
        sb2.append(')');
        return sb2.toString();
    }
}
