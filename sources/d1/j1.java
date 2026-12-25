package d1;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j1 extends j8.i implements r8.e {
    public l9.a T;
    public Object U;
    public Object V;
    public k1 W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ g1 Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ k1 f2525a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ j8.i f2526b0;

    /* renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ Object f2527c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j1(g1 g1Var, k1 k1Var, r8.e eVar, Object obj, h8.c cVar) {
        super(2, cVar);
        this.Z = g1Var;
        this.f2525a0 = k1Var;
        this.f2526b0 = (j8.i) eVar;
        this.f2527c0 = obj;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((j1) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [j8.i, r8.e] */
    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        j1 j1Var = new j1(this.Z, this.f2525a0, this.f2526b0, this.f2527c0, cVar);
        j1Var.Y = obj;
        return j1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1, types: [r8.e] */
    /* JADX WARN: Type inference failed for: r6v2, types: [l9.a] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // j8.a
    public final Object o(Object obj) {
        i1 i1Var;
        k1 k1Var;
        l9.c cVar;
        Object obj2;
        ?? r62;
        k1 k1Var2;
        Throwable th;
        i1 i1Var2;
        l9.a aVar;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        i8.a aVar2 = i8.a.P;
        ?? r12 = this.X;
        try {
            try {
                if (r12 != 0) {
                    if (r12 != 1) {
                        if (r12 == 2) {
                            k1Var2 = (k1) this.U;
                            aVar = this.T;
                            i1Var2 = (i1) this.Y;
                            try {
                                za.b.H(obj);
                                atomicReference2 = k1Var2.f2539a;
                                while (!atomicReference2.compareAndSet(i1Var2, null) && atomicReference2.get() == i1Var2) {
                                }
                                ((l9.c) aVar).f(null);
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                atomicReference = k1Var2.f2539a;
                                while (!atomicReference.compareAndSet(i1Var2, null)) {
                                }
                                throw th;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    k1 k1Var3 = this.W;
                    obj2 = this.V;
                    r8.e eVar = (r8.e) this.U;
                    ?? r63 = this.T;
                    i1 i1Var3 = (i1) this.Y;
                    za.b.H(obj);
                    r62 = eVar;
                    cVar = r63;
                    k1Var = k1Var3;
                    i1Var = i1Var3;
                } else {
                    za.b.H(obj);
                    h8.f C = ((d9.x) this.Y).i().C(d9.u.Q);
                    s8.j.c(C);
                    i1Var = new i1(this.Z, (d9.b1) C);
                    k1Var = this.f2525a0;
                    k1.a(k1Var, i1Var);
                    cVar = k1Var.f2540b;
                    this.Y = i1Var;
                    this.T = cVar;
                    j8.i iVar = this.f2526b0;
                    this.U = iVar;
                    Object obj3 = this.f2527c0;
                    this.V = obj3;
                    this.W = k1Var;
                    this.X = 1;
                    if (cVar.d(this) != aVar2) {
                        obj2 = obj3;
                        r62 = iVar;
                    }
                    return aVar2;
                }
                this.Y = i1Var;
                this.T = cVar;
                this.U = k1Var;
                this.V = null;
                this.W = null;
                this.X = 2;
                Object e = r62.e(obj2, this);
                if (e != aVar2) {
                    k1Var2 = k1Var;
                    obj = e;
                    i1Var2 = i1Var;
                    aVar = cVar;
                    atomicReference2 = k1Var2.f2539a;
                    while (!atomicReference2.compareAndSet(i1Var2, null)) {
                    }
                    ((l9.c) aVar).f(null);
                    return obj;
                }
                return aVar2;
            } catch (Throwable th3) {
                k1Var2 = k1Var;
                th = th3;
                i1Var2 = i1Var;
                atomicReference = k1Var2.f2539a;
                while (!atomicReference.compareAndSet(i1Var2, null) && atomicReference.get() == i1Var2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            ((l9.c) r12).f(null);
            throw th4;
        }
    }
}
