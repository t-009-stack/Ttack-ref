package y7;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l1 extends j8.i implements r8.e {
    public /* synthetic */ Object T;
    public final /* synthetic */ List U;
    public final /* synthetic */ AtomicInteger V;
    public final /* synthetic */ x0 W;
    public final /* synthetic */ l9.i X;
    public final /* synthetic */ m1 Y;
    public final /* synthetic */ o1 Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ l9.c f10084a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ v0 f10085b0;

    /* renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ d2.h f10086c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(List list, AtomicInteger atomicInteger, x0 x0Var, l9.i iVar, m1 m1Var, o1 o1Var, l9.c cVar, v0 v0Var, d2.h hVar, h8.c cVar2) {
        super(2, cVar2);
        this.U = list;
        this.V = atomicInteger;
        this.W = x0Var;
        this.X = iVar;
        this.Y = m1Var;
        this.Z = o1Var;
        this.f10084a0 = cVar;
        this.f10085b0 = v0Var;
        this.f10086c0 = hVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        l1 l1Var = (l1) m((h8.c) obj2, (d9.x) obj);
        c8.a0 a0Var = c8.a0.f1343a;
        l1Var.o(a0Var);
        return a0Var;
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        l1 l1Var = new l1(this.U, this.V, this.W, this.X, this.Y, this.Z, this.f10084a0, this.f10085b0, this.f10086c0, cVar);
        l1Var.T = obj;
        return l1Var;
    }

    @Override // j8.a
    public final Object o(Object obj) {
        d9.x xVar = (d9.x) this.T;
        i8.a aVar = i8.a.P;
        za.b.H(obj);
        for (int i10 = 0; i10 < 5; i10++) {
            d9.z.r(xVar, null, null, new k1(this.U, this.V, this.W, this.X, this.Y, this.Z, this.f10084a0, this.f10085b0, this.f10086c0, null), 3);
        }
        return c8.a0.f1343a;
    }
}
