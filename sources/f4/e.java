package f4;

import x3.v1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends y2.q implements v1 {

    /* renamed from: d0, reason: collision with root package name */
    public boolean f3613d0;

    /* renamed from: e0, reason: collision with root package name */
    public final boolean f3614e0;

    /* renamed from: f0, reason: collision with root package name */
    public r8.c f3615f0;

    public e(boolean z3, boolean z10, r8.c cVar) {
        this.f3613d0 = z3;
        this.f3614e0 = z10;
        this.f3615f0 = cVar;
    }

    @Override // x3.v1
    public final void D(a0 a0Var) {
        this.f3615f0.g(a0Var);
    }

    @Override // x3.v1
    public final boolean h0() {
        return this.f3614e0;
    }

    @Override // x3.v1
    public final boolean j0() {
        return this.f3613d0;
    }
}
