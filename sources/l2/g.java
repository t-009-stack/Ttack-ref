package l2;

import java.util.List;
import k2.j2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends j0 {

    /* renamed from: c, reason: collision with root package name */
    public static final g f6130c = new j0(0, 2, 1);

    @Override // l2.j0
    public final void a(dc.a aVar, k2.c cVar, j2 j2Var, s2.j jVar, k0 k0Var) {
        int i10 = ((s2.e) aVar.e(0)).f8472a;
        List list = (List) aVar.e(1);
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            int i12 = i10 + i11;
            cVar.b(i12, obj);
            cVar.g(i12, obj);
        }
    }
}
