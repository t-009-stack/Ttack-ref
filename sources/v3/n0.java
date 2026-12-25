package v3;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface n0 {
    default int a(p pVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new i((m0) list.get(i11), q.Q, r.Q, 0));
        }
        return c(new t(pVar, pVar.getLayoutDirection()), arrayList, u4.b.b(i10, 0, 13)).a();
    }

    o0 c(p0 p0Var, List list, long j7);

    default int g(p pVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new i((m0) list.get(i11), q.P, r.P, 0));
        }
        return c(new t(pVar, pVar.getLayoutDirection()), arrayList, u4.b.b(0, i10, 7)).b();
    }

    default int h(p pVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new i((m0) list.get(i11), q.Q, r.P, 0));
        }
        return c(new t(pVar, pVar.getLayoutDirection()), arrayList, u4.b.b(0, i10, 7)).b();
    }

    default int i(p pVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new i((m0) list.get(i11), q.P, r.Q, 0));
        }
        return c(new t(pVar, pVar.getLayoutDirection()), arrayList, u4.b.b(i10, 0, 13)).a();
    }
}
