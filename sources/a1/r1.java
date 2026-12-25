package a1;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r1 {

    /* renamed from: a, reason: collision with root package name */
    public final g1 f74a;

    /* renamed from: b, reason: collision with root package name */
    public final o1 f75b;

    /* renamed from: c, reason: collision with root package name */
    public final n0 f76c;

    /* renamed from: d, reason: collision with root package name */
    public final l1 f77d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f78f;

    public r1(g1 g1Var, o1 o1Var, n0 n0Var, l1 l1Var, boolean z3, Map map) {
        this.f74a = g1Var;
        this.f75b = o1Var;
        this.f76c = n0Var;
        this.f77d = l1Var;
        this.e = z3;
        this.f78f = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        if (s8.j.b(this.f74a, r1Var.f74a) && s8.j.b(this.f75b, r1Var.f75b) && s8.j.b(this.f76c, r1Var.f76c) && s8.j.b(this.f77d, r1Var.f77d) && this.e == r1Var.e && s8.j.b(this.f78f, r1Var.f78f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i10 = 0;
        g1 g1Var = this.f74a;
        if (g1Var == null) {
            hashCode = 0;
        } else {
            hashCode = g1Var.hashCode();
        }
        int i11 = hashCode * 31;
        o1 o1Var = this.f75b;
        if (o1Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = o1Var.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        n0 n0Var = this.f76c;
        if (n0Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = n0Var.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        l1 l1Var = this.f77d;
        if (l1Var != null) {
            i10 = l1Var.hashCode();
        }
        return this.f78f.hashCode() + a.f((i13 + i10) * 961, 31, this.e);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.f74a + ", slide=" + this.f75b + ", changeSize=" + this.f76c + ", scale=" + this.f77d + ", veil=null, hold=" + this.e + ", effectsMap=" + this.f78f + ')';
    }

    public /* synthetic */ r1(g1 g1Var, o1 o1Var, n0 n0Var, l1 l1Var, LinkedHashMap linkedHashMap, int i10) {
        this((i10 & 1) != 0 ? null : g1Var, (i10 & 2) != 0 ? null : o1Var, (i10 & 4) != 0 ? null : n0Var, (i10 & 8) != 0 ? null : l1Var, (i10 & 32) == 0, (i10 & 64) != 0 ? d8.w.P : linkedHashMap);
    }
}
