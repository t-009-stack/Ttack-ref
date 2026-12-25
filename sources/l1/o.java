package l1;

import java.util.ArrayList;
import java.util.List;
import k2.z0;
import v3.b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class o implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ z0 Q;
    public final /* synthetic */ ArrayList R;
    public final /* synthetic */ Object S;

    public /* synthetic */ o(z0 z0Var, ArrayList arrayList, List list, boolean z3, int i10) {
        this.P = i10;
        this.Q = z0Var;
        this.R = arrayList;
        this.S = list;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List, java.util.Collection, java.lang.Object] */
    @Override // r8.c
    public final Object g(Object obj) {
        b1 b1Var = (b1) obj;
        switch (this.P) {
            case 0:
                b1Var.P = true;
                ArrayList arrayList = this.R;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((q) arrayList.get(i10)).a(b1Var);
                }
                ?? r02 = this.S;
                int size2 = r02.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    ((q) r02.get(i11)).a(b1Var);
                }
                b1Var.P = false;
                this.Q.getValue();
                break;
            default:
                b1Var.P = true;
                ArrayList arrayList2 = this.R;
                int size3 = arrayList2.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    ((m1.o) arrayList2.get(i12)).a(b1Var);
                }
                ?? r03 = this.S;
                int size4 = r03.size();
                for (int i13 = 0; i13 < size4; i13++) {
                    ((m1.o) r03.get(i13)).a(b1Var);
                }
                b1Var.P = false;
                this.Q.getValue();
                break;
        }
        return c8.a0.f1343a;
    }
}
