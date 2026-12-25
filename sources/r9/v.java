package r9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v implements m9.a {

    /* renamed from: a, reason: collision with root package name */
    public static final v f8037a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final o9.f f8038b = f2.g.l("kotlinx.serialization.json.JsonNull", o9.h.f7129h, new o9.e[0]);

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        s8.j.f("value", (u) obj);
        f2.e.f(oVar);
        oVar.p();
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        f2.e.i(bVar);
        if (!bVar.h()) {
            return u.INSTANCE;
        }
        throw new IllegalArgumentException("Expected 'null' literal");
    }

    @Override // m9.a
    public final o9.e d() {
        return f8038b;
    }
}
