package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u1 extends j8.i implements r8.e {
    public /* synthetic */ Object T;
    public final /* synthetic */ s8.r U;
    public final /* synthetic */ float V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(s8.r rVar, float f10, h8.c cVar) {
        super(2, cVar);
        this.U = rVar;
        this.V = f10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        u1 u1Var = (u1) m((h8.c) obj2, (v1) obj);
        c8.a0 a0Var = c8.a0.f1343a;
        u1Var.o(a0Var);
        return a0Var;
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        u1 u1Var = new u1(this.U, this.V, cVar);
        u1Var.T = obj;
        return u1Var;
    }

    @Override // j8.a
    public final Object o(Object obj) {
        i8.a aVar = i8.a.P;
        za.b.H(obj);
        this.U.P = ((v1) this.T).a(this.V);
        return c8.a0.f1343a;
    }
}
