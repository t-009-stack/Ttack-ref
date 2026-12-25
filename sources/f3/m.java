package f3;

import android.graphics.BlendModeColorFilter;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final BlendModeColorFilter f3553a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3554b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3555c;

    public m(long j7, int i10) {
        this.f3553a = new BlendModeColorFilter(y.x(j7), y.u(i10));
        this.f3554b = j7;
        this.f3555c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (s.c(this.f3554b, mVar.f3554b) && this.f3555c == mVar.f3555c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = s.f3587h;
        return Integer.hashCode(this.f3555c) + (Long.hashCode(this.f3554b) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BlendModeColorFilter(color=");
        a1.a.r(this.f3554b, sb2, ", blendMode=");
        sb2.append((Object) y.B(this.f3555c));
        sb2.append(')');
        return sb2.toString();
    }
}
