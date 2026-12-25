package s1;

import d2.v1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class s implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ v1 Q;
    public final /* synthetic */ s2.d R;
    public final /* synthetic */ int S;

    public /* synthetic */ s(v1 v1Var, s2.d dVar, int i10, int i11) {
        this.P = i11;
        this.Q = v1Var;
        this.R = dVar;
        this.S = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        int i10 = this.P;
        k2.r rVar = (k2.r) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                m0.d(this.Q, this.R, rVar, k2.s.G(this.S | 1));
                break;
            default:
                m0.f(this.Q, this.R, rVar, k2.s.G(this.S | 1));
                break;
        }
        return c8.a0.f1343a;
    }
}
