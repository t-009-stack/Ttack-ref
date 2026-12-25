package f0;

import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface c0 extends z.k, z.o1 {
    q6.a a();

    @Override // z.k
    default a0 b() {
        return o();
    }

    s1 c();

    void h(Collection collection);

    default boolean i() {
        if (b().f() == 0) {
            return true;
        }
        return false;
    }

    void j(ArrayList arrayList);

    default boolean l() {
        return true;
    }

    a0 o();

    z q();

    default u r() {
        return x.f3311a;
    }

    default void k() {
    }

    default void d(u uVar) {
    }

    default void e(boolean z3) {
    }

    default void n(boolean z3) {
    }
}
