package wb;

import com.github.luben.zstd.BuildConfig;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import l5.a0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends InputStream {
    public final DataInputStream P;
    public final g Q;
    public InputStream R;
    public final a0 S;
    public final boolean T;
    public final long U;
    public final long V;
    public final long W;
    public final int X;
    public long Y = 0;
    public boolean Z = false;

    /* renamed from: a0, reason: collision with root package name */
    public final byte[] f9219a0 = new byte[1];

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.Object, b9.h] */
    public e(InputStream inputStream, a0 a0Var, boolean z3, int i10, a aVar) {
        int i11;
        this.U = -1L;
        this.V = -1L;
        this.S = a0Var;
        this.T = z3;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.P = dataInputStream;
        int readUnsignedByte = dataInputStream.readUnsignedByte();
        if (readUnsignedByte != 0) {
            int i12 = (readUnsignedByte + 1) * 4;
            this.X = i12;
            byte[] bArr = new byte[i12];
            bArr[0] = (byte) readUnsignedByte;
            dataInputStream.readFully(bArr, 1, i12 - 1);
            int i13 = i12 - 4;
            if (f2.a.D(bArr, 0, i13, i13)) {
                int i14 = bArr[1];
                if ((i14 & 60) == 0) {
                    int i15 = i14 & 3;
                    int i16 = i15 + 1;
                    long[] jArr = new long[i16];
                    byte[][] bArr2 = new byte[i16];
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr, 2, i12 - 6);
                    int i17 = i15;
                    try {
                        long j7 = (9223372036854775804L - i12) - a0Var.P;
                        this.W = j7;
                        if ((bArr[1] & 64) != 0) {
                            i11 = 1;
                            long j9 = f2.a.j(byteArrayInputStream);
                            this.V = j9;
                            if (j9 != 0 && j9 <= j7) {
                                this.W = j9;
                            } else {
                                throw new f();
                            }
                        } else {
                            i11 = 1;
                        }
                        if ((bArr[i11] & 128) != 0) {
                            this.U = f2.a.j(byteArrayInputStream);
                        }
                        for (int i18 = 0; i18 < i16; i18++) {
                            jArr[i18] = f2.a.j(byteArrayInputStream);
                            long j10 = f2.a.j(byteArrayInputStream);
                            if (j10 <= byteArrayInputStream.available()) {
                                byte[] bArr3 = new byte[(int) j10];
                                bArr2[i18] = bArr3;
                                byteArrayInputStream.read(bArr3);
                            } else {
                                throw new f();
                            }
                        }
                        for (int available = byteArrayInputStream.available(); available > 0; available--) {
                            if (byteArrayInputStream.read() != 0) {
                                throw new IOException("Unsupported options in XZ Block Header");
                            }
                        }
                        j[] jVarArr = new j[i16];
                        for (int i19 = 0; i19 < i16; i19++) {
                            long j11 = jArr[i19];
                            if (j11 == 33) {
                                byte[] bArr4 = bArr2[i19];
                                cc.c cVar = new cc.c(3, (byte) 0);
                                if (bArr4.length == i11) {
                                    byte b10 = bArr4[0];
                                    if ((b10 & 255) <= 37) {
                                        cVar.Q = ((b10 & 1) | 2) << ((b10 >>> 1) + 11);
                                        jVarArr[i19] = cVar;
                                    }
                                }
                                throw new IOException("Unsupported LZMA2 properties");
                            }
                            if (j11 == 3) {
                                jVarArr[i19] = new cc.c(bArr2[i19]);
                            } else if (j11 >= 4 && j11 <= 11) {
                                byte[] bArr5 = bArr2[i19];
                                ?? obj = new Object();
                                obj.P = j11;
                                if (bArr5.length == 0) {
                                    obj.Q = 0;
                                } else if (bArr5.length == 4) {
                                    int i20 = 0;
                                    for (int i21 = 0; i21 < 4; i21++) {
                                        i20 |= (bArr5[i21] & 255) << (i21 * 8);
                                    }
                                    obj.Q = i20;
                                } else {
                                    throw new IOException("Unsupported BCJ filter properties");
                                }
                                jVarArr[i19] = obj;
                            } else {
                                throw new IOException("Unknown Filter ID " + jArr[i19]);
                            }
                        }
                        int i22 = 0;
                        while (true) {
                            int i23 = i17;
                            if (i22 < i23) {
                                if (jVarArr[i22].d()) {
                                    i22++;
                                    i17 = i23;
                                } else {
                                    throw new IOException("Unsupported XZ filter chain");
                                }
                            } else {
                                if (jVarArr[i23].a()) {
                                    int i24 = 0;
                                    for (int i25 = 0; i25 < i16; i25++) {
                                        if (jVarArr[i25].e()) {
                                            i24++;
                                        }
                                    }
                                    if (i24 <= 3) {
                                        if (i10 >= 0) {
                                            int i26 = 0;
                                            for (int i27 = 0; i27 < i16; i27++) {
                                                i26 += jVarArr[i27].c();
                                            }
                                            if (i26 > i10) {
                                                throw new IOException(BuildConfig.FLAVOR + i26 + " KiB of memory would be needed; limit was " + i10 + " KiB");
                                            }
                                        }
                                        g gVar = new g(inputStream);
                                        this.Q = gVar;
                                        this.R = gVar;
                                        for (int i28 = i23; i28 >= 0; i28--) {
                                            this.R = jVarArr[i28].b(this.R, aVar);
                                        }
                                        return;
                                    }
                                    throw new IOException("Unsupported XZ filter chain");
                                }
                                throw new IOException("Unsupported XZ filter chain");
                            }
                        }
                    } catch (IOException unused) {
                        throw new IOException("XZ Block Header is corrupt");
                    }
                } else {
                    throw new IOException("Unsupported options in XZ Block Header");
                }
            } else {
                throw new IOException("XZ Block Header is corrupt");
            }
        } else {
            throw new Exception();
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.R.available();
    }

    public final void c() {
        long j7 = this.Q.P;
        long j9 = this.V;
        if (j9 == -1 || j9 == j7) {
            long j10 = this.U;
            if (j10 == -1 || j10 == this.Y) {
                while (true) {
                    long j11 = 1 + j7;
                    long j12 = j7 & 3;
                    DataInputStream dataInputStream = this.P;
                    if (j12 != 0) {
                        if (dataInputStream.readUnsignedByte() == 0) {
                            j7 = j11;
                        } else {
                            throw new f();
                        }
                    } else {
                        a0 a0Var = this.S;
                        byte[] bArr = new byte[a0Var.P];
                        dataInputStream.readFully(bArr);
                        if (this.T && !Arrays.equals(a0Var.a(), bArr)) {
                            throw new IOException(a1.a.p(new StringBuilder("Integrity check ("), (String) a0Var.Q, ") does not match"));
                        }
                        return;
                    }
                }
            }
        }
        throw new f();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.R.close();
        } catch (IOException unused) {
        }
        this.R = null;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f9219a0;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        if (this.Z) {
            return -1;
        }
        int read = this.R.read(bArr, i10, i11);
        if (read > 0) {
            if (this.T) {
                this.S.f(bArr, i10, read);
            }
            long j7 = this.Y + read;
            this.Y = j7;
            long j9 = this.Q.P;
            if (j9 >= 0 && j9 <= this.W && j7 >= 0) {
                long j10 = this.U;
                if (j10 == -1 || j7 <= j10) {
                    if (read < i11 || j7 == j10) {
                        if (this.R.read() == -1) {
                            c();
                            this.Z = true;
                            return read;
                        }
                        throw new f();
                    }
                }
            }
            throw new f();
        }
        if (read == -1) {
            c();
            this.Z = true;
        }
        return read;
    }
}
