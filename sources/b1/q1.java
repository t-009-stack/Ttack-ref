package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q1 extends j8.i implements r8.e {
    public final /* synthetic */ int T = 0;
    public int U;
    public float V;
    public /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(s1 s1Var, h8.c cVar) {
        super(2, cVar);
        this.X = s1Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((q1) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((q1) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                q1 q1Var = new q1((s1) this.X, cVar);
                q1Var.W = obj;
                return q1Var;
            default:
                return new q1((g2.g) this.W, this.V, (m) this.X, cVar);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        float m10;
        d9.x xVar;
        switch (this.T) {
            case 0:
                i8.a aVar = i8.a.P;
                int i10 = this.U;
                if (i10 != 0) {
                    if (i10 == 1) {
                        m10 = this.V;
                        xVar = (d9.x) this.W;
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    d9.x xVar2 = (d9.x) this.W;
                    m10 = e.m(xVar2.i());
                    xVar = xVar2;
                }
                while (d9.z.p(xVar)) {
                    p1 p1Var = new p1((s1) this.X, m10, 0);
                    this.W = xVar;
                    this.V = m10;
                    this.U = 1;
                    h8.h hVar = this.Q;
                    s8.j.c(hVar);
                    if (k2.s.t(hVar).a(p1Var, this) == aVar) {
                        return aVar;
                    }
                }
                return c8.a0.f1343a;
            default:
                i8.a aVar2 = i8.a.P;
                int i11 = this.U;
                if (i11 != 0) {
                    if (i11 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    d dVar = (d) ((g2.g) this.W).f3803c;
                    Float f10 = new Float(this.V);
                    m mVar = (m) this.X;
                    this.U = 1;
                    if (d.c(dVar, f10, mVar, null, this, 12) == aVar2) {
                        return aVar2;
                    }
                }
                return c8.a0.f1343a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(g2.g gVar, float f10, m mVar, h8.c cVar) {
        super(2, cVar);
        this.W = gVar;
        this.V = f10;
        this.X = mVar;
    }
}
