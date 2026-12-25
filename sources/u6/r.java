package u6;

import d2.s1;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r implements r6.v {
    public final s1 P;
    public final r6.h Q;
    public final t6.h R;
    public final ArrayList S;

    public r(s1 s1Var, r6.h hVar, t6.h hVar2, c cVar, ArrayList arrayList) {
        this.P = s1Var;
        this.Q = hVar;
        this.R = hVar2;
        this.S = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x018c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00b0  */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.LinkedHashMap a(r6.l r27, y6.a r28, java.lang.Class r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u6.r.a(r6.l, y6.a, java.lang.Class, boolean):java.util.LinkedHashMap");
    }

    public final boolean b(Field field, boolean z3) {
        List list;
        Class<?> type = field.getType();
        t6.h hVar = this.R;
        hVar.getClass();
        if (!t6.h.b(type)) {
            hVar.a(z3);
            if ((136 & field.getModifiers()) == 0 && !field.isSynthetic() && !t6.h.b(field.getType())) {
                if (z3) {
                    list = hVar.P;
                } else {
                    list = hVar.Q;
                }
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        throw a1.a.k(it);
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // r6.v
    public final r6.u create(r6.l lVar, y6.a aVar) {
        Class cls = aVar.f9927a;
        if (!Object.class.isAssignableFrom(cls)) {
            return null;
        }
        t6.d.e(this.S);
        if (w6.c.f9196a.C(cls)) {
            return new q(cls, a(lVar, aVar, cls, true));
        }
        return new p(this.P.t(aVar), a(lVar, aVar, cls, false));
    }
}
