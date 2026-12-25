package x2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f9253a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f9254b;

    public b(int i10, f2.c cVar, Integer num) {
        this.f9253a = i10;
        this.f9254b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f9253a == bVar.f9253a && s8.j.b(null, null) && s8.j.b(this.f9254b, bVar.f9254b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = 0;
        int hashCode = ((Integer.hashCode(this.f9253a) * 31) + 0) * 31;
        Integer num = this.f9254b;
        if (num != null) {
            i10 = num.hashCode();
        }
        return hashCode + i10;
    }

    public final String toString() {
        return "ComposeStackTraceFrame(groupKey=" + this.f9253a + ", sourceInfo=" + ((Object) null) + ", groupOffset=" + this.f9254b + ')';
    }
}
