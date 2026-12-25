package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ i0 V;
    public final /* synthetic */ e3.b W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(i0 i0Var, e3.b bVar, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = i0Var;
        this.W = bVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((f0) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((f0) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new f0(this.V, this.W, cVar, 0);
            default:
                return new f0(this.V, this.W, cVar, 1);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        int i10 = this.T;
        c8.a0 a0Var = c8.a0.f1343a;
        i0 i0Var = this.V;
        e3.b bVar = this.W;
        switch (i10) {
            case 0:
                k2.j1 j1Var = i0Var.f4182l0;
                i8.a aVar = i8.a.P;
                int i11 = this.U;
                if (i11 != 0) {
                    if (i11 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    i0Var.f4180j0 = Float.intBitsToFloat((int) (bVar.f3041a >> 32)) + i0Var.f4180j0;
                    float intBitsToFloat = Float.intBitsToFloat((int) (bVar.f3041a & 4294967295L)) + i0Var.f4181k0;
                    i0Var.f4181k0 = intBitsToFloat;
                    l lVar = i0Var.f4176f0;
                    float f10 = i0Var.f4180j0 - ((int) (((u4.j) j1Var.getValue()).f8673a >> 32));
                    float f11 = y7.f4466a;
                    float atan2 = ((float) Math.atan2(intBitsToFloat - ((int) (4294967295L & ((u4.j) j1Var.getValue()).f8673a)), f10)) - 1.5707964f;
                    if (atan2 < 0.0f) {
                        atan2 += 6.2831855f;
                    }
                    float f12 = atan2;
                    b1.y0 y0Var = i0Var.f4179i0;
                    this.U = 1;
                    lVar.f4274b.f9399a = Boolean.FALSE;
                    d1.k1 k1Var = lVar.f4278g;
                    d1.g1 g1Var = d1.g1.Q;
                    k kVar = new k(lVar, f12, false, y0Var, null);
                    k1Var.getClass();
                    Object f13 = d9.z.f(new com.oxprobabillity.hardtack.p6(g1Var, k1Var, kVar, (h8.c) null), this);
                    if (f13 != aVar) {
                        f13 = a0Var;
                    }
                    if (f13 == aVar) {
                        return aVar;
                    }
                }
                y7.s(i0Var.f4176f0, i0Var.f4180j0, i0Var.f4181k0, i0.R0(i0Var), ((u4.j) j1Var.getValue()).f8673a);
                return a0Var;
            default:
                i8.a aVar2 = i8.a.P;
                int i12 = this.U;
                if (i12 != 0) {
                    if (i12 == 1) {
                        za.b.H(obj);
                        return a0Var;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.b.H(obj);
                l lVar2 = i0Var.f4176f0;
                float intBitsToFloat2 = Float.intBitsToFloat((int) (bVar.f3041a >> 32));
                float intBitsToFloat3 = Float.intBitsToFloat((int) (4294967295L & bVar.f3041a));
                float R0 = i0.R0(i0Var);
                boolean z3 = i0Var.f4177g0;
                long j7 = ((u4.j) i0Var.f4182l0.getValue()).f8673a;
                b1.y0 y0Var2 = i0Var.f4179i0;
                this.U = 1;
                if (y7.p(lVar2, intBitsToFloat2, intBitsToFloat3, R0, z3, j7, y0Var2, this) == aVar2) {
                    return aVar2;
                }
                return a0Var;
        }
    }
}
