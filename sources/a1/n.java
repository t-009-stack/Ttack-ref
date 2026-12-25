package a1;

import b1.s1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends s8.k implements r8.e {
    public final /* synthetic */ int Q = 1;
    public final /* synthetic */ s1 R;
    public final /* synthetic */ y2.r S;
    public final /* synthetic */ r8.c T;
    public final /* synthetic */ s2.d U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(s1 s1Var, y2.r rVar, b1.b0 b0Var, r8.c cVar, s2.d dVar, int i10) {
        super(2);
        this.R = s1Var;
        this.S = rVar;
        this.W = b0Var;
        this.T = cVar;
        this.U = dVar;
        this.V = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.Q) {
            case 0:
                ((Number) obj2).intValue();
                r8.c cVar = (r8.c) this.W;
                p.a(this.R, this.S, this.T, cVar, this.U, (k2.r) obj, k2.s.G(this.V | 1));
                return c8.a0.f1343a;
            default:
                ((Number) obj2).intValue();
                b1.b0 b0Var = (b1.b0) this.W;
                j0.d(this.R, this.S, b0Var, this.T, this.U, (k2.r) obj, k2.s.G(this.V | 1));
                return c8.a0.f1343a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(s1 s1Var, y2.r rVar, r8.c cVar, r8.c cVar2, s2.d dVar, int i10) {
        super(2);
        this.R = s1Var;
        this.S = rVar;
        this.T = cVar;
        this.W = cVar2;
        this.U = dVar;
        this.V = i10;
    }
}
