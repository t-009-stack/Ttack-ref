package h2;

import android.content.Context;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s3 extends y3.a {

    /* renamed from: a0, reason: collision with root package name */
    public final k2.j1 f4348a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f4349b0;

    public s3(Context context) {
        super(context);
        this.f4348a0 = k2.s.x(o0.f4308a);
    }

    @Override // y3.a
    public final void a(int i10, k2.r rVar) {
        int i11;
        boolean z3;
        rVar.d0(576708319);
        if (rVar.i(this)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        if ((i12 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            ((r8.e) this.f4348a0.getValue()).e(rVar, 0);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a9.v(this, i10, 24);
        }
    }

    @Override // y3.a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f4349b0;
    }
}
