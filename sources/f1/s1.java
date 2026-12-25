package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s1 extends j8.i implements r8.e {
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ float V;
    public final /* synthetic */ b1.m W;
    public final /* synthetic */ s8.r X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(float f10, b1.m mVar, s8.r rVar, h8.c cVar) {
        super(2, cVar);
        this.V = f10;
        this.W = mVar;
        this.X = rVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((s1) m((h8.c) obj2, (v1) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        s1 s1Var = new s1(this.V, this.W, this.X, cVar);
        s1Var.U = obj;
        return s1Var;
    }

    @Override // j8.a
    public final Object o(Object obj) {
        i8.a aVar = i8.a.P;
        int i10 = this.T;
        if (i10 != 0) {
            if (i10 == 1) {
                za.b.H(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            za.b.H(obj);
            a8.t tVar = new a8.t(25, this.X, (v1) this.U);
            this.T = 1;
            if (b1.e.e(this.V, this.W, tVar, this, 4) == aVar) {
                return aVar;
            }
        }
        return c8.a0.f1343a;
    }
}
