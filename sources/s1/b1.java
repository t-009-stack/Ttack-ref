package s1;

import com.oxprobabillity.hardtack.td;
import com.oxprobabillity.hardtack.wd;
import f1.q1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b1 extends j8.i implements r8.f {
    public int T;
    public /* synthetic */ q1 U;
    public /* synthetic */ long V;
    public final /* synthetic */ d9.x W;
    public final /* synthetic */ k2.z0 X;
    public final /* synthetic */ h1.k Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(d9.x xVar, k2.z0 z0Var, h1.k kVar, h8.c cVar) {
        super(3, cVar);
        this.W = xVar;
        this.X = z0Var;
        this.Y = kVar;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        long j7 = ((e3.b) obj2).f3041a;
        k2.z0 z0Var = this.X;
        h1.k kVar = this.Y;
        b1 b1Var = new b1(this.W, z0Var, kVar, (h8.c) obj3);
        b1Var.U = (q1) obj;
        b1Var.V = j7;
        return b1Var.o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final Object o(Object obj) {
        i8.a aVar = i8.a.P;
        int i10 = this.T;
        d9.x xVar = this.W;
        if (i10 != 0) {
            if (i10 == 1) {
                za.b.H(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            za.b.H(obj);
            q1 q1Var = this.U;
            d9.z.r(xVar, null, null, new wd(this.X, this.V, this.Y, null, 5), 3);
            this.T = 1;
            obj = q1Var.f(this);
            if (obj == aVar) {
                return aVar;
            }
        }
        d9.z.r(xVar, null, null, new td(this.X, ((Boolean) obj).booleanValue(), this.Y, null), 3);
        return c8.a0.f1343a;
    }
}
