package ya;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import s.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends InputStream {
    public final byte[] P;
    public int Q;
    public int R;
    public final f S;

    public b(ByteArrayInputStream byteArrayInputStream) {
        f fVar = new f();
        this.S = fVar;
        this.P = new byte[16384];
        this.Q = 0;
        this.R = 0;
        try {
            f.a(fVar, byteArrayInputStream);
        } catch (c e) {
            throw new IOException("Brotli decoder initialization failed", e);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        f fVar = this.S;
        int i10 = fVar.f10381a;
        if (i10 != 0) {
            if (i10 != 11) {
                fVar.f10381a = 11;
                a aVar = fVar.f10383c;
                ByteArrayInputStream byteArrayInputStream = aVar.f10358d;
                aVar.f10358d = null;
                if (byteArrayInputStream != null) {
                    byteArrayInputStream.close();
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("State MUST be initialized");
    }

    @Override // java.io.InputStream
    public final int read() {
        int i10 = this.R;
        int i11 = this.Q;
        byte[] bArr = this.P;
        if (i10 >= i11) {
            int read = read(bArr, 0, bArr.length);
            this.Q = read;
            this.R = 0;
            if (read == -1) {
                return -1;
            }
        }
        int i12 = this.R;
        this.R = i12 + 1;
        return bArr[i12] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        f fVar = this.S;
        if (i10 < 0) {
            throw new IllegalArgumentException(y.c(i10, "Bad offset: "));
        }
        if (i11 >= 0) {
            int i12 = i10 + i11;
            if (i12 > bArr.length) {
                StringBuilder l10 = e2.a.l(i12, "Buffer overflow: ", " > ");
                l10.append(bArr.length);
                throw new IllegalArgumentException(l10.toString());
            }
            if (i11 == 0) {
                return 0;
            }
            int max = Math.max(this.Q - this.R, 0);
            if (max != 0) {
                max = Math.min(max, i11);
                System.arraycopy(this.P, this.R, bArr, i10, max);
                this.R += max;
                i10 += max;
                i11 -= max;
                if (i11 == 0) {
                    return max;
                }
            }
            try {
                fVar.Y = bArr;
                fVar.T = i10;
                fVar.U = i11;
                fVar.V = 0;
                d.e(fVar);
                int i13 = fVar.V;
                if (i13 == 0) {
                    return -1;
                }
                return i13 + max;
            } catch (c e) {
                throw new IOException("Brotli stream decoding failed", e);
            }
        }
        throw new IllegalArgumentException(y.c(i11, "Bad length: "));
    }
}
