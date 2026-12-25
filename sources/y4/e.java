package y4;

import a1.g0;
import java.util.ArrayList;
import java.util.List;
import v3.c1;
import v3.m0;
import v3.n0;
import v3.o0;
import v3.p0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements n0 {

    /* renamed from: b, reason: collision with root package name */
    public static final e f9882b = new e(0);

    /* renamed from: c, reason: collision with root package name */
    public static final e f9883c = new e(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9884a;

    public /* synthetic */ e(int i10) {
        this.f9884a = i10;
    }

    @Override // v3.n0
    public final o0 c(p0 p0Var, List list, long j7) {
        switch (this.f9884a) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    c1 e = ((m0) list.get(i12)).e(j7);
                    i10 = Math.max(i10, e.P);
                    i11 = Math.max(i11, e.Q);
                    arrayList.add(e);
                }
                if (list.isEmpty()) {
                    i10 = u4.a.j(j7);
                    i11 = u4.a.i(j7);
                }
                return p0Var.x0(i10, i11, d8.w.P, new a1.z(2, arrayList));
            default:
                int size2 = list.size();
                d8.w wVar = d8.w.P;
                if (size2 != 0) {
                    if (size2 != 1) {
                        ArrayList arrayList2 = new ArrayList(list.size());
                        int size3 = list.size();
                        int i13 = 0;
                        int i14 = 0;
                        for (int i15 = 0; i15 < size3; i15++) {
                            c1 e10 = ((m0) list.get(i15)).e(j7);
                            i13 = Math.max(i13, e10.P);
                            i14 = Math.max(i14, e10.Q);
                            arrayList2.add(e10);
                        }
                        return p0Var.x0(i13, i14, wVar, new a1.z(3, arrayList2));
                    }
                    c1 e11 = ((m0) list.get(0)).e(j7);
                    return p0Var.x0(e11.P, e11.Q, wVar, new g0(e11, 6));
                }
                return p0Var.x0(0, 0, wVar, c.V);
        }
    }
}
