package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f4965a;

    public f0(int i10) {
        this.f4965a = i10;
    }

    @Override // j1.e2
    public final int a(u4.c cVar) {
        return this.f4965a;
    }

    @Override // j1.e2
    public final int b(u4.c cVar) {
        return 0;
    }

    @Override // j1.e2
    public final int c(u4.c cVar, u4.m mVar) {
        return 0;
    }

    @Override // j1.e2
    public final int d(u4.c cVar, u4.m mVar) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof f0) && this.f4965a == ((f0) obj).f4965a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4965a * 961;
    }

    public final String toString() {
        return "Insets(left=0, top=" + this.f4965a + ", right=0, bottom=0)";
    }
}
