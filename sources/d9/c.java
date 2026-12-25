package d9;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends e1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater W = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_disposer$volatile");
    public final k T;
    public l0 U;
    public final /* synthetic */ e V;
    private volatile /* synthetic */ Object _disposer$volatile;

    public c(e eVar, k kVar) {
        this.V = eVar;
        this.T = kVar;
    }

    @Override // d9.e1
    public final boolean k() {
        return false;
    }

    @Override // d9.e1
    public final void l(Throwable th) {
        k kVar = this.T;
        if (th != null) {
            kVar.getClass();
            i9.t G = kVar.G(new r(th, false), null);
            if (G != null) {
                kVar.D(G);
                d dVar = (d) W.get(this);
                if (dVar != null) {
                    dVar.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = e.f2957b;
        e eVar = this.V;
        if (atomicIntegerFieldUpdater.decrementAndGet(eVar) == 0) {
            c0[] c0VarArr = eVar.f2958a;
            ArrayList arrayList = new ArrayList(c0VarArr.length);
            for (c0 c0Var : c0VarArr) {
                arrayList.add(c0Var.g());
            }
            kVar.q(arrayList);
        }
    }
}
