package d2;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j1 implements v3.n0 {

    /* renamed from: a, reason: collision with root package name */
    public static final j1 f2698a = new Object();

    @Override // v3.n0
    public final v3.o0 c(v3.p0 p0Var, List list, long j7) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            v3.c1 e = ((v3.m0) list.get(i12)).e(j7);
            i10 = Math.max(i10, e.P);
            i11 = Math.max(i11, e.Q);
            arrayList.add(e);
        }
        return p0Var.x0(i10, i11, d8.w.P, new a8.h(2, arrayList));
    }
}
