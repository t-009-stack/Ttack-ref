package z8;

import d8.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class j extends k {
    public static h I(Object obj, r8.c cVar) {
        if (obj == null) {
            return d.f10704a;
        }
        return new o8.h(1, new l(0, obj), cVar);
    }

    public static p J(h hVar, r8.c cVar) {
        s8.j.f("<this>", hVar);
        return new p(hVar, cVar);
    }

    public static g K(h hVar, List list) {
        return new g(new d8.n(0, new h[]{hVar, new d8.n(1, list)}), new v2.d(1), new v2.d(7));
    }

    public static h L(h hVar, int i10) {
        if (i10 >= 0) {
            if (i10 == 0) {
                return d.f10704a;
            }
            if (hVar instanceof c) {
                return ((c) hVar).a(i10);
            }
            return new b(hVar, i10, 1);
        }
        throw new IllegalArgumentException(e2.a.h(i10, "Requested element count ", " is less than zero.").toString());
    }

    public static List M(h hVar) {
        Iterator it = hVar.iterator();
        if (!it.hasNext()) {
            return v.P;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return z.c.J(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
