package y0;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public int[] f9612a;

    /* renamed from: b, reason: collision with root package name */
    public int f9613b;

    public v(int i10) {
        int[] iArr;
        if (i10 == 0) {
            iArr = m.f9590a;
        } else {
            iArr = new int[i10];
        }
        this.f9612a = iArr;
    }

    public final void a(int i10) {
        b(this.f9613b + 1);
        int[] iArr = this.f9612a;
        int i11 = this.f9613b;
        iArr[i11] = i10;
        this.f9613b = i11 + 1;
    }

    public final void b(int i10) {
        int[] iArr = this.f9612a;
        if (iArr.length < i10) {
            int[] copyOf = Arrays.copyOf(iArr, Math.max(i10, (iArr.length * 3) / 2));
            s8.j.e("copyOf(...)", copyOf);
            this.f9612a = copyOf;
        }
    }

    public final int c(int i10) {
        if (i10 >= 0 && i10 < this.f9613b) {
            return this.f9612a[i10];
        }
        z0.a.d("Index must be between 0 and size");
        throw null;
    }

    public final int d() {
        int i10 = this.f9613b;
        if (i10 != 0) {
            return this.f9612a[i10 - 1];
        }
        z0.a.e("IntList is empty.");
        throw null;
    }

    public final void e(int i10) {
        int i11;
        if (i10 >= 0 && i10 < (i11 = this.f9613b)) {
            int[] iArr = this.f9612a;
            int i12 = iArr[i10];
            if (i10 != i11 - 1) {
                d8.l.S(i10, i10 + 1, i11, iArr, iArr);
            }
            this.f9613b--;
            return;
        }
        z0.a.d("Index must be between 0 and size");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            v vVar = (v) obj;
            int i10 = vVar.f9613b;
            int i11 = this.f9613b;
            if (i10 == i11) {
                int[] iArr = this.f9612a;
                int[] iArr2 = vVar.f9612a;
                x8.d T = f2.e.T(0, i11);
                int i12 = T.P;
                int i13 = T.Q;
                if (i12 <= i13) {
                    while (iArr[i12] == iArr2[i12]) {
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

    public final void f(int i10, int i11) {
        if (i10 >= 0 && i10 < this.f9613b) {
            int[] iArr = this.f9612a;
            int i12 = iArr[i10];
            iArr[i10] = i11;
            return;
        }
        z0.a.d("Index must be between 0 and size");
        throw null;
    }

    public final int hashCode() {
        int[] iArr = this.f9612a;
        int i10 = this.f9613b;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += Integer.hashCode(iArr[i12]) * 31;
        }
        return i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        int[] iArr = this.f9612a;
        int i10 = this.f9613b;
        int i11 = 0;
        while (true) {
            if (i11 < i10) {
                int i12 = iArr[i11];
                if (i11 == -1) {
                    sb2.append((CharSequence) "...");
                    break;
                }
                if (i11 != 0) {
                    sb2.append((CharSequence) ", ");
                }
                sb2.append(i12);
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

    public /* synthetic */ v() {
        this(16);
    }
}
