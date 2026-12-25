package k2;

import java.util.Arrays;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public int[] f5616a;

    /* renamed from: b, reason: collision with root package name */
    public int f5617b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o0(int i10, byte b10) {
        this(16, 2);
        switch (i10) {
            case Logger.VERBOSE /* 2 */:
                return;
            default:
                this.f5616a = new int[10];
                return;
        }
    }

    public void a(int i10) {
        int i11 = this.f5617b;
        int[] iArr = this.f5616a;
        if (i11 == iArr.length) {
            int[] copyOf = Arrays.copyOf(iArr, i11 * 2);
            s8.j.e("copyOf(...)", copyOf);
            this.f5616a = copyOf;
        }
        int[] iArr2 = this.f5616a;
        int i12 = this.f5617b;
        this.f5617b = i12 + 1;
        iArr2[i12] = i10;
    }

    public int b(int i10) {
        int i11 = this.f5617b - 1;
        if (i11 >= 0) {
            return this.f5616a[i11];
        }
        return i10;
    }

    public int c() {
        int[] iArr = this.f5616a;
        int i10 = this.f5617b - 1;
        this.f5617b = i10;
        return iArr[i10];
    }

    public void d(int i10) {
        int[] iArr = this.f5616a;
        if (this.f5617b >= iArr.length) {
            iArr = Arrays.copyOf(iArr, iArr.length * 2);
            s8.j.e("copyOf(...)", iArr);
            this.f5616a = iArr;
        }
        int i11 = this.f5617b;
        this.f5617b = i11 + 1;
        iArr[i11] = i10;
    }

    public void e(int i10, int i11, int i12) {
        int i13 = this.f5617b;
        int[] iArr = this.f5616a;
        int i14 = i13 + 3;
        if (i14 >= iArr.length) {
            iArr = Arrays.copyOf(iArr, iArr.length * 2);
            s8.j.e("copyOf(...)", iArr);
            this.f5616a = iArr;
        }
        iArr[i13] = i10 + i12;
        iArr[i13 + 1] = i11 + i12;
        iArr[i13 + 2] = i12;
        this.f5617b = i14;
    }

    public void f(int i10, int i11, int i12, int i13) {
        int i14 = this.f5617b;
        int[] iArr = this.f5616a;
        int i15 = i14 + 4;
        if (i15 >= iArr.length) {
            iArr = Arrays.copyOf(iArr, iArr.length * 2);
            s8.j.e("copyOf(...)", iArr);
            this.f5616a = iArr;
        }
        iArr[i14] = i10;
        iArr[i14 + 1] = i11;
        iArr[i14 + 2] = i12;
        iArr[i14 + 3] = i13;
        this.f5617b = i15;
    }

    public void g(int i10, int i11) {
        if (i10 < i11) {
            int i12 = i10 - 3;
            for (int i13 = i10; i13 < i11; i13 += 3) {
                int[] iArr = this.f5616a;
                int i14 = iArr[i13];
                int i15 = iArr[i11];
                if (i14 < i15 || (i14 == i15 && iArr[i13 + 1] <= iArr[i11 + 1])) {
                    i12 += 3;
                    h(i12, i13);
                }
            }
            h(i12 + 3, i11);
            g(i10, i12);
            g(i12 + 6, i11);
        }
    }

    public void h(int i10, int i11) {
        int[] iArr = this.f5616a;
        int i12 = iArr[i10];
        iArr[i10] = iArr[i11];
        iArr[i11] = i12;
        int i13 = i10 + 1;
        int i14 = i11 + 1;
        int i15 = iArr[i13];
        iArr[i13] = iArr[i14];
        iArr[i14] = i15;
        int i16 = i10 + 2;
        int i17 = i11 + 2;
        int i18 = iArr[i16];
        iArr[i16] = iArr[i17];
        iArr[i17] = i18;
    }

    public int[] i() {
        int[] copyOf = Arrays.copyOf(this.f5616a, this.f5617b);
        s8.j.e("copyOf(...)", copyOf);
        return copyOf;
    }

    public o0(int i10, int i11) {
        switch (i11) {
            case Logger.VERBOSE /* 2 */:
                this.f5616a = new int[i10];
                return;
            default:
                this.f5616a = new int[i10];
                return;
        }
    }
}
