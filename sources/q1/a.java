package q1;

import d1.b1;
import h1.k;
import s8.j;
import x3.l;
import x3.w0;
import y2.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
final class a extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7637a;

    /* renamed from: b, reason: collision with root package name */
    public final k f7638b;

    /* renamed from: c, reason: collision with root package name */
    public final b1 f7639c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7640d;
    public final r8.a e;

    public a(boolean z3, k kVar, b1 b1Var, boolean z10, r8.a aVar) {
        this.f7637a = z3;
        this.f7638b = kVar;
        this.f7639c = b1Var;
        this.f7640d = z10;
        this.e = aVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f7637a != aVar.f7637a || !j.b(this.f7638b, aVar.f7638b) || !j.b(this.f7639c, aVar.f7639c) || this.f7640d != aVar.f7640d || this.e != aVar.e) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [q1.d, d1.f, y2.q] */
    @Override // x3.w0
    public final q g() {
        ?? fVar = new d1.f(this.f7638b, this.f7639c, false, this.f7640d, null, null, this.e);
        fVar.C0 = this.f7637a;
        return fVar;
    }

    @Override // x3.w0
    public final void h(q qVar) {
        d dVar = (d) qVar;
        boolean z3 = dVar.C0;
        boolean z10 = this.f7637a;
        if (z3 != z10) {
            dVar.C0 = z10;
            l.m(dVar);
        }
        dVar.c1(this.f7638b, this.f7639c, false, this.f7640d, null, null, this.e);
    }

    public final int hashCode() {
        int i10;
        int i11;
        int hashCode = Boolean.hashCode(this.f7637a) * 31;
        k kVar = this.f7638b;
        if (kVar != null) {
            i10 = kVar.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = (hashCode + i10) * 31;
        b1 b1Var = this.f7639c;
        if (b1Var != null) {
            i11 = b1Var.hashCode();
        } else {
            i11 = 0;
        }
        return this.e.hashCode() + a1.a.f(a1.a.f((i12 + i11) * 31, 31, false), 961, this.f7640d);
    }
}
