package d9;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class e1 extends i9.j implements l0, y0 {
    public i1 S;

    @Override // d9.l0
    public final void a() {
        i1 j7 = j();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i1.P;
            Object obj = atomicReferenceFieldUpdater.get(j7);
            if (obj instanceof e1) {
                if (obj == this) {
                    n0 n0Var = z.f2979j;
                    while (!atomicReferenceFieldUpdater.compareAndSet(j7, obj, n0Var)) {
                        if (atomicReferenceFieldUpdater.get(j7) != obj) {
                            break;
                        }
                    }
                    return;
                }
                return;
            }
            if (!(obj instanceof y0) || ((y0) obj).d() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = i9.j.P;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (!(obj2 instanceof i9.o)) {
                    if (obj2 == this) {
                        return;
                    }
                    s8.j.d("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode", obj2);
                    i9.j jVar = (i9.j) obj2;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = i9.j.R;
                    i9.o oVar = (i9.o) atomicReferenceFieldUpdater3.get(jVar);
                    if (oVar == null) {
                        oVar = new i9.o(jVar);
                        atomicReferenceFieldUpdater3.set(jVar, oVar);
                    }
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj2, oVar)) {
                        if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                            break;
                        }
                    }
                    jVar.f();
                    return;
                }
                return;
            }
        }
    }

    @Override // d9.y0
    public final boolean c() {
        return true;
    }

    @Override // d9.y0
    public final k1 d() {
        return null;
    }

    public b1 getParent() {
        return j();
    }

    public final i1 j() {
        i1 i1Var = this.S;
        if (i1Var != null) {
            return i1Var;
        }
        s8.j.k("job");
        throw null;
    }

    public abstract boolean k();

    public abstract void l(Throwable th);

    @Override // i9.j
    public final String toString() {
        return getClass().getSimpleName() + '@' + z.k(this) + "[job@" + z.k(j()) + ']';
    }
}
