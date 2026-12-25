package wb;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m extends InputStream {
    public static final /* synthetic */ int Y = 0;
    public InputStream P;
    public final ec.b Q;
    public final byte[] R = new byte[4096];
    public int S = 0;
    public int T = 0;
    public int U = 0;
    public boolean V = false;
    public IOException W = null;
    public final byte[] X = new byte[1];

    public m(InputStream inputStream, ec.b bVar) {
        inputStream.getClass();
        this.P = inputStream;
        this.Q = bVar;
    }

    @Override // java.io.InputStream
    public final int available() {
        if (this.P != null) {
            IOException iOException = this.W;
            if (iOException == null) {
                return this.T;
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
        byte[] bArr = this.X;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        int i12;
        byte[] bArr2 = this.R;
        if (i10 < 0 || i11 < 0 || (i12 = i10 + i11) < 0 || i12 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        if (i11 == 0) {
            return 0;
        }
        if (this.P != null) {
            IOException iOException = this.W;
            if (iOException != null) {
                throw iOException;
            }
            int i13 = 0;
            while (true) {
                try {
                    int min = Math.min(this.T, i11);
                    System.arraycopy(bArr2, this.S, bArr, i10, min);
                    int i14 = this.S + min;
                    this.S = i14;
                    int i15 = this.T - min;
                    this.T = i15;
                    i10 += min;
                    i11 -= min;
                    i13 += min;
                    int i16 = this.U;
                    if (i14 + i15 + i16 == 4096) {
                        System.arraycopy(bArr2, i14, bArr2, 0, i15 + i16);
                        this.S = 0;
                    }
                    if (i11 == 0 || this.V) {
                        break;
                    }
                    int i17 = this.S + this.T + this.U;
                    int read = this.P.read(bArr2, i17, 4096 - i17);
                    if (read == -1) {
                        this.V = true;
                        this.T = this.U;
                        this.U = 0;
                    } else {
                        int i18 = this.U + read;
                        this.U = i18;
                        int a10 = this.Q.a(bArr2, this.S, i18);
                        this.T = a10;
                        this.U -= a10;
                    }
                } catch (IOException e) {
                    this.W = e;
                    throw e;
                }
            }
            if (i13 > 0) {
                return i13;
            }
            return -1;
        }
        throw new IOException("Stream closed");
    }
}
