package wb;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import s.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l extends InputStream {
    public final a P;
    public DataInputStream Q;
    public bc.a R;
    public dc.a S;
    public cc.b T;
    public int U = 0;
    public boolean V = false;
    public boolean W = true;
    public boolean X = true;
    public boolean Y = false;
    public IOException Z = null;

    /* renamed from: a0, reason: collision with root package name */
    public final byte[] f9220a0 = new byte[1];

    public l(InputStream inputStream, int i10, a aVar) {
        inputStream.getClass();
        this.P = aVar;
        this.Q = new DataInputStream(inputStream);
        this.S = new dc.a(aVar);
        this.R = new bc.a(e(i10), aVar);
    }

    public static int e(int i10) {
        if (i10 >= 4096 && i10 <= 2147483632) {
            return (i10 + 15) & (-16);
        }
        throw new IllegalArgumentException(y.c(i10, "Unsupported dictionary size "));
    }

    @Override // java.io.InputStream
    public final int available() {
        DataInputStream dataInputStream = this.Q;
        if (dataInputStream != null) {
            IOException iOException = this.Z;
            if (iOException == null) {
                if (this.V) {
                    return this.U;
                }
                return Math.min(this.U, dataInputStream.available());
            }
            throw iOException;
        }
        throw new IOException("Stream closed");
    }

    public final void c() {
        int readUnsignedByte = this.Q.readUnsignedByte();
        if (readUnsignedByte == 0) {
            this.Y = true;
            bc.a aVar = this.R;
            if (aVar != null) {
                byte[] bArr = aVar.f1154a;
                a aVar2 = this.P;
                aVar2.b(bArr);
                this.R = null;
                aVar2.b((byte[]) this.S.e);
                this.S = null;
                return;
            }
            return;
        }
        if (readUnsignedByte < 224 && readUnsignedByte != 1) {
            if (this.W) {
                throw new f();
            }
        } else {
            this.X = true;
            this.W = false;
            bc.a aVar3 = this.R;
            aVar3.f1156c = 0;
            aVar3.f1157d = 0;
            aVar3.e = 0;
            aVar3.f1158f = 0;
            aVar3.f1154a[aVar3.f1155b - 1] = 0;
        }
        if (readUnsignedByte >= 128) {
            this.V = true;
            int i10 = (readUnsignedByte & 31) << 16;
            this.U = i10;
            this.U = this.Q.readUnsignedShort() + 1 + i10;
            int readUnsignedShort = this.Q.readUnsignedShort();
            int i11 = readUnsignedShort + 1;
            if (readUnsignedByte >= 192) {
                this.X = false;
                int readUnsignedByte2 = this.Q.readUnsignedByte();
                if (readUnsignedByte2 <= 224) {
                    int i12 = readUnsignedByte2 / 45;
                    int i13 = readUnsignedByte2 - (i12 * 45);
                    int i14 = i13 / 9;
                    int i15 = i13 - (i14 * 9);
                    if (i15 + i14 <= 4) {
                        this.T = new cc.b(this.R, this.S, i15, i14, i12);
                    } else {
                        throw new f();
                    }
                } else {
                    throw new f();
                }
            } else if (!this.X) {
                if (readUnsignedByte >= 160) {
                    this.T.b();
                }
            } else {
                throw new f();
            }
            dc.a aVar4 = this.S;
            DataInputStream dataInputStream = this.Q;
            aVar4.getClass();
            if (i11 >= 5) {
                if (dataInputStream.readUnsignedByte() == 0) {
                    aVar4.f2999c = dataInputStream.readInt();
                    aVar4.f2998b = -1;
                    int i16 = readUnsignedShort - 4;
                    byte[] bArr2 = (byte[]) aVar4.e;
                    int length = bArr2.length - i16;
                    aVar4.f3000d = length;
                    dataInputStream.readFully(bArr2, length, i16);
                    return;
                }
                throw new f();
            }
            throw new f();
        }
        if (readUnsignedByte <= 2) {
            this.V = false;
            this.U = this.Q.readUnsignedShort() + 1;
            return;
        }
        throw new f();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.Q != null) {
            bc.a aVar = this.R;
            if (aVar != null) {
                byte[] bArr = aVar.f1154a;
                a aVar2 = this.P;
                aVar2.b(bArr);
                this.R = null;
                aVar2.b((byte[]) this.S.e);
                this.S = null;
            }
            try {
                this.Q.close();
            } finally {
                this.Q = null;
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f9220a0;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ad, code lost:
    
        throw new wb.f();
     */
    @Override // java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int read(byte[] r8, int r9, int r10) {
        /*
            Method dump skipped, instructions count: 193
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wb.l.read(byte[], int, int):int");
    }
}
