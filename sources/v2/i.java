package v2;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import y0.h0;
import y0.o0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i implements g {
    public final r8.c P;
    public final h0 Q;
    public h0 R;

    public i(Map map, r8.c cVar) {
        h0 h0Var;
        this.P = cVar;
        if (map != null && !map.isEmpty()) {
            h0Var = new h0(map.size());
            for (Map.Entry entry : map.entrySet()) {
                h0Var.m(entry.getKey(), entry.getValue());
            }
        } else {
            h0Var = null;
        }
        this.Q = h0Var;
    }

    @Override // v2.g
    public final boolean c(Object obj) {
        return ((Boolean) this.P.g(obj)).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    @Override // v2.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map d() {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v2.i.d():java.util.Map");
    }

    @Override // v2.g
    public final Object e(String str) {
        List list;
        h0 h0Var = this.Q;
        if (h0Var != null) {
            list = (List) h0Var.k(str);
        } else {
            list = null;
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && h0Var != null) {
            List subList = list.subList(1, list.size());
            int f10 = h0Var.f(str);
            if (f10 < 0) {
                f10 = ~f10;
            }
            Object[] objArr = h0Var.f9572c;
            Object obj = objArr[f10];
            h0Var.f9571b[f10] = str;
            objArr[f10] = subList;
        }
        return list.get(0);
    }

    @Override // v2.g
    public final f f(String str, r8.a aVar) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!z.c.G(str.charAt(i10))) {
                h0 h0Var = this.R;
                if (h0Var == null) {
                    long[] jArr = o0.f9596a;
                    h0Var = new h0();
                    this.R = h0Var;
                }
                Object g5 = h0Var.g(str);
                if (g5 == null) {
                    g5 = new ArrayList();
                    h0Var.m(str, g5);
                }
                ((List) g5).add(aVar);
                return new h(h0Var, str, aVar);
            }
        }
        throw new IllegalArgumentException("Registered key is empty or blank");
    }
}
