package v3;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 extends x3.c0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f9024b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r8.e f9025c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(j0 j0Var, r8.e eVar, String str) {
        super(str);
        this.f9024b = j0Var;
        this.f9025c = eVar;
    }

    @Override // v3.n0
    public final o0 c(p0 p0Var, List list, long j7) {
        j0 j0Var = this.f9024b;
        e0 e0Var = j0Var.W;
        e0Var.P = p0Var.getLayoutDirection();
        e0Var.Q = p0Var.b();
        e0Var.R = p0Var.j();
        boolean o10 = p0Var.o();
        r8.e eVar = this.f9025c;
        if (!o10 && j0Var.P.X != null) {
            j0Var.T = 0;
            o0 o0Var = (o0) eVar.e(j0Var.X, new u4.a(j7));
            return new f0(o0Var, j0Var, j0Var.T, o0Var, 0);
        }
        j0Var.S = 0;
        o0 o0Var2 = (o0) eVar.e(e0Var, new u4.a(j7));
        return new f0(o0Var2, j0Var, j0Var.S, o0Var2, 1);
    }
}
