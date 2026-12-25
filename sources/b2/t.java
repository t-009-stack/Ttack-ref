package b2;

import d2.v1;
import s1.q0;
import x3.w0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final f f753a;

    /* renamed from: b, reason: collision with root package name */
    public final q0 f754b;

    /* renamed from: c, reason: collision with root package name */
    public final v1 f755c;

    public t(f fVar, q0 q0Var, v1 v1Var) {
        this.f753a = fVar;
        this.f754b = q0Var;
        this.f755c = v1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (s8.j.b(this.f753a, tVar.f753a) && s8.j.b(this.f754b, tVar.f754b) && s8.j.b(this.f755c, tVar.f755c)) {
            return true;
        }
        return false;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new u(this.f753a, this.f754b, this.f755c);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        u uVar = (u) qVar;
        if (uVar.f9666c0) {
            uVar.f756d0.h();
            uVar.f756d0.k(uVar);
        }
        f fVar = this.f753a;
        uVar.f756d0 = fVar;
        if (uVar.f9666c0) {
            if (fVar.f728a != null) {
                i1.b.c("Expected textInputModifierNode to be null");
            }
            fVar.f728a = uVar;
        }
        uVar.f757e0 = this.f754b;
        uVar.f758f0 = this.f755c;
    }

    public final int hashCode() {
        return this.f755c.hashCode() + ((this.f754b.hashCode() + (this.f753a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.f753a + ", legacyTextFieldState=" + this.f754b + ", textFieldSelectionManager=" + this.f755c + ')';
    }
}
