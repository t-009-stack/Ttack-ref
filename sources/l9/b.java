package l9;

import c8.a0;
import d9.a2;
import h2.k1;
import i9.r;
import i9.t;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements d9.j, a2 {
    public final d9.k P;
    public final /* synthetic */ c Q;

    public b(c cVar, d9.k kVar) {
        this.Q = cVar;
        this.P = kVar;
    }

    @Override // d9.j
    public final void D(Object obj) {
        this.P.D(obj);
    }

    @Override // d9.a2
    public final void a(r rVar, int i10) {
        this.P.a(rVar, i10);
    }

    @Override // d9.j
    public final void d(Object obj, r8.f fVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f6252h;
        c cVar = this.Q;
        atomicReferenceFieldUpdater.set(cVar, null);
        k1 k1Var = new k1(11, cVar, this);
        d9.k kVar = this.P;
        kVar.C(a0.f1343a, kVar.R, new b2.k(13, k1Var));
    }

    @Override // h8.c
    public final h8.h h() {
        return this.P.T;
    }

    @Override // h8.c
    public final void q(Object obj) {
        this.P.q(obj);
    }

    @Override // d9.j
    public final boolean t(Throwable th) {
        return this.P.t(th);
    }

    @Override // d9.j
    public final t w(Object obj, r8.f fVar) {
        c cVar = this.Q;
        b2.k kVar = new b2.k(cVar, this);
        t G = this.P.G((a0) obj, kVar);
        if (G != null) {
            c.f6252h.set(cVar, null);
        }
        return G;
    }
}
