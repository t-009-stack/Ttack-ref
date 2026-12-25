package n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
final class h1 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final o0 f6744a;

    public h1(o0 o0Var) {
        this.f6744a = o0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof h1) && s8.j.b(this.f6744a, ((h1) obj).f6744a)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [n1.i1, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f6748d0 = this.f6744a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        ((i1) qVar).f6748d0 = this.f6744a;
    }

    public final int hashCode() {
        return this.f6744a.hashCode();
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.f6744a + ')';
    }
}
