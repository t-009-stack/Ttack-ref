package a1;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f1 {

    /* renamed from: b, reason: collision with root package name */
    public static final f1 f41b = new f1(new r1((g1) null, (o1) null, (n0) null, (l1) null, (LinkedHashMap) null, 127));

    /* renamed from: c, reason: collision with root package name */
    public static final f1 f42c = new f1(new r1((g1) null, (o1) null, (n0) null, (l1) null, (LinkedHashMap) null, 95));

    /* renamed from: a, reason: collision with root package name */
    public final r1 f43a;

    public f1(r1 r1Var) {
        this.f43a = r1Var;
    }

    public final f1 a(f1 f1Var) {
        boolean z3;
        r1 r1Var = f1Var.f43a;
        g1 g1Var = r1Var.f74a;
        r1 r1Var2 = this.f43a;
        if (g1Var == null) {
            g1Var = r1Var2.f74a;
        }
        o1 o1Var = r1Var.f75b;
        if (o1Var == null) {
            o1Var = r1Var2.f75b;
        }
        n0 n0Var = r1Var.f76c;
        if (n0Var == null) {
            n0Var = r1Var2.f76c;
        }
        l1 l1Var = r1Var.f77d;
        if (l1Var == null) {
            l1Var = r1Var2.f77d;
        }
        if (!r1Var.e && !r1Var2.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        return new f1(new r1(g1Var, o1Var, n0Var, l1Var, z3, d8.c0.K(r1Var2.f78f, r1Var.f78f)));
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof f1) && s8.j.b(((f1) obj).f43a, this.f43a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f43a.hashCode();
    }

    public final String toString() {
        String str;
        String str2;
        String str3;
        if (equals(f41b)) {
            return "ExitTransition.None";
        }
        if (equals(f42c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb2 = new StringBuilder("ExitTransition: \nFade - ");
        r1 r1Var = this.f43a;
        g1 g1Var = r1Var.f74a;
        String str4 = null;
        if (g1Var != null) {
            str = g1Var.toString();
        } else {
            str = null;
        }
        sb2.append(str);
        sb2.append(",\nSlide - ");
        o1 o1Var = r1Var.f75b;
        if (o1Var != null) {
            str2 = o1Var.toString();
        } else {
            str2 = null;
        }
        sb2.append(str2);
        sb2.append(",\nShrink - ");
        n0 n0Var = r1Var.f76c;
        if (n0Var != null) {
            str3 = n0Var.toString();
        } else {
            str3 = null;
        }
        sb2.append(str3);
        sb2.append(",\nScale - ");
        l1 l1Var = r1Var.f77d;
        if (l1Var != null) {
            str4 = l1Var.toString();
        }
        sb2.append(str4);
        sb2.append(",\nKeepUntilTransitionsFinished - ");
        sb2.append(r1Var.e);
        return sb2.toString();
    }
}
