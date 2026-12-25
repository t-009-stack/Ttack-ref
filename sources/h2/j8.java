package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j8 {

    /* renamed from: a, reason: collision with root package name */
    public final d1.k1 f4198a;

    /* renamed from: b, reason: collision with root package name */
    public final b1.p0 f4199b = new b1.p0(Boolean.FALSE);

    /* renamed from: c, reason: collision with root package name */
    public d9.k f4200c;

    public j8(d1.k1 k1Var) {
        this.f4198a = k1Var;
    }

    public final void a() {
        this.f4199b.f656c.setValue(Boolean.FALSE);
    }

    public final boolean b() {
        b1.p0 p0Var = this.f4199b;
        if (!((Boolean) p0Var.f655b.getValue()).booleanValue() && !((Boolean) p0Var.f656c.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    public final Object c(d1.g1 g1Var, j8.i iVar) {
        h8.c cVar = null;
        i8 i8Var = new i8(this, new d2.a1(this, cVar, 2), g1Var, cVar, 0);
        d1.k1 k1Var = this.f4198a;
        k1Var.getClass();
        Object f10 = d9.z.f(new com.oxprobabillity.hardtack.p6(g1Var, k1Var, i8Var, (h8.c) null), iVar);
        if (f10 == i8.a.P) {
            return f10;
        }
        return c8.a0.f1343a;
    }
}
