package i2;

import android.view.autofill.AutofillValue;
import x3.a2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class a0 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ f4.a0 Q;

    public /* synthetic */ a0(f4.a0 a0Var, int i10) {
        this.P = i10;
        this.Q = a0Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        Boolean bool;
        h4.a aVar;
        int i10 = this.P;
        boolean z3 = true;
        f4.a0 a0Var = this.Q;
        switch (i10) {
            case 0:
                a2 a2Var = (a2) obj;
                s8.j.d("null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode", a2Var);
                s0 s0Var = (s0) a2Var;
                s0Var.f4622e0 = true;
                s0Var.f4621d0.g(a0Var);
                x3.l.m(s0Var);
                return Boolean.FALSE;
            default:
                AutofillValue autofillValue = ((z2.f) obj).f10584a;
                if (autofillValue.isToggle()) {
                    bool = Boolean.valueOf(autofillValue.getToggleValue());
                } else {
                    bool = null;
                }
                if (bool != null) {
                    if (bool.booleanValue()) {
                        aVar = h4.a.P;
                    } else {
                        aVar = h4.a.Q;
                    }
                    y8.d[] dVarArr = f4.x.f3704a;
                    f4.z zVar = f4.v.J;
                    y8.d dVar = f4.x.f3704a[25];
                    a0Var.a(zVar, aVar);
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
        }
    }
}
