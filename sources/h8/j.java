package h8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j implements c, j8.d {
    public static final AtomicReferenceFieldUpdater Q = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "result");
    public final c P;
    private volatile Object result;

    public j(c cVar) {
        i8.a aVar = i8.a.P;
        this.P = cVar;
        this.result = aVar;
    }

    @Override // j8.d
    public final j8.d f() {
        c cVar = this.P;
        if (cVar instanceof j8.d) {
            return (j8.d) cVar;
        }
        return null;
    }

    @Override // h8.c
    public final h h() {
        return this.P.h();
    }

    @Override // h8.c
    public final void q(Object obj) {
        while (true) {
            Object obj2 = this.result;
            i8.a aVar = i8.a.Q;
            if (obj2 == aVar) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Q;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != aVar) {
                        break;
                    }
                }
                return;
            }
            i8.a aVar2 = i8.a.P;
            if (obj2 == aVar2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = Q;
                i8.a aVar3 = i8.a.R;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, aVar2, aVar3)) {
                    if (atomicReferenceFieldUpdater2.get(this) != aVar2) {
                        break;
                    }
                }
                this.P.q(obj);
                return;
            }
            throw new IllegalStateException("Already resumed");
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.P;
    }
}
