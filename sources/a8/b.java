package a8;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements Comparable {
    public final byte[] P;
    public final int Q;

    public b(byte[] bArr) {
        this.P = bArr;
        this.Q = Arrays.hashCode(bArr);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(b bVar) {
        s8.j.f("other", bVar);
        byte[] bArr = this.P;
        int length = bArr.length;
        byte[] bArr2 = bVar.P;
        int min = Math.min(length, bArr2.length);
        for (int i10 = 0; i10 < min; i10++) {
            int i11 = (bArr[i10] & 255) - (bArr2[i10] & 255);
            if (i11 != 0) {
                return i11;
            }
        }
        return bArr.length - bArr2.length;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            if (Arrays.equals(this.P, ((b) obj).P)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.Q;
    }

    public final String toString() {
        return u8.b.G(this.P);
    }
}
