package wb;

import a8.t0;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h extends InputStream {
    public InputStream P;
    public final t0 Q;
    public IOException R = null;
    public final byte[] S = new byte[1];

    public h(InputStream inputStream, int i10) {
        inputStream.getClass();
        this.P = inputStream;
        this.Q = new t0(i10);
    }

    @Override // java.io.InputStream
    public final int available() {
        InputStream inputStream = this.P;
        if (inputStream != null) {
            IOException iOException = this.R;
            if (iOException == null) {
                return inputStream.available();
            }
            throw iOException;
        }
        throw new IOException("Stream closed");
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InputStream inputStream = this.P;
        if (inputStream != null) {
            try {
                inputStream.close();
            } finally {
                this.P = null;
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.S;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        InputStream inputStream = this.P;
        if (inputStream != null) {
            IOException iOException = this.R;
            if (iOException == null) {
                try {
                    int read = inputStream.read(bArr, i10, i11);
                    if (read == -1) {
                        return -1;
                    }
                    t0 t0Var = this.Q;
                    byte[] bArr2 = t0Var.f251a;
                    int i12 = t0Var.f252b;
                    int min = Math.min(read, i12);
                    int i13 = 0;
                    while (i13 < min) {
                        int i14 = i10 + i13;
                        bArr[i14] = (byte) (bArr[i14] + bArr2[i13]);
                        i13++;
                    }
                    while (i13 < read) {
                        int i15 = i10 + i13;
                        bArr[i15] = (byte) (bArr[i15] + bArr[i15 - i12]);
                        i13++;
                    }
                    if (read >= i12) {
                        System.arraycopy(bArr, (i10 + read) - i12, bArr2, 0, i12);
                        return read;
                    }
                    int i16 = i12 - i13;
                    System.arraycopy(bArr2, i13, bArr2, 0, i16);
                    System.arraycopy(bArr, i10, bArr2, i16, read);
                    return read;
                } catch (IOException e) {
                    this.R = e;
                    throw e;
                }
            }
            throw iOException;
        }
        throw new IOException("Stream closed");
    }
}
