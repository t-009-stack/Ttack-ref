package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r5 extends j8.i implements r8.g {
    public int T;
    public /* synthetic */ i2.m U;
    public /* synthetic */ i2.p0 V;
    public /* synthetic */ t5 W;
    public final /* synthetic */ s5 X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ b1.b0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(s5 s5Var, float f10, b1.b0 b0Var, h8.c cVar) {
        super(4, cVar);
        this.X = s5Var;
        this.Y = f10;
        this.Z = b0Var;
    }

    @Override // r8.g
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        float f10 = this.Y;
        b1.b0 b0Var = this.Z;
        r5 r5Var = new r5(this.X, f10, b0Var, (h8.c) obj4);
        r5Var.U = (i2.m) obj;
        r5Var.V = (i2.p0) obj2;
        r5Var.W = (t5) obj3;
        return r5Var.o(c8.a0.f1343a);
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
            i2.m mVar = this.U;
            float d10 = this.V.d(this.W);
            if (!Float.isNaN(d10)) {
                ?? obj2 = new Object();
                s5 s5Var = this.X;
                if (Float.isNaN(s5Var.f4360d.f4613j.h())) {
                    h6 = 0.0f;
                } else {
                    h6 = s5Var.f4360d.f4613j.h();
                }
                float f10 = h6;
                obj2.P = f10;
                q5 q5Var = new q5(mVar, obj2, 0);
                this.U = null;
                this.V = null;
                this.T = 1;
                if (b1.e.c(f10, d10, this.Y, this.Z, q5Var, this) == aVar) {
                    return aVar;
                }
            }
        }
        return c8.a0.f1343a;
    }
}
