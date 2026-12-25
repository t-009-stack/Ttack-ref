package f0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k2 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f3223a;

    public k2() {
        this.f3223a = new ArrayList();
    }

    public static void b(ArrayList arrayList, int i10, int[] iArr, int i11) {
        if (i11 >= iArr.length) {
            arrayList.add((int[]) iArr.clone());
            return;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = 0;
            while (true) {
                if (i13 < i11) {
                    if (i12 == iArr[i13]) {
                        break;
                    } else {
                        i13++;
                    }
                } else {
                    iArr[i11] = i12;
                    b(arrayList, i10, iArr, i11 + 1);
                    break;
                }
            }
        }
    }

    public final void a(o2 o2Var) {
        this.f3223a.add(o2Var);
    }

    public final List c(List list) {
        j2 j2Var;
        j2 j2Var2;
        boolean z3;
        j2 j2Var3;
        if (list.isEmpty()) {
            return new ArrayList();
        }
        int size = list.size();
        ArrayList arrayList = this.f3223a;
        if (size == arrayList.size()) {
            int size2 = arrayList.size();
            ArrayList arrayList2 = new ArrayList();
            boolean z10 = false;
            b(arrayList2, size2, new int[size2], 0);
            o2[] o2VarArr = new o2[list.size()];
            int size3 = arrayList2.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    break;
                }
                Object obj = arrayList2.get(i10);
                i10++;
                int[] iArr = (int[]) obj;
                boolean z11 = true;
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    if (iArr[i11] < list.size()) {
                        o2 o2Var = (o2) arrayList.get(i11);
                        o2 o2Var2 = (o2) list.get(iArr[i11]);
                        o2Var.getClass();
                        s8.j.f("other", o2Var2);
                        if (o2Var2.f3259b.P > o2Var.f3259b.P || o2Var2.f3258a != o2Var.f3258a || ((j2Var = o2Var.f3260c) != (j2Var2 = j2.Q) && (j2Var3 = o2Var2.f3260c) != j2Var2 && j2Var3 != j2Var)) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        z11 &= z3;
                        if (!z11) {
                            break;
                        }
                        o2VarArr[iArr[i11]] = (o2) arrayList.get(i11);
                    }
                }
                if (z11) {
                    z10 = true;
                    break;
                }
            }
            if (z10) {
                return Arrays.asList(o2VarArr);
            }
            return null;
        }
        return null;
    }

    public k2(o2... o2VarArr) {
        ArrayList arrayList = new ArrayList();
        this.f3223a = arrayList;
        Collections.addAll(arrayList, o2VarArr);
    }
}
