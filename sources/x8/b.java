package x8;

import f2.h;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class b implements Iterable, t8.a {
    public final int P;
    public final int Q;
    public final int R;

    public b(int i10, int i11, int i12) {
        if (i12 != 0) {
            if (i12 != Integer.MIN_VALUE) {
                this.P = i10;
                this.Q = h.Q(i10, i11, i12);
                this.R = i12;
                return;
            }
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            if (!isEmpty() || !((b) obj).isEmpty()) {
                b bVar = (b) obj;
                if (this.P == bVar.P && this.Q == bVar.Q && this.R == bVar.R) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.P * 31) + this.Q) * 31) + this.R;
    }

    public boolean isEmpty() {
        int i10 = this.R;
        int i11 = this.Q;
        int i12 = this.P;
        if (i10 > 0) {
            if (i12 <= i11) {
                return false;
            }
            return true;
        }
        if (i12 >= i11) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new c(this.P, this.Q, this.R);
    }

    public String toString() {
        StringBuilder sb2;
        int i10 = this.Q;
        int i11 = this.P;
        int i12 = this.R;
        if (i12 > 0) {
            sb2 = new StringBuilder();
            sb2.append(i11);
            sb2.append("..");
            sb2.append(i10);
            sb2.append(" step ");
        } else {
            sb2 = new StringBuilder();
            sb2.append(i11);
            sb2.append(" downTo ");
            sb2.append(i10);
            sb2.append(" step ");
            i12 = -i12;
        }
        sb2.append(i12);
        return sb2.toString();
    }
}
