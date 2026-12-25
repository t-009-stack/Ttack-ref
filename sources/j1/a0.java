package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a0 extends d {

    /* renamed from: i, reason: collision with root package name */
    public final y2.d f4930i;

    public a0(y2.h hVar) {
        this.f4930i = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a0) && s8.j.b(this.f4930i, ((a0) obj).f4930i)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4930i.hashCode();
    }

    @Override // j1.d
    public final int i(int i10, int i11, u4.m mVar, v3.c1 c1Var, int i12) {
        return this.f4930i.a(i11, i10, mVar);
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.f4930i + ')';
    }
}
