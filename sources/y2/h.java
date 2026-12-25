package y2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements d {

    /* renamed from: a, reason: collision with root package name */
    public final float f9656a;

    public h(float f10) {
        this.f9656a = f10;
    }

    @Override // y2.d
    public final int a(int i10, int i11, u4.m mVar) {
        float f10 = (i11 - i10) / 2.0f;
        u4.m mVar2 = u4.m.P;
        float f11 = this.f9656a;
        if (mVar != mVar2) {
            f11 *= -1;
        }
        return Math.round((1 + f11) * f10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof h) && Float.compare(this.f9656a, ((h) obj).f9656a) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9656a);
    }

    public final String toString() {
        return a1.a.n(new StringBuilder("Horizontal(bias="), this.f9656a, ')');
    }
}
