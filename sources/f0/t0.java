package f0;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface t0 {
    static t1 s(t0 t0Var, t0 t0Var2) {
        o1 m10;
        if (t0Var == null && t0Var2 == null) {
            return t1.R;
        }
        if (t0Var2 != null) {
            m10 = o1.p(t0Var2);
        } else {
            m10 = o1.m();
        }
        if (t0Var != null) {
            Iterator it = t0Var.e().iterator();
            while (it.hasNext()) {
                z(m10, t0Var2, t0Var, (g) it.next());
            }
        }
        return t1.g(m10);
    }

    static void z(o1 o1Var, t0 t0Var, t0 t0Var2, g gVar) {
        if (Objects.equals(gVar, e1.f3161r)) {
            q0.b bVar = (q0.b) t0Var2.i(gVar, null);
            q0.b bVar2 = (q0.b) t0Var.i(gVar, null);
            s0 f10 = t0Var2.f(gVar);
            if (bVar == null) {
                bVar = bVar2;
            } else if (bVar2 != null) {
                q0.a aVar = bVar2.f7632a;
                q0.c cVar = bVar2.f7633b;
                q0.a aVar2 = bVar.f7632a;
                if (aVar2 != null) {
                    aVar = aVar2;
                }
                q0.c cVar2 = bVar.f7633b;
                if (cVar2 != null) {
                    cVar = cVar2;
                }
                bVar = new q0.b(aVar, cVar);
            }
            o1Var.q(gVar, f10, bVar);
            return;
        }
        o1Var.q(gVar, t0Var2.f(gVar), t0Var2.b(gVar));
    }

    boolean a(g gVar);

    Object b(g gVar);

    Set c(g gVar);

    Object d(g gVar, s0 s0Var);

    Set e();

    s0 f(g gVar);

    void h(e0.h hVar);

    Object i(g gVar, Object obj);
}
