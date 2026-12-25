package wb;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import l5.a0;
import s.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends InputStream {
    public InputStream P;
    public final a Q;
    public final int R;
    public final b9.h S;
    public final a0 T;
    public final boolean U;
    public e V = null;
    public final ac.a W = new ac.a();
    public boolean X = false;
    public IOException Y = null;
    public final byte[] Z = new byte[1];

    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, l5.a0] */
    /* JADX WARN: Type inference failed for: r5v6, types: [xb.b, java.lang.Object, l5.a0] */
    public n(BufferedInputStream bufferedInputStream, int i10, boolean z3, byte[] bArr, a aVar) {
        xb.a aVar2;
        this.Q = aVar;
        this.P = bufferedInputStream;
        this.R = i10;
        this.U = z3;
        for (int i11 = 0; i11 < 6; i11++) {
            if (bArr[i11] != p.f9221a[i11]) {
                throw new IOException("Input is not in the XZ format");
            }
        }
        if (f2.a.D(bArr, 6, 2, 8)) {
            try {
                b9.h i12 = f2.a.i(6, bArr);
                this.S = i12;
                int i13 = i12.Q;
                if (i13 != 0) {
                    if (i13 != 1) {
                        if (i13 != 4) {
                            if (i13 == 10) {
                                try {
                                    aVar2 = new xb.a(1);
                                } catch (NoSuchAlgorithmException unused) {
                                }
                            }
                            throw new IOException(y.c(i13, "Unsupported Check ID "));
                        }
                        ?? obj = new Object();
                        obj.R = -1L;
                        obj.P = 8;
                        obj.Q = "CRC64";
                        aVar2 = obj;
                    } else {
                        aVar2 = new xb.a(0);
                    }
                } else {
                    ?? obj2 = new Object();
                    obj2.P = 0;
                    obj2.Q = "None";
                    aVar2 = obj2;
                }
                this.T = aVar2;
                return;
            } catch (o unused2) {
                throw new IOException("Unsupported options in XZ Stream Header");
            }
        }
        throw new IOException("XZ Stream Header is corrupt");
    }

    @Override // java.io.InputStream
    public final int available() {
        if (this.P != null) {
            IOException iOException = this.Y;
            if (iOException == null) {
                e eVar = this.V;
                if (eVar == null) {
                    return 0;
                }
                return eVar.R.available();
            }
            throw iOException;
        }
        throw new IOException("Stream closed");
    }

    public final void c(boolean z3) {
        if (this.P != null) {
            e eVar = this.V;
            if (eVar != null) {
                eVar.close();
                this.V = null;
            }
            if (z3) {
                try {
                    this.P.close();
                } finally {
                    this.P = null;
                }
            }
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        c(true);
    }

    public final void e() {
        byte[] bArr = new byte[12];
        new DataInputStream(this.P).readFully(bArr);
        byte b10 = bArr[10];
        byte[] bArr2 = p.f9222b;
        if (b10 == bArr2[0] && bArr[11] == bArr2[1]) {
            if (f2.a.D(bArr, 4, 6, 0)) {
                try {
                    b9.h i10 = f2.a.i(8, bArr);
                    i10.P = 0L;
                    for (int i11 = 0; i11 < 4; i11++) {
                        i10.P |= (bArr[i11 + 4] & 255) << (i11 * 8);
                    }
                    i10.P = (i10.P + 1) * 4;
                    if (this.S.Q == i10.Q) {
                        if (((f2.a.x(r9.e) + 1 + this.W.f299d + 7) & (-4)) == i10.P) {
                            return;
                        }
                    }
                    throw new IOException("XZ Stream Footer does not match Stream Header");
                } catch (o unused) {
                    throw new IOException("Unsupported options in XZ Stream Footer");
                }
            }
            throw new IOException("XZ Stream Footer is corrupt");
        }
        throw new IOException("XZ Stream Footer is corrupt");
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.Z;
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
        if (i11 == 0) {
            return 0;
        }
        if (this.P != null) {
            IOException iOException = this.Y;
            if (iOException == null) {
                if (this.X) {
                    return -1;
                }
                int i13 = 0;
                while (i11 > 0) {
                    try {
                        e eVar = this.V;
                        ac.a aVar = this.W;
                        if (eVar == null) {
                            try {
                                this.V = new e(this.P, this.T, this.U, this.R, this.Q);
                            } catch (k unused) {
                                aVar.b(this.P);
                                e();
                                this.X = true;
                                if (i13 > 0) {
                                    return i13;
                                }
                                return -1;
                            }
                        }
                        int read = this.V.read(bArr, i10, i11);
                        if (read > 0) {
                            i13 += read;
                            i10 += read;
                            i11 -= read;
                        } else if (read == -1) {
                            e eVar2 = this.V;
                            aVar.a(eVar2.X + eVar2.Q.P + eVar2.S.P, eVar2.Y);
                            this.V = null;
                        }
                    } catch (IOException e) {
                        this.Y = e;
                        if (i13 == 0) {
                            throw e;
                        }
                    }
                }
                return i13;
            }
            throw iOException;
        }
        throw new IOException("Stream closed");
    }
}
