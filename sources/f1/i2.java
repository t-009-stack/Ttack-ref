package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i2 extends j8.i implements r8.e {
    public int T;
    public final /* synthetic */ j2 U;
    public final /* synthetic */ float V;
    public final /* synthetic */ float W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(j2 j2Var, float f10, float f11, h8.c cVar) {
        super(2, cVar);
        this.U = j2Var;
        this.V = f10;
        this.W = f11;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((i2) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new i2(this.U, this.V, this.W, cVar);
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
            q2 q2Var = this.U.C0;
            long floatToRawIntBits = (Float.floatToRawIntBits(this.V) << 32) | (Float.floatToRawIntBits(this.W) & 4294967295L);
            this.T = 1;
            if (c2.a(q2Var, floatToRawIntBits, this) == aVar) {
                return aVar;
            }
        }
        return c8.a0.f1343a;
    }
}
