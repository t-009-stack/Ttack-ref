package b8;

import java.io.InputStream;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l extends InputStream {
    public long P;
    public final /* synthetic */ m Q;

    public l(long j7, m mVar) {
        this.Q = mVar;
        this.P = j7;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) == 1) {
            return bArr[0] & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        s8.j.f("buffer", bArr);
        if (i11 == 0) {
            return 0;
        }
        int j7 = this.Q.j(this.P, bArr, i10, i11);
        this.P += j7;
        if (j7 == 0) {
            return -1;
        }
        return j7;
    }
}
