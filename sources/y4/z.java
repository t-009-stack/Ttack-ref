package y4;

import k2.c0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final int f9923a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9924b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f9925c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f9926d;
    public final boolean e;

    public z(int i10, boolean z3) {
        this((i10 & 1) != 0 ? false : z3, a0.P, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z) {
            z zVar = (z) obj;
            if (this.f9923a == zVar.f9923a && this.f9924b == zVar.f9924b && this.f9925c == zVar.f9925c && this.f9926d == zVar.f9926d && this.e == zVar.e) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + a1.a.f(a1.a.f(a1.a.f(a1.a.f(this.f9923a * 31, 31, this.f9924b), 31, this.f9925c), 31, this.f9926d), 31, this.e);
    }

    public z(boolean z3, a0 a0Var, boolean z10) {
        c0 c0Var = l.f9885a;
        int i10 = !z3 ? 262152 : 262144;
        i10 = a0Var == a0.Q ? i10 | 8192 : i10;
        i10 = z10 ? i10 : i10 | 512;
        boolean z11 = a0Var == a0.P;
        this.f9923a = i10;
        this.f9924b = z11;
        this.f9925c = true;
        this.f9926d = true;
        this.e = true;
    }
}
