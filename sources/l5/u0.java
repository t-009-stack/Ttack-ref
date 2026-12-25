package l5;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class u0 {

    /* renamed from: b, reason: collision with root package name */
    public static final y0 f6233b;

    /* renamed from: a, reason: collision with root package name */
    public final y0 f6234a;

    static {
        m0 i0Var;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            i0Var = new l0();
        } else if (i10 >= 31) {
            i0Var = new k0();
        } else if (i10 >= 30) {
            i0Var = new j0();
        } else {
            i0Var = new i0();
        }
        f6233b = i0Var.b().f6240a.a().f6240a.b().f6240a.c();
    }

    public u0(y0 y0Var) {
        this.f6234a = y0Var;
    }

    public y0 a() {
        return this.f6234a;
    }

    public y0 b() {
        return this.f6234a;
    }

    public y0 c() {
        return this.f6234a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        if (p() == u0Var.p() && o() == u0Var.o() && Objects.equals(l(), u0Var.l()) && Objects.equals(j(), u0Var.j()) && Objects.equals(f(), u0Var.f())) {
            return true;
        }
        return false;
    }

    public d f() {
        return null;
    }

    public e5.b g(int i10) {
        return e5.b.e;
    }

    public e5.b h(int i10) {
        if ((i10 & 8) == 0) {
            return e5.b.e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(p()), Boolean.valueOf(o()), l(), j(), f());
    }

    public e5.b i() {
        return l();
    }

    public e5.b j() {
        return e5.b.e;
    }

    public e5.b k() {
        return l();
    }

    public e5.b l() {
        return e5.b.e;
    }

    public e5.b m() {
        return l();
    }

    public y0 n(int i10, int i11, int i12, int i13) {
        return f6233b;
    }

    public boolean o() {
        return false;
    }

    public boolean p() {
        return false;
    }

    public boolean q(int i10) {
        return true;
    }

    public void d(View view) {
    }

    public void e(y0 y0Var) {
    }

    public void r(e5.b[] bVarArr) {
    }

    public void s(e5.b bVar) {
    }

    public void t(y0 y0Var) {
    }

    public void u(int i10) {
    }
}
