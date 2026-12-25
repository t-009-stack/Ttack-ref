package d1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f2589a;

    /* renamed from: b, reason: collision with root package name */
    public final f3.q0 f2590b;

    /* renamed from: c, reason: collision with root package name */
    public final f3.o0 f2591c;

    public t(float f10, f3.q0 q0Var, f3.o0 o0Var) {
        this.f2589a = f10;
        this.f2590b = q0Var;
        this.f2591c = o0Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof t) {
                t tVar = (t) obj;
                if (!u4.f.b(this.f2589a, tVar.f2589a) || !this.f2590b.equals(tVar.f2590b) || !s8.j.b(this.f2591c, tVar.f2591c)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new s(this.f2589a, this.f2590b, this.f2591c);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        s sVar = (s) qVar;
        float f10 = sVar.f2583g0;
        c3.c cVar = sVar.f2586j0;
        float f11 = this.f2589a;
        if (!u4.f.b(f10, f11)) {
            sVar.f2583g0 = f11;
            cVar.O0();
        }
        f3.q0 q0Var = sVar.f2584h0;
        f3.q0 q0Var2 = this.f2590b;
        if (!s8.j.b(q0Var, q0Var2)) {
            sVar.f2584h0 = q0Var2;
            cVar.O0();
        }
        f3.o0 o0Var = sVar.f2585i0;
        f3.o0 o0Var2 = this.f2591c;
        if (!s8.j.b(o0Var, o0Var2)) {
            sVar.f2585i0 = o0Var2;
            cVar.O0();
            x3.l.m(sVar);
        }
    }

    public final int hashCode() {
        return this.f2591c.hashCode() + ((this.f2590b.hashCode() + (Float.hashCode(this.f2589a) * 31)) * 31);
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) u4.f.c(this.f2589a)) + ", brush=" + this.f2590b + ", shape=" + this.f2591c + ')';
    }
}
