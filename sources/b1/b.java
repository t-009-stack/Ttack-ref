package b1;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends j8.i implements r8.c {
    public n T;
    public s8.q U;
    public int V;
    public final /* synthetic */ d W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ h1 Y;
    public final /* synthetic */ long Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ r8.c f563a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, Object obj, h1 h1Var, long j7, r8.c cVar, h8.c cVar2) {
        super(1, cVar2);
        this.W = dVar;
        this.X = obj;
        this.Y = h1Var;
        this.Z = j7;
        this.f563a0 = cVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        long j7 = this.Z;
        r8.c cVar = this.f563a0;
        return new b(this.W, this.X, this.Y, j7, cVar, (h8.c) obj).o(c8.a0.f1343a);
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, s8.q] */
    @Override // j8.a
    public final Object o(Object obj) {
        n nVar;
        s8.q qVar;
        j jVar;
        h1 h1Var = this.Y;
        i8.a aVar = i8.a.P;
        int i10 = this.V;
        d dVar = this.W;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    qVar = this.U;
                    nVar = this.T;
                    za.b.H(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                za.b.H(obj);
                dVar.f569c.R = (s) dVar.f567a.f716a.g(this.X);
                dVar.e.setValue(h1Var.f611c);
                dVar.f570d.setValue(Boolean.TRUE);
                n nVar2 = dVar.f569c;
                n nVar3 = new n(nVar2.P, nVar2.Q.getValue(), e.j(nVar2.R), nVar2.S, Long.MIN_VALUE, nVar2.U);
                ?? obj2 = new Object();
                long j7 = this.Z;
                a aVar2 = new a(dVar, nVar3, this.f563a0, (Object) obj2, 0);
                this.T = nVar3;
                this.U = obj2;
                this.V = 1;
                if (e.d(nVar3, h1Var, j7, aVar2, this) == aVar) {
                    return aVar;
                }
                nVar = nVar3;
                qVar = obj2;
            }
            if (qVar.P) {
                jVar = j.P;
            } else {
                jVar = j.Q;
            }
            d.b(dVar);
            return new k(nVar, jVar);
        } catch (CancellationException e) {
            d.b(dVar);
            throw e;
        }
    }
}
