package i2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f1 implements q0 {

    /* renamed from: a, reason: collision with root package name */
    public final y2.f f4584a;

    public f1(y2.f fVar) {
        this.f4584a = fVar;
    }

    @Override // i2.q0
    public final int a(u4.k kVar, long j7, int i10, u4.m mVar) {
        int i11 = (int) (j7 >> 32);
        if (i10 >= i11) {
            float f10 = (i11 - i10) / 2.0f;
            float f11 = 0.0f;
            if (mVar != u4.m.P) {
                f11 = 0.0f * (-1);
            }
            return Math.round((1 + f11) * f10);
        }
        return f2.e.l(this.f4584a.a(i10, i11, mVar), 0, i11 - i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof f1) && this.f4584a.equals(((f1) obj).f4584a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + (Float.hashCode(this.f4584a.f9654a) * 31);
    }

    public final String toString() {
        return "Horizontal(alignment=" + this.f4584a + ", margin=0)";
    }
}
