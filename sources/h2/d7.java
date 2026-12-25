package h2;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d7 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final h1.k f4113a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4114b;

    /* renamed from: c, reason: collision with root package name */
    public final b1.y0 f4115c;

    public d7(h1.k kVar, boolean z3, b1.y0 y0Var) {
        this.f4113a = kVar;
        this.f4114b = z3;
        this.f4115c = y0Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof d7) {
                d7 d7Var = (d7) obj;
                if (!s8.j.b(this.f4113a, d7Var.f4113a) || this.f4114b != d7Var.f4114b || !this.f4115c.equals(d7Var.f4115c)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [h2.f7, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f4129d0 = this.f4113a;
        qVar.f4130e0 = this.f4114b;
        qVar.f4131f0 = this.f4115c;
        qVar.f4135j0 = Float.NaN;
        qVar.f4136k0 = Float.NaN;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        f7 f7Var = (f7) qVar;
        f7Var.f4129d0 = this.f4113a;
        boolean z3 = f7Var.f4130e0;
        boolean z10 = this.f4114b;
        if (z3 != z10) {
            x3.l.l(f7Var);
        }
        f7Var.f4130e0 = z10;
        f7Var.f4131f0 = this.f4115c;
        if (f7Var.f4134i0 == null && !Float.isNaN(f7Var.f4136k0)) {
            f7Var.f4134i0 = b1.e.a(f7Var.f4136k0);
        }
        if (f7Var.f4133h0 == null && !Float.isNaN(f7Var.f4135j0)) {
            f7Var.f4133h0 = b1.e.a(f7Var.f4135j0);
        }
    }

    public final int hashCode() {
        return this.f4115c.hashCode() + a1.a.f(this.f4113a.hashCode() * 31, 31, this.f4114b);
    }

    public final String toString() {
        return "ThumbElement(interactionSource=" + this.f4113a + ", checked=" + this.f4114b + ", animationSpec=" + this.f4115c + ')';
    }
}
