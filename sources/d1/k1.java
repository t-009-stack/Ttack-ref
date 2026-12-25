package d1;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k1 {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f2539a = new AtomicReference(null);

    /* renamed from: b, reason: collision with root package name */
    public final l9.c f2540b = new l9.c();

    public static final void a(k1 k1Var, i1 i1Var) {
        AtomicReference atomicReference = k1Var.f2539a;
        while (true) {
            i1 i1Var2 = (i1) atomicReference.get();
            if (i1Var2 != null && i1Var.f2516a.compareTo(i1Var2.f2516a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            while (!atomicReference.compareAndSet(i1Var2, i1Var)) {
                if (atomicReference.get() != i1Var2) {
                    break;
                }
            }
            if (i1Var2 != null) {
                i1Var2.f2517b.e(new i1.c("Mutation interrupted", 0));
                return;
            }
            return;
        }
    }
}
