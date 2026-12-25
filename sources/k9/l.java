package k9;

import d9.t;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l extends t {
    public static final l R = new t();

    @Override // d9.t
    public final void I(h8.h hVar, Runnable runnable) {
        e.S.R.e(runnable, true, false);
    }

    @Override // d9.t
    public final void J(h8.h hVar, Runnable runnable) {
        e.S.R.e(runnable, true, true);
    }

    @Override // d9.t
    public final t L(int i10) {
        i9.b.a(i10);
        if (i10 >= k.f5882d) {
            return this;
        }
        return super.L(i10);
    }

    @Override // d9.t
    public final String toString() {
        return "Dispatchers.IO";
    }
}
