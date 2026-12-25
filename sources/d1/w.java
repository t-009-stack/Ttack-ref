package d1;

import x3.a2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class w implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ s8.q Q;

    public /* synthetic */ w(s8.q qVar, int i10) {
        this.P = i10;
        this.Q = qVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        boolean z3;
        switch (this.P) {
            case 0:
                a2 a2Var = (a2) obj;
                s8.q qVar = this.Q;
                if (!qVar.P) {
                    s8.j.d("null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode", a2Var);
                    if (!((f1.w1) a2Var).f3459d0) {
                        z3 = false;
                        qVar.P = z3;
                        return Boolean.valueOf(!z3);
                    }
                }
                z3 = true;
                qVar.P = z3;
                return Boolean.valueOf(!z3);
            default:
                if (((d2.u) obj).f2752f.f4761a.f4750a.Q.length() > 0) {
                    this.Q.P = false;
                }
                return c8.a0.f1343a;
        }
    }
}
