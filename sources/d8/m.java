package d8;

import java.util.RandomAccess;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m extends e implements RandomAccess {
    public final /* synthetic */ int[] P;

    public m(int[] iArr) {
        this.P = iArr;
    }

    @Override // d8.a
    public final int a() {
        return this.P.length;
    }

    @Override // d8.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        return l.N(((Number) obj).intValue(), this.P);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        return Integer.valueOf(this.P[i10]);
    }

    @Override // d8.e, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Number) obj).intValue();
        int[] iArr = this.P;
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (intValue == iArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    @Override // d8.a, java.util.Collection
    public final boolean isEmpty() {
        if (this.P.length == 0) {
            return true;
        }
        return false;
    }

    @Override // d8.e, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Number) obj).intValue();
        int[] iArr = this.P;
        s8.j.f("<this>", iArr);
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i10 = length - 1;
                if (intValue == iArr[length]) {
                    return length;
                }
                if (i10 < 0) {
                    break;
                }
                length = i10;
            }
        }
        return -1;
    }
}
