package i4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final g0 f4768a;

    /* renamed from: b, reason: collision with root package name */
    public final g0 f4769b;

    /* renamed from: c, reason: collision with root package name */
    public final g0 f4770c;

    /* renamed from: d, reason: collision with root package name */
    public final g0 f4771d;

    public m0(g0 g0Var, g0 g0Var2, g0 g0Var3, g0 g0Var4) {
        this.f4768a = g0Var;
        this.f4769b = g0Var2;
        this.f4770c = g0Var3;
        this.f4771d = g0Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        if (s8.j.b(this.f4768a, m0Var.f4768a) && s8.j.b(this.f4769b, m0Var.f4769b) && s8.j.b(this.f4770c, m0Var.f4770c) && s8.j.b(this.f4771d, m0Var.f4771d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        g0 g0Var = this.f4768a;
        if (g0Var != null) {
            i10 = g0Var.hashCode();
        } else {
            i10 = 0;
        }
        int i14 = i10 * 31;
        g0 g0Var2 = this.f4769b;
        if (g0Var2 != null) {
            i11 = g0Var2.hashCode();
        } else {
            i11 = 0;
        }
        int i15 = (i14 + i11) * 31;
        g0 g0Var3 = this.f4770c;
        if (g0Var3 != null) {
            i12 = g0Var3.hashCode();
        } else {
            i12 = 0;
        }
        int i16 = (i15 + i12) * 31;
        g0 g0Var4 = this.f4771d;
        if (g0Var4 != null) {
            i13 = g0Var4.hashCode();
        }
        return i16 + i13;
    }
}
