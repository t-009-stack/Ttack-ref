package s2;

import java.util.Set;
import k2.a2;
import k2.b2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements a2 {
    public final Set P;
    public final m2.e Q = new m2.e(new b2[16]);

    public f(Set set) {
        this.P = set;
    }

    @Override // k2.a2
    public final void a() {
        m2.e eVar = this.Q;
        Object[] objArr = eVar.P;
        int i10 = eVar.R;
        for (int i11 = 0; i11 < i10; i11++) {
            a2 a2Var = ((b2) objArr[i11]).f5540a;
            this.P.remove(a2Var);
            a2Var.a();
        }
    }

    @Override // k2.a2
    public final void b() {
    }

    @Override // k2.a2
    public final void d() {
    }
}
