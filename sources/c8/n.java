package c8;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n implements g, Serializable {
    public static final AtomicReferenceFieldUpdater R = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "Q");
    public volatile r8.a P;
    public volatile Object Q;

    @Override // c8.g
    public final boolean a() {
        if (this.Q != x.f1344a) {
            return true;
        }
        return false;
    }

    @Override // c8.g
    public final Object getValue() {
        Object obj = this.Q;
        x xVar = x.f1344a;
        if (obj != xVar) {
            return obj;
        }
        r8.a aVar = this.P;
        if (aVar != null) {
            Object a10 = aVar.a();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = R;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, xVar, a10)) {
                if (atomicReferenceFieldUpdater.get(this) != xVar) {
                }
            }
            this.P = null;
            return a10;
        }
        return this.Q;
    }

    public final String toString() {
        if (a()) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
