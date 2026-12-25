package f4;

import x3.w0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends w0 implements o {

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f3610a;

    public c(r8.c cVar) {
        this.f3610a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        if (this.f3610a == ((c) obj).f3610a) {
            return true;
        }
        return false;
    }

    @Override // f4.o
    public final n f() {
        n nVar = new n();
        nVar.R = false;
        nVar.S = true;
        this.f3610a.g(nVar);
        return nVar;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new e(false, true, this.f3610a);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        ((e) qVar).f3615f0 = this.f3610a;
    }

    public final int hashCode() {
        return this.f3610a.hashCode();
    }
}
