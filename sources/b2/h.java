package b2;

import d2.v1;
import i4.o0;
import n4.b0;
import s1.q0;
import x3.w0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final b0 f732a;

    /* renamed from: b, reason: collision with root package name */
    public final n4.v f733b;

    /* renamed from: c, reason: collision with root package name */
    public final q0 f734c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f735d;
    public final n4.p e;

    /* renamed from: f, reason: collision with root package name */
    public final v1 f736f;

    /* renamed from: g, reason: collision with root package name */
    public final n4.j f737g;

    /* renamed from: h, reason: collision with root package name */
    public final d3.v f738h;

    public h(b0 b0Var, n4.v vVar, q0 q0Var, boolean z3, n4.p pVar, v1 v1Var, n4.j jVar, d3.v vVar2) {
        this.f732a = b0Var;
        this.f733b = vVar;
        this.f734c = q0Var;
        this.f735d = z3;
        this.e = pVar;
        this.f736f = v1Var;
        this.f737g = jVar;
        this.f738h = vVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof h) {
                h hVar = (h) obj;
                if (!this.f732a.equals(hVar.f732a) || !s8.j.b(this.f733b, hVar.f733b) || !this.f734c.equals(hVar.f734c) || this.f735d != hVar.f735d || !s8.j.b(this.e, hVar.e) || !this.f736f.equals(hVar.f736f) || !s8.j.b(this.f737g, hVar.f737g) || !s8.j.b(this.f738h, hVar.f738h)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [b2.l, y2.q, x3.k] */
    @Override // x3.w0
    public final y2.q g() {
        ?? kVar = new x3.k();
        kVar.f739f0 = this.f732a;
        kVar.f740g0 = this.f733b;
        kVar.f741h0 = this.f734c;
        kVar.f742i0 = this.f735d;
        kVar.f743j0 = this.e;
        v1 v1Var = this.f736f;
        kVar.f744k0 = v1Var;
        kVar.f745l0 = this.f737g;
        kVar.f746m0 = this.f738h;
        v1Var.f2767f = new i(kVar, 4);
        return kVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        l lVar = (l) qVar;
        boolean z3 = lVar.f742i0;
        n4.j jVar = lVar.f745l0;
        v1 v1Var = lVar.f744k0;
        lVar.f739f0 = this.f732a;
        n4.v vVar = this.f733b;
        lVar.f740g0 = vVar;
        lVar.f741h0 = this.f734c;
        boolean z10 = this.f735d;
        lVar.f742i0 = z10;
        lVar.f743j0 = this.e;
        v1 v1Var2 = this.f736f;
        lVar.f744k0 = v1Var2;
        n4.j jVar2 = this.f737g;
        lVar.f745l0 = jVar2;
        lVar.f746m0 = this.f738h;
        if (z10 != z3 || z10 != z3 || !s8.j.b(jVar2, jVar) || !o0.c(vVar.f6872b)) {
            x3.l.m(lVar);
        }
        if (!v1Var2.equals(v1Var)) {
            v1Var2.f2767f = new i(lVar, 0);
        }
    }

    public final int hashCode() {
        return this.f738h.hashCode() + ((this.f737g.hashCode() + ((this.f736f.hashCode() + ((this.e.hashCode() + a1.a.f(a1.a.f(a1.a.f((this.f734c.hashCode() + ((this.f733b.hashCode() + (this.f732a.hashCode() * 31)) * 31)) * 31, 31, false), 31, this.f735d), 31, false)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CoreTextFieldSemanticsModifier(transformedText=" + this.f732a + ", value=" + this.f733b + ", state=" + this.f734c + ", readOnly=false, enabled=" + this.f735d + ", isPassword=false, offsetMapping=" + this.e + ", manager=" + this.f736f + ", imeOptions=" + this.f737g + ", focusRequester=" + this.f738h + ')';
    }
}
