package d8;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 extends e implements RandomAccess {
    public final Object[] P;
    public final int Q;
    public int R;
    public int S;

    public g0(int i10, Object[] objArr) {
        this.P = objArr;
        if (i10 >= 0) {
            if (i10 <= objArr.length) {
                this.Q = objArr.length;
                this.S = i10;
                return;
            } else {
                StringBuilder l10 = e2.a.l(i10, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
                l10.append(objArr.length);
                throw new IllegalArgumentException(l10.toString().toString());
            }
        }
        throw new IllegalArgumentException(s.y.c(i10, "ring buffer filled size should not be negative but it is ").toString());
    }

    @Override // d8.a
    public final int a() {
        return this.S;
    }

    public final void b(int i10) {
        if (i10 >= 0) {
            if (i10 <= this.S) {
                if (i10 > 0) {
                    int i11 = this.R;
                    int i12 = this.Q;
                    int i13 = (i11 + i10) % i12;
                    Object[] objArr = this.P;
                    if (i11 > i13) {
                        l.b0(objArr, i11, i12);
                        l.b0(objArr, 0, i13);
                    } else {
                        l.b0(objArr, i11, i13);
                    }
                    this.R = i13;
                    this.S -= i10;
                    return;
                }
                return;
            }
            StringBuilder l10 = e2.a.l(i10, "n shouldn't be greater than the buffer size: n = ", ", size = ");
            l10.append(this.S);
            throw new IllegalArgumentException(l10.toString().toString());
        }
        throw new IllegalArgumentException(s.y.c(i10, "n shouldn't be negative but it is ").toString());
    }

    @Override // java.util.List
    public final Object get(int i10) {
        int a10 = a();
        if (i10 >= 0 && i10 < a10) {
            return this.P[(this.R + i10) % this.Q];
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, a10, "index: ", ", size: "));
    }

    @Override // d8.e, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new f0(this);
    }

    @Override // d8.a, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // d8.a, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        s8.j.f("array", objArr);
        int length = objArr.length;
        int i10 = this.S;
        if (length < i10) {
            objArr = Arrays.copyOf(objArr, i10);
            s8.j.e("copyOf(...)", objArr);
        }
        int i11 = this.S;
        int i12 = this.R;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            objArr2 = this.P;
            if (i14 >= i11 || i12 >= this.Q) {
                break;
            }
            objArr[i14] = objArr2[i12];
            i14++;
            i12++;
        }
        while (i14 < i11) {
            objArr[i14] = objArr2[i13];
            i14++;
            i13++;
        }
        if (i11 < objArr.length) {
            objArr[i11] = null;
        }
        return objArr;
    }
}
