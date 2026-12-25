package o1;

import f1.v1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y extends j8.i implements r8.e {
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ a0 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ float X;
    public final /* synthetic */ b1.m Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(a0 a0Var, int i10, float f10, b1.m mVar, h8.c cVar) {
        super(2, cVar);
        this.V = a0Var;
        this.W = i10;
        this.X = f10;
        this.Y = mVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((y) m((h8.c) obj2, (v1) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        y yVar = new y(this.V, this.W, this.X, this.Y, cVar);
        yVar.U = obj;
        return yVar;
    }

    @Override // j8.a
    public final Object o(Object obj) {
        boolean z3;
        int i10;
        i8.a aVar = i8.a.P;
        int i11 = this.T;
        c8.a0 a0Var = c8.a0.f1343a;
        int i12 = 1;
        if (i11 != 0) {
            if (i11 == 1) {
                za.b.H(obj);
                return a0Var;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        za.b.H(obj);
        v1 v1Var = (v1) this.U;
        a0 a0Var2 = this.V;
        l1.t tVar = new l1.t(v1Var, a0Var2, i12);
        this.T = 1;
        float f10 = d0.f6972a;
        int i13 = this.W;
        a0Var2.f6961s.i(a0Var2.k(new Integer(i13).intValue()));
        if (i13 > a0Var2.e) {
            z3 = true;
        } else {
            z3 = false;
        }
        int e = (tVar.e() - a0Var2.e) + 1;
        int i14 = 3;
        if (((z3 && i13 > tVar.e()) || (!z3 && i13 < a0Var2.e)) && Math.abs(i13 - a0Var2.e) >= 3) {
            if (z3) {
                i10 = i13 - e;
                int i15 = a0Var2.e;
                if (i10 < i15) {
                    i10 = i15;
                }
            } else {
                int i16 = e + i13;
                i10 = a0Var2.e;
                if (i16 <= i10) {
                    i10 = i16;
                }
            }
            tVar.f(i10);
        }
        Object e10 = b1.e.e(tVar.b(i13) + this.X, this.Y, new n1.x(i14, new Object(), tVar), this, 4);
        if (e10 != aVar) {
            e10 = a0Var;
        }
        if (e10 == aVar) {
            return aVar;
        }
        return a0Var;
    }
}
