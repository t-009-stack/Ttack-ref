package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class o1 implements r8.c {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ o1(j2 j2Var, int i10, v3.c1 c1Var, int i11, v3.p0 p0Var) {
        this.S = j2Var;
        this.Q = i10;
        this.T = c1Var;
        this.R = i11;
        this.U = p0Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        m1 m1Var;
        int a10;
        switch (this.P) {
            case 0:
                v3.c1[] c1VarArr = (v3.c1[]) this.S;
                p1 p1Var = (p1) this.T;
                int[] iArr = (int[]) this.U;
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
                    if (m1Var != null) {
                        dVar = m1Var.f5034c;
                    }
                    d dVar2 = dVar;
                    int i14 = this.Q;
                    if (dVar2 != null) {
                        a10 = dVar2.i(i14, c1Var.Q, u4.m.P, c1Var, this.R);
                    } else {
                        a10 = p1Var.f5044b.a(c1Var.Q, i14);
                    }
                    b1Var.g(c1Var, iArr[i11], a10, 0.0f);
                    i10++;
                    i11 = i12;
                }
                return c8.a0.f1343a;
            default:
                j2 j2Var = (j2) this.S;
                v3.b1.i((v3.b1) obj, (v3.c1) this.T, ((u4.j) j2Var.f5022e0.e(new u4.l(((this.Q - r1.P) << 32) | ((this.R - r1.Q) & 4294967295L)), ((v3.p0) this.U).getLayoutDirection())).f8673a);
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ o1(v3.c1[] c1VarArr, p1 p1Var, int i10, int i11, int[] iArr) {
        this.S = c1VarArr;
        this.T = p1Var;
        this.Q = i10;
        this.R = i11;
        this.U = iArr;
    }
}
