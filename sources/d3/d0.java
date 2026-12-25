package d3;

import java.util.Comparator;
import x3.f0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d0 implements Comparator {
    public static final d0 P = new Object();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object[], java.lang.Object] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        c0 c0Var = (c0) obj;
        c0 c0Var2 = (c0) obj2;
        int i10 = 0;
        if (d.r(c0Var) && d.r(c0Var2)) {
            f0 v10 = x3.l.v(c0Var);
            f0 v11 = x3.l.v(c0Var2);
            if (!s8.j.b(v10, v11)) {
                f0[] f0VarArr = new f0[16];
                int i11 = 0;
                while (v10 != null) {
                    int i12 = i11 + 1;
                    if (f0VarArr.length < i12) {
                        int length = f0VarArr.length;
                        ?? r4 = new Object[Math.max(i12, length * 2)];
                        System.arraycopy(f0VarArr, 0, r4, 0, length);
                        f0VarArr = r4;
                    }
                    if (i11 != 0) {
                        System.arraycopy(f0VarArr, 0, f0VarArr, 0 + 1, i11 + 0);
                    }
                    f0VarArr[0] = v10;
                    i11++;
                    v10 = v10.u();
                }
                f0[] f0VarArr2 = new f0[16];
                int i13 = 0;
                while (v11 != null) {
                    int i14 = i13 + 1;
                    if (f0VarArr2.length < i14) {
                        int length2 = f0VarArr2.length;
                        ?? r42 = new Object[Math.max(i14, length2 * 2)];
                        System.arraycopy(f0VarArr2, 0, r42, 0, length2);
                        f0VarArr2 = r42;
                    }
                    if (i13 != 0) {
                        System.arraycopy(f0VarArr2, 0, f0VarArr2, 0 + 1, i13 + 0);
                    }
                    f0VarArr2[0] = v11;
                    i13++;
                    v11 = v11.u();
                }
                int min = Math.min(i11 - 1, i13 - 1);
                if (min >= 0) {
                    while (s8.j.b(f0VarArr[i10], f0VarArr2[i10])) {
                        if (i10 != min) {
                            i10++;
                        }
                    }
                    return s8.j.g(f0VarArr[i10].v(), f0VarArr2[i10].v());
                }
                throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
            }
        } else {
            if (d.r(c0Var)) {
                return -1;
            }
            if (d.r(c0Var2)) {
                return 1;
            }
        }
        return 0;
    }
}
