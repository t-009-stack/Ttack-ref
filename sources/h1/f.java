package h1;

import c8.a0;
import java.util.ArrayList;
import k2.z0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements g9.g {
    public final /* synthetic */ int P;
    public final /* synthetic */ ArrayList Q;
    public final /* synthetic */ z0 R;

    public /* synthetic */ f(ArrayList arrayList, z0 z0Var, int i10) {
        this.P = i10;
        this.Q = arrayList;
        this.R = z0Var;
    }

    @Override // g9.g
    public final Object k(Object obj, h8.c cVar) {
        switch (this.P) {
            case 0:
                j jVar = (j) obj;
                boolean z3 = jVar instanceof d;
                ArrayList arrayList = this.Q;
                if (z3) {
                    arrayList.add(jVar);
                } else if (jVar instanceof e) {
                    arrayList.remove(((e) jVar).f4038a);
                }
                this.R.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                return a0.f1343a;
            default:
                j jVar2 = (j) obj;
                boolean z10 = jVar2 instanceof m;
                ArrayList arrayList2 = this.Q;
                if (z10) {
                    arrayList2.add(jVar2);
                } else if (jVar2 instanceof n) {
                    arrayList2.remove(((n) jVar2).f4043a);
                } else if (jVar2 instanceof l) {
                    arrayList2.remove(((l) jVar2).f4041a);
                }
                this.R.setValue(Boolean.valueOf(!arrayList2.isEmpty()));
                return a0.f1343a;
        }
    }
}
