package d9;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l1 extends h8.a implements b1 {
    public static final l1 Q = new h8.a(u.Q);

    @Override // d9.b1
    public final boolean c() {
        return true;
    }

    @Override // d9.b1
    public final l0 m(r8.c cVar) {
        return m1.P;
    }

    @Override // d9.b1
    public final Object o(h8.c cVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // d9.b1
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // d9.b1
    public final l0 u(boolean z3, boolean z10, r8.c cVar) {
        return m1.P;
    }

    @Override // d9.b1
    public final CancellationException v() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // d9.b1
    public final n y(i1 i1Var) {
        return m1.P;
    }

    @Override // d9.b1
    public final void e(CancellationException cancellationException) {
    }
}
