package w2;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class z implements y {
    public final s2.a P = new AtomicInteger(0);

    public final boolean f(int i10) {
        if ((this.P.get() & i10) != 0) {
            return true;
        }
        return false;
    }

    public final void g(int i10) {
        s2.a aVar;
        int i11;
        do {
            aVar = this.P;
            i11 = aVar.get();
            if ((i11 & i10) != 0) {
                return;
            }
        } while (!aVar.compareAndSet(i11, i11 | i10));
    }
}
