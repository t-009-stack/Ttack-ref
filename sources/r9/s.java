package r9;

import d8.h0;
import q9.l1;
import q9.w0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s implements m9.a {

    /* renamed from: a, reason: collision with root package name */
    public static final s f8035a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final w0 f8036b = f2.g.d("kotlinx.serialization.json.JsonLiteral");

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        Boolean bool;
        r rVar = (r) obj;
        s8.j.f("value", rVar);
        String str = rVar.Q;
        f2.e.f(oVar);
        if (rVar.P) {
            oVar.u(str);
            return;
        }
        Long U = a9.u.U(str);
        if (U != null) {
            oVar.n(U.longValue());
            return;
        }
        c8.v I = h0.I(str);
        if (I != null) {
            oVar.j(l1.f7757b).n(I.P);
            return;
        }
        Double G = a9.t.G(str);
        if (G != null) {
            oVar.f(G.doubleValue());
            return;
        }
        if (str.equals("true")) {
            bool = Boolean.TRUE;
        } else if (str.equals("false")) {
            bool = Boolean.FALSE;
        } else {
            bool = null;
        }
        if (bool != null) {
            oVar.b(bool.booleanValue());
        } else {
            oVar.u(str);
        }
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        l r02 = f2.e.i(bVar).r0();
        if (r02 instanceof r) {
            return (r) r02;
        }
        throw s9.i.b(-1, r02.toString(), "Unexpected JSON element, expected JsonLiteral, had " + s8.u.a(r02.getClass()));
    }

    @Override // m9.a
    public final o9.e d() {
        return f8036b;
    }
}
