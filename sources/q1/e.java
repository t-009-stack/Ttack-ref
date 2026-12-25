package q1;

import f4.j;
import h1.k;
import x3.l;
import x3.w0;
import y2.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
final class e extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7641a;

    /* renamed from: b, reason: collision with root package name */
    public final k f7642b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f7643c;

    /* renamed from: d, reason: collision with root package name */
    public final j f7644d;
    public final r8.c e;

    public e(boolean z3, k kVar, boolean z10, j jVar, r8.c cVar) {
        this.f7641a = z3;
        this.f7642b = kVar;
        this.f7643c = z10;
        this.f7644d = jVar;
        this.e = cVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (this.f7641a != eVar.f7641a || !s8.j.b(this.f7642b, eVar.f7642b) || this.f7643c != eVar.f7643c || !this.f7644d.equals(eVar.f7644d) || this.e != eVar.e) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // x3.w0
    public final q g() {
        return new f(this.f7641a, this.f7642b, this.f7643c, this.f7644d, this.e);
    }

    @Override // x3.w0
    public final void h(q qVar) {
        f fVar = (f) qVar;
        boolean z3 = fVar.C0;
        boolean z10 = this.f7641a;
        if (z3 != z10) {
            fVar.C0 = z10;
            l.m(fVar);
        }
        fVar.D0 = this.e;
        fVar.c1(this.f7642b, null, false, this.f7643c, null, this.f7644d, fVar.E0);
    }

    public final int hashCode() {
        int i10;
        int hashCode = Boolean.hashCode(this.f7641a) * 31;
        k kVar = this.f7642b;
        if (kVar != null) {
            i10 = kVar.hashCode();
        } else {
            i10 = 0;
        }
        return this.e.hashCode() + a1.a.c(this.f7644d.f3621a, a1.a.f(a1.a.f((hashCode + i10) * 961, 31, false), 31, this.f7643c), 31);
    }
}
