package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t7 extends j8.i implements r8.e {
    public int T;
    public final /* synthetic */ l U;
    public final /* synthetic */ float V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ k2.z0 X;
    public final /* synthetic */ k2.z0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(l lVar, float f10, boolean z3, k2.z0 z0Var, k2.z0 z0Var2, h8.c cVar) {
        super(2, cVar);
        this.U = lVar;
        this.V = f10;
        this.W = z3;
        this.X = z0Var;
        this.Y = z0Var2;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((t7) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new t7(this.U, this.V, this.W, this.X, this.Y, cVar);
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [b1.b0, java.lang.Object] */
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
            float f10 = y7.f4466a;
            k2.z0 z0Var = this.X;
            float intBitsToFloat = Float.intBitsToFloat((int) (((e3.b) z0Var.getValue()).f3041a >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (((e3.b) z0Var.getValue()).f3041a & 4294967295L));
            long j7 = ((u4.j) this.Y.getValue()).f8673a;
            ?? obj2 = new Object();
            this.T = 1;
            if (y7.p(this.U, intBitsToFloat, intBitsToFloat2, this.V, this.W, j7, obj2, this) == aVar) {
                return aVar;
            }
        }
        return c8.a0.f1343a;
    }
}
