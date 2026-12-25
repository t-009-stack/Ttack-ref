package f1;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h extends j8.i implements r8.e {
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ i V;
    public final /* synthetic */ e3 W;
    public final /* synthetic */ d X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, e3 e3Var, d dVar, long j7, h8.c cVar) {
        super(2, cVar);
        this.V = iVar;
        this.W = e3Var;
        this.X = dVar;
        this.Y = j7;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((h) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        h hVar = new h(this.V, this.W, this.X, this.Y, cVar);
        hVar.U = obj;
        return hVar;
    }

    @Override // j8.a
    public final Object o(Object obj) {
        i iVar = this.V;
        a aVar = iVar.f3372i0;
        i8.a aVar2 = i8.a.P;
        int i10 = this.T;
        try {
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        za.b.H(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    za.b.H(obj);
                    d9.b1 l10 = d9.z.l(((d9.x) this.U).i());
                    iVar.f3375l0 = true;
                    q2 q2Var = iVar.f3368e0;
                    d1.g1 g1Var = d1.g1.P;
                    d2.r1 r1Var = new d2.r1(this.W, iVar, this.X, this.Y, l10, null);
                    this.T = 1;
                    if (q2Var.f(g1Var, r1Var, this) == aVar2) {
                        return aVar2;
                    }
                }
                aVar.b();
                iVar.f3375l0 = false;
                aVar.a(null);
                iVar.f3373j0 = false;
                return c8.a0.f1343a;
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable th) {
            iVar.f3375l0 = false;
            aVar.a(null);
            iVar.f3373j0 = false;
            throw th;
        }
    }
}
