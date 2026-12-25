package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 extends j8.i implements r8.f {
    public final /* synthetic */ int T;
    public /* synthetic */ long U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h0(Object obj, h8.c cVar, int i10) {
        super(3, cVar);
        this.T = i10;
        this.V = obj;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        e3.b bVar = (e3.b) obj2;
        switch (this.T) {
            case 0:
                long j7 = bVar.f3041a;
                h0 h0Var = new h0((i0) this.V, (h8.c) obj3, 0);
                h0Var.U = j7;
                c8.a0 a0Var = c8.a0.f1343a;
                h0Var.o(a0Var);
                return a0Var;
            default:
                long j9 = bVar.f3041a;
                h0 h0Var2 = new h0((m6) this.V, (h8.c) obj3, 1);
                h0Var2.U = j9;
                c8.a0 a0Var2 = c8.a0.f1343a;
                h0Var2.o(a0Var2);
                return a0Var2;
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        float intBitsToFloat;
        int i10 = this.T;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj2 = this.V;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                long j7 = this.U;
                i0 i0Var = (i0) obj2;
                i0Var.f4180j0 = Float.intBitsToFloat((int) (j7 >> 32));
                i0Var.f4181k0 = Float.intBitsToFloat((int) (j7 & 4294967295L));
                return a0Var;
            default:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                long j9 = this.U;
                m6 m6Var = (m6) obj2;
                if (m6Var.f4299a0 == f1.n1.P) {
                    intBitsToFloat = Float.intBitsToFloat((int) (j9 & 4294967295L));
                } else if (m6Var.X) {
                    intBitsToFloat = m6Var.V.h() - Float.intBitsToFloat((int) (j9 >> 32));
                } else {
                    intBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32));
                }
                m6Var.f4303e0.i(intBitsToFloat - m6Var.f4302d0.h());
                return a0Var;
        }
    }
}
