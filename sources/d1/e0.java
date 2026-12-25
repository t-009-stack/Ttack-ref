package d1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 extends j8.i implements r8.f {
    public int T;
    public /* synthetic */ f1.q1 U;
    public /* synthetic */ long V;
    public final /* synthetic */ f0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var, h8.c cVar) {
        super(3, cVar);
        this.W = f0Var;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        long j7 = ((e3.b) obj2).f3041a;
        e0 e0Var = new e0(this.W, (h8.c) obj3);
        e0Var.U = (f1.q1) obj;
        e0Var.V = j7;
        return e0Var.o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final Object o(Object obj) {
        Object obj2;
        i8.a aVar = i8.a.P;
        int i10 = this.T;
        c8.a0 a0Var = c8.a0.f1343a;
        if (i10 != 0) {
            if (i10 == 1) {
                za.b.H(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            za.b.H(obj);
            f1.q1 q1Var = this.U;
            long j7 = this.V;
            f0 f0Var = this.W;
            if (f0Var.f2487k0) {
                this.T = 1;
                h1.k kVar = f0Var.f2482f0;
                if (kVar == null || (obj2 = d9.z.f(new b(q1Var, j7, kVar, f0Var, null), this)) != aVar) {
                    obj2 = a0Var;
                }
                if (obj2 == aVar) {
                    return aVar;
                }
            }
        }
        return a0Var;
    }
}
