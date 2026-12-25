package r9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c0 implements m9.a {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f8013a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final o9.f f8014b = f2.g.l("kotlinx.serialization.json.JsonPrimitive", o9.c.f7117p, new o9.e[0]);

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        b0 b0Var = (b0) obj;
        s8.j.f("value", b0Var);
        f2.e.f(oVar);
        if (b0Var instanceof u) {
            oVar.s(v.f8037a, u.INSTANCE);
        } else {
            oVar.s(s.f8035a, (r) b0Var);
        }
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        l r02 = f2.e.i(bVar).r0();
        if (r02 instanceof b0) {
            return (b0) r02;
        }
        throw s9.i.b(-1, r02.toString(), "Unexpected JSON element, expected JsonPrimitive, had " + s8.u.a(r02.getClass()));
    }

    @Override // m9.a
    public final o9.e d() {
        return f8014b;
    }
}
