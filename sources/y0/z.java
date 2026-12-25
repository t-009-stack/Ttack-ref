package y0;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public long[] f9624a;

    /* renamed from: b, reason: collision with root package name */
    public int f9625b;

    public z(int i10) {
        long[] jArr;
        if (i10 == 0) {
            jArr = p.f9597a;
        } else {
            jArr = new long[i10];
        }
        this.f9624a = jArr;
    }

    public final void a(long j7) {
        int i10 = this.f9625b + 1;
        long[] jArr = this.f9624a;
        if (jArr.length < i10) {
            long[] copyOf = Arrays.copyOf(jArr, Math.max(i10, (jArr.length * 3) / 2));
            s8.j.e("copyOf(...)", copyOf);
            this.f9624a = copyOf;
        }
        long[] jArr2 = this.f9624a;
        int i11 = this.f9625b;
        jArr2[i11] = j7;
        this.f9625b = i11 + 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z) {
            z zVar = (z) obj;
            int i10 = zVar.f9625b;
            int i11 = this.f9625b;
            if (i10 == i11) {
                long[] jArr = this.f9624a;
                long[] jArr2 = zVar.f9624a;
                x8.d T = f2.e.T(0, i11);
                int i12 = T.P;
                int i13 = T.Q;
                if (i12 <= i13) {
                    while (jArr[i12] == jArr2[i12]) {
                        if (i12 != i13) {
                            i12++;
                        } else {
                            return true;
                        }
                    }
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long[] jArr = this.f9624a;
        int i10 = this.f9625b;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += Long.hashCode(jArr[i12]) * 31;
        }
        return i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        long[] jArr = this.f9624a;
        int i10 = this.f9625b;
        int i11 = 0;
        while (true) {
            if (i11 < i10) {
                long j7 = jArr[i11];
                if (i11 == -1) {
                    sb2.append((CharSequence) "...");
                    break;
                }
                if (i11 != 0) {
                    sb2.append((CharSequence) ", ");
                }
                sb2.append(j7);
                i11++;
            } else {
                sb2.append((CharSequence) "]");
                break;
            }
        }
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return sb3;
    }
}
