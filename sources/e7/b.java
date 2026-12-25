package e7;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements Cloneable {
    public int P;
    public int Q;
    public int R;
    public int[] S;

    public b(int i10, int i11) {
        if (i10 >= 1 && i11 >= 1) {
            this.P = i10;
            this.Q = i11;
            int i12 = (i10 + 31) / 32;
            this.R = i12;
            this.S = new int[i12 * i11];
            return;
        }
        throw new IllegalArgumentException("Both dimensions must be greater than 0");
    }

    public final void a(int i10, int i11) {
        int i12 = (i10 / 32) + (i11 * this.R);
        int[] iArr = this.S;
        iArr[i12] = (1 << (i10 & 31)) ^ iArr[i12];
    }

    public final boolean b(int i10, int i11) {
        int i12 = i11 * this.R;
        if (((this.S[(i10 / 32) + i12] >>> (i10 & 31)) & 1) != 0) {
            return true;
        }
        return false;
    }

    public final int[] c() {
        int length = this.S.length - 1;
        while (length >= 0 && this.S[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i10 = this.R;
        int i11 = length / i10;
        int i12 = (length % i10) * 32;
        int i13 = this.S[length];
        int i14 = 31;
        while ((i13 >>> i14) == 0) {
            i14--;
        }
        return new int[]{i12 + i14, i11};
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [e7.b, java.lang.Object] */
    public final Object clone() {
        int i10 = this.P;
        int i11 = this.Q;
        int i12 = this.R;
        int[] iArr = (int[]) this.S.clone();
        ?? obj = new Object();
        obj.P = i10;
        obj.Q = i11;
        obj.R = i12;
        obj.S = iArr;
        return obj;
    }

    public final a d(a aVar, int i10) {
        int i11 = aVar.Q;
        int i12 = this.P;
        if (i11 < i12) {
            aVar = new a(i12);
        } else {
            int length = aVar.P.length;
            for (int i13 = 0; i13 < length; i13++) {
                aVar.P[i13] = 0;
            }
        }
        int i14 = i10 * this.R;
        for (int i15 = 0; i15 < this.R; i15++) {
            aVar.P[(i15 * 32) / 32] = this.S[i14 + i15];
        }
        return aVar;
    }

    public final int[] e() {
        int[] iArr;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            iArr = this.S;
            if (i11 >= iArr.length || iArr[i11] != 0) {
                break;
            }
            i11++;
        }
        if (i11 == iArr.length) {
            return null;
        }
        int i12 = this.R;
        int i13 = i11 / i12;
        int i14 = (i11 % i12) * 32;
        while ((iArr[i11] << (31 - i10)) == 0) {
            i10++;
        }
        return new int[]{i14 + i10, i13};
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.P != bVar.P || this.Q != bVar.Q || this.R != bVar.R || !Arrays.equals(this.S, bVar.S)) {
            return false;
        }
        return true;
    }

    public final void f() {
        a aVar = new a(this.P);
        a aVar2 = new a(this.P);
        int i10 = (this.Q + 1) / 2;
        for (int i11 = 0; i11 < i10; i11++) {
            aVar = d(aVar, i11);
            int i12 = (this.Q - 1) - i11;
            aVar2 = d(aVar2, i12);
            aVar.i();
            aVar2.i();
            int[] iArr = aVar2.P;
            int[] iArr2 = this.S;
            int i13 = this.R;
            System.arraycopy(iArr, 0, iArr2, i11 * i13, i13);
            int[] iArr3 = aVar.P;
            int[] iArr4 = this.S;
            int i14 = this.R;
            System.arraycopy(iArr3, 0, iArr4, i12 * i14, i14);
        }
    }

    public final void g() {
        int i10 = this.Q;
        int i11 = this.P;
        int i12 = (i10 + 31) / 32;
        int[] iArr = new int[i12 * i11];
        for (int i13 = 0; i13 < this.Q; i13++) {
            for (int i14 = 0; i14 < this.P; i14++) {
                if (((this.S[(i14 / 32) + (this.R * i13)] >>> (i14 & 31)) & 1) != 0) {
                    int i15 = (i13 / 32) + (((i11 - 1) - i14) * i12);
                    iArr[i15] = iArr[i15] | (1 << (i13 & 31));
                }
            }
        }
        this.P = i10;
        this.Q = i11;
        this.R = i12;
        this.S = iArr;
    }

    public final void h(int i10, int i11) {
        int i12 = (i10 / 32) + (i11 * this.R);
        int[] iArr = this.S;
        iArr[i12] = (1 << (i10 & 31)) | iArr[i12];
    }

    public final int hashCode() {
        int i10 = this.P;
        return Arrays.hashCode(this.S) + (((((((i10 * 31) + i10) * 31) + this.Q) * 31) + this.R) * 31);
    }

    public final void i(int i10, int i11, int i12, int i13) {
        if (i11 >= 0 && i10 >= 0) {
            if (i13 >= 1 && i12 >= 1) {
                int i14 = i12 + i10;
                int i15 = i13 + i11;
                if (i15 <= this.Q && i14 <= this.P) {
                    while (i11 < i15) {
                        int i16 = this.R * i11;
                        for (int i17 = i10; i17 < i14; i17++) {
                            int[] iArr = this.S;
                            int i18 = (i17 / 32) + i16;
                            iArr[i18] = iArr[i18] | (1 << (i17 & 31));
                        }
                        i11++;
                    }
                    return;
                }
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        throw new IllegalArgumentException("Left and top must be nonnegative");
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder((this.P + 1) * this.Q);
        for (int i10 = 0; i10 < this.Q; i10++) {
            for (int i11 = 0; i11 < this.P; i11++) {
                if (b(i11, i10)) {
                    str = "X ";
                } else {
                    str = "  ";
                }
                sb2.append(str);
            }
            sb2.append("\n");
        }
        return sb2.toString();
    }
}
