package f4;

import x3.w0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends w0 implements o {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3606a;

    /* renamed from: b, reason: collision with root package name */
    public final r8.c f3607b;

    public b(r8.c cVar, boolean z3) {
        this.f3606a = z3;
        this.f3607b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f3606a != bVar.f3606a || this.f3607b != bVar.f3607b) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // f4.o
    public final n f() {
        n nVar = new n();
        nVar.R = this.f3606a;
        this.f3607b.g(nVar);
        return nVar;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new e(this.f3606a, false, this.f3607b);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        e eVar = (e) qVar;
        eVar.f3613d0 = this.f3606a;
        eVar.f3615f0 = this.f3607b;
    }

    public final int hashCode() {
        return this.f3607b.hashCode() + (Boolean.hashCode(this.f3606a) * 31);
    }
}
