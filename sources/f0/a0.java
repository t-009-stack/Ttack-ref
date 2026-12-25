package f0;

import android.graphics.Rect;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface a0 {
    androidx.lifecycle.z c();

    Set d();

    int e();

    int f();

    String g();

    String h();

    default void i(b1.e2 e2Var) {
        s8.j.f("<set-?>", e2Var);
        d8.h0.f2929b = e2Var;
    }

    void j(n nVar);

    int k(int i10);

    Object l();

    com.oxprobabillity.hardtack.i1 n();

    List o(int i10);

    Rect p();

    Set q();

    Set r();

    void s(Executor executor, s.i iVar);

    default a0 m() {
        return this;
    }
}
