package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class i1 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ s1 Q;

    public /* synthetic */ i1(s1 s1Var, int i10) {
        this.P = i10;
        this.Q = s1Var;
    }

    @Override // r8.a
    public final Object a() {
        boolean z3;
        switch (this.P) {
            case 0:
                s1 s1Var = this.Q;
                if (s8.j.b(s1Var.f668d.getValue(), s1Var.c()) && s1Var.f670g.h() == Long.MIN_VALUE && !((Boolean) s1Var.f671h.getValue()).booleanValue()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            default:
                return Long.valueOf(this.Q.b());
        }
    }
}
