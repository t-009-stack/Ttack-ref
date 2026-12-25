package k8;

import d8.e;
import java.io.Serializable;
import java.util.RandomAccess;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends e implements a, RandomAccess, Serializable {
    public final Enum[] P;

    public b(Enum[] enumArr) {
        j.f("entries", enumArr);
        this.P = enumArr;
    }

    @Override // d8.a
    public final int a() {
        return this.P.length;
    }

    @Override // d8.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        Enum r22;
        if (obj instanceof Enum) {
            Enum r32 = (Enum) obj;
            int ordinal = r32.ordinal();
            Enum[] enumArr = this.P;
            j.f("<this>", enumArr);
            if (ordinal >= 0 && ordinal < enumArr.length) {
                r22 = enumArr[ordinal];
            } else {
                r22 = null;
            }
            if (r22 == r32) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        Enum[] enumArr = this.P;
        int length = enumArr.length;
        if (i10 >= 0 && i10 < length) {
            return enumArr[i10];
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, length, "index: ", ", size: "));
    }

    @Override // d8.e, java.util.List
    public final int indexOf(Object obj) {
        Enum r32;
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r4 = (Enum) obj;
        int ordinal = r4.ordinal();
        Enum[] enumArr = this.P;
        j.f("<this>", enumArr);
        if (ordinal >= 0 && ordinal < enumArr.length) {
            r32 = enumArr[ordinal];
        } else {
            r32 = null;
        }
        if (r32 != r4) {
            return -1;
        }
        return ordinal;
    }

    @Override // d8.e, java.util.List
    public final int lastIndexOf(Object obj) {
        Enum r32;
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r4 = (Enum) obj;
        int ordinal = r4.ordinal();
        Enum[] enumArr = this.P;
        j.f("<this>", enumArr);
        if (ordinal >= 0 && ordinal < enumArr.length) {
            r32 = enumArr[ordinal];
        } else {
            r32 = null;
        }
        if (r32 != r4) {
            return -1;
        }
        return ordinal;
    }
}
