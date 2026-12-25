package d3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ c0 R;
    public final /* synthetic */ c0 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ a1.k U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(c0 c0Var, c0 c0Var2, Object obj, int i10, a1.k kVar, int i11) {
        super(1);
        this.Q = i11;
        this.R = c0Var;
        this.S = c0Var2;
        this.V = obj;
        this.T = i10;
        this.U = kVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.Q) {
            case 0:
                v3.e eVar = (v3.e) obj;
                c0 c0Var = this.S;
                if (this.R != ((p) ((y3.t) x3.l.w(c0Var)).getFocusOwner()).g()) {
                    return Boolean.TRUE;
                }
                boolean B = d.B(c0Var, (c0) this.V, this.T, this.U);
                Boolean valueOf = Boolean.valueOf(B);
                if (!B && eVar.a()) {
                    return null;
                }
                return valueOf;
            default:
                v3.e eVar2 = (v3.e) obj;
                c0 c0Var2 = this.S;
                if (this.R != ((p) ((y3.t) x3.l.w(c0Var2)).getFocusOwner()).g()) {
                    return Boolean.TRUE;
                }
                boolean A = d.A(this.T, this.U, c0Var2, (e3.c) this.V);
                Boolean valueOf2 = Boolean.valueOf(A);
                if (!A && eVar2.a()) {
                    return null;
                }
                return valueOf2;
        }
    }
}
