package wb;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s extends InputStream {
    public final a P;
    public final int Q;
    public BufferedInputStream R;
    public n S;
    public final boolean T;
    public boolean U;
    public IOException V;
    public final byte[] W;

    public s(BufferedInputStream bufferedInputStream) {
        a aVar = a.f9214a;
        this.U = false;
        this.V = null;
        this.W = new byte[1];
        this.P = aVar;
        this.R = bufferedInputStream;
        this.Q = 133120;
        this.T = true;
        byte[] bArr = new byte[12];
        new DataInputStream(bufferedInputStream).readFully(bArr);
        this.S = new n(bufferedInputStream, 133120, true, bArr, aVar);
    }

    @Override // java.io.InputStream
    public final int available() {
        if (this.R != null) {
            IOException iOException = this.V;
            if (iOException == null) {
                n nVar = this.S;
                if (nVar == null) {
                    return 0;
                }
                return nVar.available();
            }
            throw iOException;
        }
        throw new IOException("Stream closed");
    }

    public final void c() {
        DataInputStream dataInputStream = new DataInputStream(this.R);
        byte[] bArr = new byte[12];
        while (dataInputStream.read(bArr, 0, 1) != -1) {
            dataInputStream.readFully(bArr, 1, 3);
            if (bArr[0] != 0 || bArr[1] != 0 || bArr[2] != 0 || bArr[3] != 0) {
                dataInputStream.readFully(bArr, 4, 8);
                try {
                    this.S = new n(this.R, this.Q, this.T, bArr, this.P);
                    return;
                } catch (q unused) {
                    throw new IOException("Garbage after a valid XZ Stream");
                }
            }
        }
        this.U = true;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.R != null) {
            n nVar = this.S;
            if (nVar != null) {
                nVar.c(false);
                this.S = null;
            }
            try {
                this.R.close();
            } finally {
                this.R = null;
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.W;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        int i12;
        if (i10 < 0 || i11 < 0 || (i12 = i10 + i11) < 0 || i12 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        int i13 = 0;
        if (i11 == 0) {
            return 0;
        }
        if (this.R != null) {
            IOException iOException = this.V;
            if (iOException == null) {
                if (!this.U) {
                    while (true) {
                        if (i11 <= 0) {
                            break;
                        }
                        try {
                            if (this.S == null) {
                                c();
                                if (this.U) {
                                    if (i13 == 0) {
                                    }
                                }
                            }
                            int read = this.S.read(bArr, i10, i11);
                            if (read > 0) {
                                i13 += read;
                                i10 += read;
                                i11 -= read;
                            } else if (read == -1) {
                                this.S = null;
                            }
                        } catch (IOException e) {
                            this.V = e;
                            if (i13 == 0) {
                                throw e;
                            }
                        }
                    }
                    return i13;
                }
                return -1;
            }
            throw iOException;
        }
        throw new IOException("Stream closed");
    }
}
