package q9;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 implements o9.e {

    /* renamed from: a, reason: collision with root package name */
    public final o9.e f7730a;

    /* renamed from: b, reason: collision with root package name */
    public final o9.e f7731b;

    public g0(o9.e eVar, o9.e eVar2) {
        s8.j.f("keyDesc", eVar);
        s8.j.f("valueDesc", eVar2);
        this.f7730a = eVar;
        this.f7731b = eVar2;
    }

    @Override // o9.e
    public final int a(String str) {
        s8.j.f("name", str);
        Integer T = a9.u.T(str);
        if (T != null) {
            return T.intValue();
        }
        throw new IllegalArgumentException(str.concat(" is not a valid map index"));
    }

    @Override // o9.e
    public final String b() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // o9.e
    public final f2.h c() {
        return o9.i.f7132j;
    }

    @Override // o9.e
    public final int d() {
        return 2;
    }

    @Override // o9.e
    public final String e(int i10) {
        return String.valueOf(i10);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof g0) {
                g0 g0Var = (g0) obj;
                if (!s8.j.b(this.f7730a, g0Var.f7730a) || !s8.j.b(this.f7731b, g0Var.f7731b)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f7731b.hashCode() + ((this.f7730a.hashCode() + 710441009) * 31);
    }

    @Override // o9.e
    public final List i(int i10) {
        if (i10 >= 0) {
            return d8.v.P;
        }
        throw new IllegalArgumentException(e2.a.h(i10, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
    }

    @Override // o9.e
    public final o9.e j(int i10) {
        if (i10 >= 0) {
            int i11 = i10 % 2;
            if (i11 != 0) {
                if (i11 == 1) {
                    return this.f7731b;
                }
                throw new IllegalStateException("Unreached");
            }
            return this.f7730a;
        }
        throw new IllegalArgumentException(e2.a.h(i10, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
    }

    @Override // o9.e
    public final boolean k(int i10) {
        if (i10 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(e2.a.h(i10, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.f7730a + ", " + this.f7731b + ')';
    }
}
