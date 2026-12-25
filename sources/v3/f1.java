package v3;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f1 extends x3.c0 {

    /* renamed from: b, reason: collision with root package name */
    public static final f1 f9022b = new x3.c0("Undefined intrinsics block and it is required");

    @Override // v3.n0
    public final o0 c(p0 p0Var, List list, long j7) {
        int size = list.size();
        d8.w wVar = d8.w.P;
        if (size != 0) {
            if (size != 1) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < size2; i12++) {
                    c1 e = ((m0) list.get(i12)).e(j7);
                    i10 = Math.max(e.P, i10);
                    i11 = Math.max(e.Q, i11);
                    arrayList.add(e);
                }
                return p0Var.x0(u4.b.g(j7, i10), u4.b.f(j7, i11), wVar, new a1.z(1, arrayList));
            }
            c1 e10 = ((m0) list.get(0)).e(j7);
            return p0Var.x0(u4.b.g(j7, e10.P), u4.b.f(j7, e10.Q), wVar, new a1.g0(e10, 4));
        }
        return p0Var.x0(u4.a.j(j7), u4.a.i(j7), wVar, d1.S);
    }
}
