package i2;

import h2.q5;
import h2.s5;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends j8.i implements r8.g {
    public int T;
    public /* synthetic */ m U;
    public /* synthetic */ p0 V;
    public /* synthetic */ Object W;
    public final /* synthetic */ o X;
    public final /* synthetic */ float Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(o oVar, float f10, h8.c cVar) {
        super(4, cVar);
        this.X = oVar;
        this.Y = f10;
    }

    @Override // r8.g
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        e eVar = new e(this.X, this.Y, (h8.c) obj4);
        eVar.U = (m) obj;
        eVar.V = (p0) obj2;
        eVar.W = obj3;
        return eVar.o(c8.a0.f1343a);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, s8.r] */
    @Override // j8.a
    public final Object o(Object obj) {
        float h6;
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
            m mVar = this.U;
            float d10 = this.V.d(this.W);
            if (!Float.isNaN(d10)) {
                ?? obj2 = new Object();
                o oVar = this.X;
                if (Float.isNaN(oVar.f4613j.h())) {
                    h6 = 0.0f;
                } else {
                    h6 = oVar.f4613j.h();
                }
                obj2.P = h6;
                b1.m mVar2 = ((s5) oVar.f4607c.Q).f4359c;
                q5 q5Var = new q5(mVar, obj2, 1);
                this.U = null;
                this.V = null;
                this.T = 1;
                if (b1.e.c(h6, d10, this.Y, mVar2, q5Var, this) == aVar) {
                    return aVar;
                }
            }
        }
        return c8.a0.f1343a;
    }
}
