package ra;

import java.util.Arrays;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f8044a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8045b;

    public d(byte[] bArr, int i10) {
        this.f8044a = f2.g.p(bArr);
        this.f8045b = i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (dVar.f8045b != this.f8045b) {
                return false;
            }
            return Arrays.equals(this.f8044a, dVar.f8044a);
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        byte[] bArr = this.f8044a;
        if (bArr == null) {
            i10 = 0;
        } else {
            int length = bArr.length;
            int i11 = length + 1;
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                i11 = (i11 * 257) ^ bArr[length];
            }
            i10 = i11;
        }
        return this.f8045b ^ i10;
    }
}
