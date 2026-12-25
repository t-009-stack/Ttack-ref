package d1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f2542a;

    /* renamed from: b, reason: collision with root package name */
    public final j1.j1 f2543b;

    public l1() {
        long d10 = f3.y.d(4284900966L);
        j1.j1 d11 = j1.d.d(0.0f, 3);
        this.f2542a = d10;
        this.f2543b = d11;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this != obj) {
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (l1.class.equals(cls)) {
                s8.j.d("null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration", obj);
                l1 l1Var = (l1) obj;
                if (!f3.s.c(this.f2542a, l1Var.f2542a) || !s8.j.b(this.f2543b, l1Var.f2543b)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10 = f3.s.f3587h;
        return this.f2543b.hashCode() + (Long.hashCode(this.f2542a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OverscrollConfiguration(glowColor=");
        a1.a.r(this.f2542a, sb2, ", drawPadding=");
        sb2.append(this.f2543b);
        sb2.append(')');
        return sb2.toString();
    }
}
