package r9;

import j1.g2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n implements m9.a {

    /* renamed from: a, reason: collision with root package name */
    public static final n f8032a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final o9.f f8033b;

    /* JADX WARN: Type inference failed for: r0v0, types: [r9.n, java.lang.Object] */
    static {
        o9.e[] eVarArr = new o9.e[0];
        g2 g2Var = new g2(13);
        s8.j.f("serialName", "kotlinx.serialization.json.JsonElement");
        if (!a9.n.h0("kotlinx.serialization.json.JsonElement")) {
            o9.i iVar = o9.i.f7130h;
            o9.b bVar = o9.b.f7108h;
            if (!bVar.equals(iVar)) {
                o9.a aVar = new o9.a("kotlinx.serialization.json.JsonElement");
                g2Var.g(aVar);
                f8033b = new o9.f("kotlinx.serialization.json.JsonElement", bVar, aVar.f7104b.size(), d8.l.p0(eVarArr), aVar);
                return;
            }
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        throw new IllegalArgumentException("Blank serial names are prohibited");
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        l lVar = (l) obj;
        s8.j.f("value", lVar);
        f2.e.f(oVar);
        if (lVar instanceof b0) {
            oVar.s(c0.f8013a, lVar);
        } else if (lVar instanceof x) {
            oVar.s(z.f8042a, lVar);
        } else {
            if (lVar instanceof e) {
                oVar.s(g.f8018a, lVar);
                return;
            }
            throw new RuntimeException();
        }
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        return f2.e.i(bVar).r0();
    }

    @Override // m9.a
    public final o9.e d() {
        return f8033b;
    }
}
