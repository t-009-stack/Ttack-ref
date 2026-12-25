package m4;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f6598a;

    public y(x... xVarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (xVarArr.length <= 0) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                if (list.size() == 1) {
                    d8.t.W(list, arrayList);
                } else {
                    throw new IllegalArgumentException(e2.a.k(e2.a.m("'", str, "' must be unique. Actual [ ["), d8.o.n0(list, null, null, null, null, 63), ']').toString());
                }
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            this.f6598a = arrayList2;
            if (arrayList2.size() <= 0) {
                return;
            }
            arrayList2.get(0).getClass();
            throw new ClassCastException();
        }
        x xVar = xVarArr[0];
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof y) {
                if (!s8.j.b(this.f6598a, ((y) obj).f6598a)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f6598a.hashCode();
    }
}
