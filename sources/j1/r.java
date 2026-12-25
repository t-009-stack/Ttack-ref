package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class r implements r8.c {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ v3.p0 S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    public /* synthetic */ r(v3.c1 c1Var, v3.m0 m0Var, v3.p0 p0Var, int i10, int i11, t tVar) {
        this.T = c1Var;
        this.U = m0Var;
        this.S = p0Var;
        this.Q = i10;
        this.R = i11;
        this.V = tVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        m1 m1Var;
        int a10;
        switch (this.P) {
            case 0:
                q.b((v3.b1) obj, (v3.c1) this.T, (v3.m0) this.U, this.S.getLayoutDirection(), this.Q, this.R, ((t) this.V).f5053a);
                return c8.a0.f1343a;
            default:
                v3.c1[] c1VarArr = (v3.c1[]) this.T;
                x xVar = (x) this.U;
                int[] iArr = (int[]) this.V;
                v3.b1 b1Var = (v3.b1) obj;
                int length = c1VarArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    v3.c1 c1Var = c1VarArr[i10];
                    int i12 = i11 + 1;
                    s8.j.c(c1Var);
                    Object i13 = c1Var.i();
                    d dVar = null;
                    if (i13 instanceof m1) {
                        m1Var = (m1) i13;
                    } else {
                        m1Var = null;
                    }
                    u4.m layoutDirection = this.S.getLayoutDirection();
                    if (m1Var != null) {
                        dVar = m1Var.f5034c;
                    }
                    d dVar2 = dVar;
                    int i14 = this.Q;
                    if (dVar2 != null) {
                        a10 = dVar2.i(i14, c1Var.P, layoutDirection, c1Var, this.R);
                    } else {
                        a10 = xVar.f5085b.a(c1Var.P, i14, layoutDirection);
                    }
                    b1Var.g(c1Var, a10, iArr[i11], 0.0f);
                    i10++;
                    i11 = i12;
                }
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ r(v3.c1[] c1VarArr, x xVar, int i10, int i11, v3.p0 p0Var, int[] iArr) {
        this.T = c1VarArr;
        this.U = xVar;
        this.Q = i10;
        this.R = i11;
        this.S = p0Var;
        this.V = iArr;
    }
}
