package r9;

import java.util.Map;
import q9.c1;
import q9.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z implements m9.a {

    /* renamed from: a, reason: collision with root package name */
    public static final z f8042a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final y f8043b = y.f8039b;

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        x xVar = (x) obj;
        s8.j.f("value", xVar);
        f2.e.f(oVar);
        c1 c1Var = c1.f7711a;
        n nVar = n.f8032a;
        new h0(c1.f7711a, n.f8032a).a(oVar, xVar);
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        f2.e.i(bVar);
        c1 c1Var = c1.f7711a;
        n nVar = n.f8032a;
        return new x((Map) new h0(c1.f7711a, n.f8032a).c(bVar));
    }

    @Override // m9.a
    public final o9.e d() {
        return f8043b;
    }
}
