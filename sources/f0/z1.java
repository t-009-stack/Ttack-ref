package f0;

import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface z1 extends t0 {
    @Override // f0.t0
    default boolean a(g gVar) {
        return r().a(gVar);
    }

    @Override // f0.t0
    default Object b(g gVar) {
        return r().b(gVar);
    }

    @Override // f0.t0
    default Set c(g gVar) {
        return r().c(gVar);
    }

    @Override // f0.t0
    default Object d(g gVar, s0 s0Var) {
        return r().d(gVar, s0Var);
    }

    @Override // f0.t0
    default Set e() {
        return r().e();
    }

    @Override // f0.t0
    default s0 f(g gVar) {
        return r().f(gVar);
    }

    @Override // f0.t0
    default void h(e0.h hVar) {
        r().h(hVar);
    }

    @Override // f0.t0
    default Object i(g gVar, Object obj) {
        return r().i(gVar, obj);
    }

    t0 r();
}
