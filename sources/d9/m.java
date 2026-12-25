package d9;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m extends e1 {
    public final /* synthetic */ int T;
    public final k U;

    public /* synthetic */ m(k kVar, int i10) {
        this.T = i10;
        this.U = kVar;
    }

    @Override // d9.e1
    public final boolean k() {
        switch (this.T) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // d9.e1
    public final void l(Throwable th) {
        switch (this.T) {
            case 0:
                i1 j7 = j();
                k kVar = this.U;
                Throwable p5 = kVar.p(j7);
                if (kVar.y()) {
                    i9.g gVar = (i9.g) kVar.S;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i9.g.W;
                    while (true) {
                        Object obj = atomicReferenceFieldUpdater.get(gVar);
                        i9.t tVar = i9.b.f4864c;
                        if (s8.j.b(obj, tVar)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(gVar, tVar, p5)) {
                                if (atomicReferenceFieldUpdater.get(gVar) != tVar) {
                                    break;
                                }
                            }
                            return;
                        } else {
                            if (obj instanceof Throwable) {
                                return;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, null)) {
                                if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                                    break;
                                }
                            }
                        }
                    }
                }
                kVar.t(p5);
                if (!kVar.y()) {
                    kVar.n();
                    return;
                }
                return;
            default:
                this.U.q(c8.a0.f1343a);
                return;
        }
    }
}
