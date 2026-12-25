package a8;

import java.util.HashSet;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final g1 f201a;

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f202b;

    public g0(g1 g1Var, HashSet hashSet) {
        s8.j.f("user", g1Var);
        this.f201a = g1Var;
        this.f202b = hashSet;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof g0) {
                g0 g0Var = (g0) obj;
                if (!s8.j.b(this.f201a, g0Var.f201a) || !this.f202b.equals(g0Var.f202b)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f202b.hashCode() + (this.f201a.f203a.hashCode() * 31);
    }

    public final String toString() {
        return "Neighbour(user=" + this.f201a + ", media=" + this.f202b + ")";
    }
}
