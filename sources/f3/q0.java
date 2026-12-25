package f3;

import android.graphics.Shader;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q0 extends p {

    /* renamed from: a, reason: collision with root package name */
    public final long f3578a;

    public q0(long j7) {
        this.f3578a = j7;
    }

    @Override // f3.p
    public final void a(float f10, long j7, g gVar) {
        gVar.z(1.0f);
        long j9 = this.f3578a;
        if (f10 != 1.0f) {
            j9 = s.b(s.d(j9) * f10, j9);
        }
        gVar.B(j9);
        if (((Shader) gVar.f3531d) != null) {
            gVar.F(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        if (s.c(this.f3578a, ((q0) obj).f3578a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = s.f3587h;
        return Long.hashCode(this.f3578a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) s.i(this.f3578a)) + ')';
    }
}
