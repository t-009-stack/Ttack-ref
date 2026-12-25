package y3;

import com.oxprobabillity.hardtack.MainActivity;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d1 extends a {

    /* renamed from: a0, reason: collision with root package name */
    public final k2.j1 f9687a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f9688b0;

    public d1(MainActivity mainActivity) {
        super(mainActivity);
        this.f9687a0 = k2.s.x(null);
    }

    @Override // y3.a
    public final void a(int i10, k2.r rVar) {
        int i11;
        boolean z3;
        rVar.d0(420213850);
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
            r8.e eVar = (r8.e) this.f9687a0.getValue();
            if (eVar == null) {
                rVar.c0(-1238823553);
            } else {
                rVar.c0(98585282);
                eVar.e(rVar, 0);
            }
            rVar.q(false);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a1.i(this, i10, 4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return d1.class.getName();
    }

    @Override // y3.a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f9688b0;
    }

    public final void setContent(r8.e eVar) {
        this.f9688b0 = true;
        this.f9687a0.setValue(eVar);
        if (isAttachedToWindow()) {
            c();
        }
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }
}
