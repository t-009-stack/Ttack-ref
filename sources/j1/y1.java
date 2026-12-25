package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y1 implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final e2 f5089a;

    /* renamed from: b, reason: collision with root package name */
    public final e2 f5090b;

    public y1(e2 e2Var, e2 e2Var2) {
        this.f5089a = e2Var;
        this.f5090b = e2Var2;
    }

    @Override // j1.e2
    public final int a(u4.c cVar) {
        return Math.max(this.f5089a.a(cVar), this.f5090b.a(cVar));
    }

    @Override // j1.e2
    public final int b(u4.c cVar) {
        return Math.max(this.f5089a.b(cVar), this.f5090b.b(cVar));
    }

    @Override // j1.e2
    public final int c(u4.c cVar, u4.m mVar) {
        return Math.max(this.f5089a.c(cVar, mVar), this.f5090b.c(cVar, mVar));
    }

    @Override // j1.e2
    public final int d(u4.c cVar, u4.m mVar) {
        return Math.max(this.f5089a.d(cVar, mVar), this.f5090b.d(cVar, mVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) obj;
        if (s8.j.b(y1Var.f5089a, this.f5089a) && s8.j.b(y1Var.f5090b, this.f5090b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f5090b.hashCode() * 31) + this.f5089a.hashCode();
    }

    public final String toString() {
        return "(" + this.f5089a + " ∪ " + this.f5090b + ')';
    }
}
