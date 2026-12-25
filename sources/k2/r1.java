package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class r1 {

    /* renamed from: a, reason: collision with root package name */
    public final v0 f5659a;

    public r1(r8.a aVar) {
        this.f5659a = new v0(aVar);
    }

    public abstract s1 a(Object obj);

    public x2 b() {
        return this.f5659a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final x2 c(s1 s1Var, x2 x2Var) {
        j0 j0Var = null;
        if (x2Var instanceof j0) {
            if (s1Var.f5670d) {
                j0Var = (j0) x2Var;
                j0Var.f5567a.setValue(s1Var.a());
            }
        } else if (x2Var instanceof w2) {
            if ((s1Var.f5668b || s1Var.e != null) && !s1Var.f5670d) {
                w2 w2Var = (w2) x2Var;
                if (s8.j.b(s1Var.a(), w2Var.f5691a)) {
                    j0Var = w2Var;
                }
            }
        } else if (x2Var instanceof d0) {
            s1Var.getClass();
        }
        if (j0Var == null) {
            if (s1Var.f5670d) {
                Object obj = s1Var.e;
                p2 p2Var = s1Var.f5669c;
                if (p2Var == null) {
                    p2Var = f.V;
                }
                return new j0(new j1(obj, p2Var));
            }
            return new w2(s1Var.a());
        }
        return j0Var;
    }
}
