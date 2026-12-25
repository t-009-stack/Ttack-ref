package c9;

import a9.u;
import d8.h0;
import java.io.Serializable;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements Comparable, Serializable {
    public static final a R = new a(0, 0);
    public final long P;
    public final long Q;

    public a(long j7, long j9) {
        this.P = j7;
        this.Q = j9;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        a aVar = (a) obj;
        j.f("other", aVar);
        long j7 = aVar.P;
        long j9 = this.P;
        if (j9 != j7) {
            return Long.compareUnsigned(j9, j7);
        }
        return Long.compareUnsigned(this.Q, aVar.Q);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.P == aVar.P && this.Q == aVar.Q) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.P ^ this.Q);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        h0.d(this.P, bArr, 0, 0, 4);
        bArr[8] = 45;
        h0.d(this.P, bArr, 9, 4, 6);
        bArr[13] = 45;
        h0.d(this.P, bArr, 14, 6, 8);
        bArr[18] = 45;
        h0.d(this.Q, bArr, 19, 0, 2);
        bArr[23] = 45;
        h0.d(this.Q, bArr, 24, 2, 8);
        return u.H(bArr);
    }
}
