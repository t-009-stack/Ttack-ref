package d9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements i {

    /* renamed from: a, reason: collision with root package name */
    public final c[] f2956a;

    public d(c[] cVarArr) {
        this.f2956a = cVarArr;
    }

    @Override // d9.i
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (c cVar : this.f2956a) {
            l0 l0Var = cVar.U;
            if (l0Var != null) {
                l0Var.a();
            } else {
                s8.j.k("handle");
                throw null;
            }
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.f2956a + ']';
    }
}
