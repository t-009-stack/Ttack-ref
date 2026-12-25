package sb;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f8540a;

    /* renamed from: b, reason: collision with root package name */
    public final e[] f8541b;

    public e() {
        this.f8540a = null;
        this.f8541b = null;
    }

    public static e a(String str) {
        return new e("get", new b(str));
    }

    public static e[] b(e[] eVarArr, e[] eVarArr2) {
        e[] eVarArr3 = new e[eVarArr.length + eVarArr2.length];
        System.arraycopy(eVarArr, 0, eVarArr3, 0, eVarArr.length);
        System.arraycopy(eVarArr2, 0, eVarArr3, eVarArr.length, eVarArr2.length);
        return eVarArr3;
    }

    public static e c(Object obj) {
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            Object[] objArr = new Object[length];
            for (int i10 = 0; i10 < length; i10++) {
                objArr[i10] = Array.get(obj, i10);
            }
            return new e("literal", new b(objArr));
        }
        if (!(obj instanceof e)) {
            return new b(obj);
        }
        throw new RuntimeException("Can't convert an expression to a literal");
    }

    public static e d(b bVar, e eVar, l0.a... aVarArr) {
        return new e("match", b(b(new e[]{bVar}, l0.a.G(aVarArr)), new e[]{eVar}));
    }

    public static l0.a e(Object obj, Object obj2) {
        l0.a aVar = new l0.a(21, false);
        aVar.Q = obj;
        aVar.R = obj2;
        return aVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        String str = eVar.f8540a;
        String str2 = this.f8540a;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        return Arrays.deepEquals(this.f8541b, eVar.f8541b);
    }

    public Object[] f() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f8540a);
        e[] eVarArr = this.f8541b;
        if (eVarArr != null) {
            for (e eVar : eVarArr) {
                if (eVar instanceof b) {
                    arrayList.add(((b) eVar).g());
                } else {
                    arrayList.add(eVar.f());
                }
            }
        }
        return arrayList.toArray();
    }

    public int hashCode() {
        int i10;
        String str = this.f8540a;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        return Arrays.hashCode(this.f8541b) + (i10 * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[\"");
        sb2.append(this.f8540a);
        sb2.append("\"");
        e[] eVarArr = this.f8541b;
        if (eVarArr != null) {
            for (e eVar : eVarArr) {
                sb2.append(", ");
                sb2.append(eVar.toString());
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public e(String str, e... eVarArr) {
        this.f8540a = str;
        this.f8541b = eVarArr;
    }
}
