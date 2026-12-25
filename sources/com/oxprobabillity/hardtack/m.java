package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class m implements r8.e {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ r8.e Q;

    public /* synthetic */ m(int i10, r8.e eVar) {
        this.Q = eVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        v2.g gVar;
        switch (this.P) {
            case 0:
                ((Integer) obj2).getClass();
                p.a(this.Q, (k2.r) obj, k2.s.G(1));
                return c8.a0.f1343a;
            default:
                v2.b bVar = (v2.b) obj;
                List list = (List) this.Q.e(bVar, obj2);
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj3 = list.get(i10);
                    if (obj3 != null && (gVar = bVar.Q) != null && !gVar.c(obj3)) {
                        throw new IllegalArgumentException(("item at index " + i10 + " can't be saved: " + obj3).toString());
                    }
                }
                if (!list.isEmpty()) {
                    return new ArrayList(list);
                }
                return null;
        }
    }

    public /* synthetic */ m(r8.e eVar) {
        this.Q = eVar;
    }
}
