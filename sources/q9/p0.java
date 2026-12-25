package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p0 implements m9.a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f7774a = z.c.H(c8.h.P, new f.c(this));

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        s8.j.f("value", obj);
        oVar.a(d()).w(d());
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e d10 = d();
        p9.a n9 = bVar.n(d10);
        int x10 = n9.x(d());
        if (x10 == -1) {
            n9.y(d10);
            return c8.a0.f1343a;
        }
        throw new IllegalArgumentException(s.y.c(x10, "Unexpected index "));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [c8.g, java.lang.Object] */
    @Override // m9.a
    public final o9.e d() {
        return (o9.e) this.f7774a.getValue();
    }
}
