package q9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final o9.e[] f7778a = new o9.e[0];

    /* renamed from: b, reason: collision with root package name */
    public static final m9.a[] f7779b = new m9.a[0];

    public static final a0 a(String str, m9.a aVar) {
        return new a0(str, new b0(aVar));
    }

    public static final Set b(o9.e eVar) {
        s8.j.f("<this>", eVar);
        if (eVar instanceof k) {
            return ((k) eVar).g();
        }
        HashSet hashSet = new HashSet(eVar.d());
        int d10 = eVar.d();
        for (int i10 = 0; i10 < d10; i10++) {
            hashSet.add(eVar.e(i10));
        }
        return hashSet;
    }

    public static final o9.e[] c(List list) {
        o9.e[] eVarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        if (list != null && (eVarArr = (o9.e[]) list.toArray(new o9.e[0])) != null) {
            return eVarArr;
        }
        return f7778a;
    }

    public static final v d(String str, Enum[] enumArr) {
        s8.j.f("values", enumArr);
        return new v(str, enumArr);
    }

    public static final int e(o9.e eVar, o9.e[] eVarArr) {
        boolean z3;
        boolean z10;
        int i10;
        s8.j.f("typeParams", eVarArr);
        int hashCode = (eVar.b().hashCode() * 31) + Arrays.hashCode(eVarArr);
        int d10 = eVar.d();
        int i11 = 1;
        while (true) {
            int i12 = 0;
            if (d10 > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                break;
            }
            int i13 = d10 - 1;
            int i14 = i11 * 31;
            String b10 = eVar.j(eVar.d() - d10).b();
            if (b10 != null) {
                i12 = b10.hashCode();
            }
            i11 = i14 + i12;
            d10 = i13;
        }
        int d11 = eVar.d();
        int i15 = 1;
        while (true) {
            if (d11 > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                int i16 = d11 - 1;
                int i17 = i15 * 31;
                f2.h c10 = eVar.j(eVar.d() - d11).c();
                if (c10 != null) {
                    i10 = c10.hashCode();
                } else {
                    i10 = 0;
                }
                i15 = i17 + i10;
                d11 = i16;
            } else {
                return (((hashCode * 31) + i11) * 31) + i15;
            }
        }
    }

    public static final void f(int i10, int i11, o9.e eVar) {
        String str;
        s8.j.f("descriptor", eVar);
        ArrayList arrayList = new ArrayList();
        int i12 = (~i10) & i11;
        for (int i13 = 0; i13 < 32; i13++) {
            if ((i12 & 1) != 0) {
                arrayList.add(eVar.e(i13));
            }
            i12 >>>= 1;
        }
        String b10 = eVar.b();
        s8.j.f("serialName", b10);
        if (arrayList.size() == 1) {
            str = "Field '" + ((String) arrayList.get(0)) + "' is required for type with serial name '" + b10 + "', but it was missing";
        } else {
            str = "Fields " + arrayList + " are required for type with serial name '" + b10 + "', but they were missing";
        }
        throw new m9.b(str, null, arrayList, b10);
    }

    public static final String g(o9.e eVar) {
        return d8.o.n0(f2.e.T(0, eVar.d()), ", ", eVar.b() + '(', ")", new l1.h(1, eVar), 24);
    }
}
