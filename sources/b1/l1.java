package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final z1 f639a;

    /* renamed from: b, reason: collision with root package name */
    public final k2.j1 f640b = k2.s.x(null);

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s1 f641c;

    public l1(s1 s1Var, z1 z1Var, String str) {
        this.f641c = s1Var;
        this.f639a = z1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final k1 a(r8.c cVar, r8.c cVar2) {
        k2.j1 j1Var = this.f640b;
        k1 k1Var = (k1) j1Var.getValue();
        s1 s1Var = this.f641c;
        if (k1Var == null) {
            Object g5 = cVar2.g(s1Var.c());
            Object g10 = cVar2.g(s1Var.c());
            z1 z1Var = this.f639a;
            s sVar = (s) z1Var.f716a.g(g10);
            sVar.d();
            o1 o1Var = new o1(s1Var, g5, sVar, z1Var);
            k1Var = new k1(this, o1Var, cVar, cVar2);
            j1Var.setValue(k1Var);
            s1Var.f672i.add(o1Var);
        }
        k1Var.R = (s8.k) cVar2;
        k1Var.Q = cVar;
        k1Var.a(s1Var.f());
        return k1Var;
    }
}
