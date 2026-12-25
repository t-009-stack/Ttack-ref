package i2;

import h2.l6;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends j8.i implements r8.f {
    public int T;
    public final /* synthetic */ b2.s U;
    public final /* synthetic */ a1.e0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(b2.s sVar, a1.e0 e0Var, h8.c cVar) {
        super(3, cVar);
        this.U = sVar;
        this.V = e0Var;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        return new n(this.U, this.V, (h8.c) obj3).o(c8.a0.f1343a);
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
            l6 l6Var = (l6) this.U.Q;
            this.T = 1;
            if (this.V.e(l6Var, this) == aVar) {
                return aVar;
            }
        }
        return c8.a0.f1343a;
    }
}
