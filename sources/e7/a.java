package e7;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements Cloneable {
    public static final int[] R = new int[0];
    public int[] P;
    public int Q;

    public a() {
        this.Q = 0;
        this.P = R;
    }

    public final void a(boolean z3) {
        c(this.Q + 1);
        if (z3) {
            int[] iArr = this.P;
            int i10 = this.Q;
            int i11 = i10 / 32;
            iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
        }
        this.Q++;
    }

    public final void b(int i10, int i11) {
        if (i11 >= 0 && i11 <= 32) {
            int i12 = this.Q;
            c(i12 + i11);
            for (int i13 = i11 - 1; i13 >= 0; i13--) {
                if (((1 << i13) & i10) != 0) {
                    int[] iArr = this.P;
                    int i14 = i12 / 32;
                    iArr[i14] = iArr[i14] | (1 << (i12 & 31));
                }
                i12++;
            }
            this.Q = i12;
            return;
        }
        throw new IllegalArgumentException("Num bits must be between 0 and 32");
    }

    public final void c(int i10) {
        if (i10 > this.P.length * 32) {
            int[] iArr = new int[(((int) Math.ceil(i10 / 0.75f)) + 31) / 32];
            int[] iArr2 = this.P;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            this.P = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, e7.a] */
    public final Object clone() {
        int[] iArr = (int[]) this.P.clone();
        int i10 = this.Q;
        ?? obj = new Object();
        obj.P = iArr;
        obj.Q = i10;
        return obj;
    }

    public final boolean d(int i10) {
        if ((this.P[i10 / 32] & (1 << (i10 & 31))) != 0) {
            return true;
        }
        return false;
    }

    public final int e(int i10) {
        int i11 = this.Q;
        if (i10 >= i11) {
            return i11;
        }
        int i12 = i10 / 32;
        int i13 = (-(1 << (i10 & 31))) & this.P[i12];
        while (i13 == 0) {
            i12++;
            int[] iArr = this.P;
            if (i12 == iArr.length) {
                return this.Q;
            }
            i13 = iArr[i12];
        }
        return Math.min(Integer.numberOfTrailingZeros(i13) + (i12 * 32), this.Q);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.Q != aVar.Q || !Arrays.equals(this.P, aVar.P)) {
            return false;
        }
        return true;
    }

    public final int f(int i10) {
        int i11 = this.Q;
        if (i10 >= i11) {
            return i11;
        }
        int i12 = i10 / 32;
        int i13 = (-(1 << (i10 & 31))) & (~this.P[i12]);
        while (i13 == 0) {
            i12++;
            int[] iArr = this.P;
            if (i12 == iArr.length) {
                return this.Q;
            }
            i13 = ~iArr[i12];
        }
        return Math.min(Integer.numberOfTrailingZeros(i13) + (i12 * 32), this.Q);
    }

    public final int g() {
        return (this.Q + 7) / 8;
    }

    public final boolean h(int i10, int i11) {
        int i12;
        if (i11 >= i10 && i10 >= 0 && i11 <= this.Q) {
            if (i11 != i10) {
                int i13 = i11 - 1;
                int i14 = i10 / 32;
                int i15 = i13 / 32;
                for (int i16 = i14; i16 <= i15; i16++) {
                    int i17 = 31;
                    if (i16 > i14) {
                        i12 = 0;
                    } else {
                        i12 = i10 & 31;
                    }
                    if (i16 >= i15) {
                        i17 = 31 & i13;
                    }
                    if ((((2 << i17) - (1 << i12)) & this.P[i16]) != 0) {
                        return false;
                    }
                }
            }
            return true;
        }
        throw new IllegalArgumentException();
    }

    public final int hashCode() {
        return Arrays.hashCode(this.P) + (this.Q * 31);
    }

    public final void i() {
        int[] iArr = new int[this.P.length];
        int i10 = (this.Q - 1) / 32;
        int i11 = i10 + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            iArr[i10 - i12] = Integer.reverse(this.P[i12]);
        }
        int i13 = this.Q;
        int i14 = i11 * 32;
        if (i13 != i14) {
            int i15 = i14 - i13;
            int i16 = iArr[0] >>> i15;
            for (int i17 = 1; i17 < i11; i17++) {
                int i18 = iArr[i17];
                iArr[i17 - 1] = i16 | (i18 << (32 - i15));
                i16 = i18 >>> i15;
            }
            iArr[i10] = i16;
        }
        this.P = iArr;
    }

    public final void j(int i10) {
        int[] iArr = this.P;
        int i11 = i10 / 32;
        iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
    }

    public final String toString() {
        char c10;
        int i10 = this.Q;
        StringBuilder sb2 = new StringBuilder((i10 / 8) + i10 + 1);
        for (int i11 = 0; i11 < this.Q; i11++) {
            if ((i11 & 7) == 0) {
                sb2.append(' ');
            }
            if (d(i11)) {
                c10 = 'X';
            } else {
                c10 = '.';
            }
            sb2.append(c10);
        }
        return sb2.toString();
    }

    public a(int i10) {
        this.Q = i10;
        this.P = new int[(i10 + 31) / 32];
    }
}
