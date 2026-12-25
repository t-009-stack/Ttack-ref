package u9;

import com.oxprobabillity.hardtack.i1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k implements Iterable, t8.a {
    public final String[] P;

    public k(String[] strArr) {
        this.P = strArr;
    }

    public final String a(String str) {
        s8.j.f("name", str);
        String[] strArr = this.P;
        int length = strArr.length - 2;
        int Q = f2.h.Q(length, 0, -2);
        if (Q <= length) {
            while (!str.equalsIgnoreCase(strArr[length])) {
                if (length != Q) {
                    length -= 2;
                } else {
                    return null;
                }
            }
            return strArr[length + 1];
        }
        return null;
    }

    public final String b(int i10) {
        return this.P[i10 * 2];
    }

    public final i1 c() {
        i1 i1Var = new i1(4);
        ArrayList arrayList = i1Var.P;
        s8.j.f("<this>", arrayList);
        String[] strArr = this.P;
        s8.j.f("elements", strArr);
        arrayList.addAll(d8.l.M(strArr));
        return i1Var;
    }

    public final String d(int i10) {
        return this.P[(i10 * 2) + 1];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            if (Arrays.equals(this.P, ((k) obj).P)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.P);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        c8.j[] jVarArr = new c8.j[size];
        for (int i10 = 0; i10 < size; i10++) {
            jVarArr[i10] = new c8.j(b(i10), d(i10));
        }
        return s8.j.i(jVarArr);
    }

    public final int size() {
        return this.P.length / 2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            String b10 = b(i10);
            String d10 = d(i10);
            sb2.append(b10);
            sb2.append(": ");
            if (v9.b.p(b10)) {
                d10 = "██";
            }
            sb2.append(d10);
            sb2.append("\n");
        }
        String sb3 = sb2.toString();
        s8.j.e("StringBuilder().apply(builderAction).toString()", sb3);
        return sb3;
    }
}
