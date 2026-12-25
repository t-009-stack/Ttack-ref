package n1;

import f1.n1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final q f6757a;

    /* renamed from: b, reason: collision with root package name */
    public final f1.a f6758b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f6759c;

    /* renamed from: d, reason: collision with root package name */
    public final n1 f6760d;

    public l(q qVar, f1.a aVar, boolean z3, n1 n1Var) {
        this.f6757a = qVar;
        this.f6758b = aVar;
        this.f6759c = z3;
        this.f6760d = n1Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof l) {
                l lVar = (l) obj;
                if (!s8.j.b(this.f6757a, lVar.f6757a) || !s8.j.b(this.f6758b, lVar.f6758b) || this.f6759c != lVar.f6759c || this.f6760d != lVar.f6760d) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [n1.p, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f6774d0 = this.f6757a;
        qVar.f6775e0 = this.f6758b;
        qVar.f6776f0 = this.f6759c;
        qVar.f6777g0 = this.f6760d;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        p pVar = (p) qVar;
        pVar.f6774d0 = this.f6757a;
        pVar.f6775e0 = this.f6758b;
        pVar.f6776f0 = this.f6759c;
        pVar.f6777g0 = this.f6760d;
    }

    public final int hashCode() {
        return this.f6760d.hashCode() + a1.a.f((this.f6758b.hashCode() + (this.f6757a.hashCode() * 31)) * 31, 31, this.f6759c);
    }
}
