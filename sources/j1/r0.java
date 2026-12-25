package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class r0 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ s0 Q;

    public /* synthetic */ r0(s0 s0Var, int i10) {
        this.P = i10;
        this.Q = s0Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        x3.a2 a2Var = (x3.a2) obj;
        switch (this.P) {
            case 0:
                s8.j.d("null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode", a2Var);
                s0 s0Var = (s0) a2Var;
                e2 e2Var = this.Q.f5051e0;
                if (!s8.j.b(s0Var.f5050d0, e2Var)) {
                    s0Var.f5050d0 = e2Var;
                    s0Var.P0();
                }
                return x3.z1.Q;
            default:
                s8.j.d("null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode", a2Var);
                this.Q.f5050d0 = ((s0) a2Var).f5051e0;
                return Boolean.FALSE;
        }
    }
}
