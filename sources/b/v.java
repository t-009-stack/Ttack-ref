package b;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v extends b6.d {

    /* renamed from: d, reason: collision with root package name */
    public final w f552d;
    public boolean e;

    public v(w wVar, x xVar) {
        boolean z3 = wVar.f554b;
        this.f829a = xVar;
        this.f830b = z3;
        this.f552d = wVar;
        this.e = true;
    }

    @Override // b6.d
    public final void a() {
        this.f552d.a();
    }

    @Override // b6.d
    public final void b() {
        this.f552d.b();
    }

    @Override // b6.d
    public final void c(b6.b bVar) {
        this.f552d.c(new a(bVar));
    }

    @Override // b6.d
    public final void d(b6.b bVar) {
        s8.j.f("event", bVar);
        this.f552d.d(new a(bVar));
    }

    public final void g(boolean z3) {
        boolean z10;
        this.e = z3;
        if (z3 && this.f552d.f554b) {
            z10 = true;
        } else {
            z10 = false;
        }
        f(z10);
    }
}
