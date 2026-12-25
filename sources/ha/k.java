package ha;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k implements u {
    public byte P;
    public final o Q;
    public final Inflater R;
    public final l S;
    public final CRC32 T;

    public k(u uVar) {
        s8.j.f("source", uVar);
        o oVar = new o(uVar);
        this.Q = oVar;
        Inflater inflater = new Inflater(true);
        this.R = inflater;
        this.S = new l(oVar, inflater);
        this.T = new CRC32();
    }

    public static void c(int i10, int i11, String str) {
        if (i11 == i10) {
        } else {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i11), Integer.valueOf(i10)}, 3)));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.S.close();
    }

    @Override // ha.u
    public final w d() {
        return this.Q.P.d();
    }

    public final void e(f fVar, long j7, long j9) {
        p pVar = fVar.P;
        s8.j.c(pVar);
        while (true) {
            int i10 = pVar.f4516c;
            int i11 = pVar.f4515b;
            if (j7 < i10 - i11) {
                break;
            }
            j7 -= i10 - i11;
            pVar = pVar.f4518f;
            s8.j.c(pVar);
        }
        while (j9 > 0) {
            int min = (int) Math.min(pVar.f4516c - r6, j9);
            this.T.update(pVar.f4514a, (int) (pVar.f4515b + j7), min);
            j9 -= min;
            pVar = pVar.f4518f;
            s8.j.c(pVar);
            j7 = 0;
        }
    }

    @Override // ha.u
    public final long s(f fVar, long j7) {
        boolean z3;
        long j9;
        k kVar = this;
        s8.j.f("sink", fVar);
        byte b10 = kVar.P;
        CRC32 crc32 = kVar.T;
        o oVar = kVar.Q;
        if (b10 == 0) {
            oVar.B(10L);
            f fVar2 = oVar.Q;
            byte g5 = fVar2.g(3L);
            if (((g5 >> 1) & 1) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                kVar.e(fVar2, 0L, 10L);
            }
            c(8075, oVar.readShort(), "ID1ID2");
            oVar.skip(8L);
            if (((g5 >> 2) & 1) == 1) {
                oVar.B(2L);
                if (z3) {
                    e(fVar2, 0L, 2L);
                }
                short readShort = fVar2.readShort();
                long j10 = ((short) (((readShort & 255) << 8) | ((readShort & 65280) >>> 8))) & 65535;
                oVar.B(j10);
                if (z3) {
                    e(fVar2, 0L, j10);
                }
                oVar.skip(j10);
            }
            if (((g5 >> 3) & 1) == 1) {
                long e = oVar.e((byte) 0, 0L, Long.MAX_VALUE);
                if (e != -1) {
                    if (z3) {
                        j9 = 2;
                        e(fVar2, 0L, e + 1);
                    } else {
                        j9 = 2;
                    }
                    oVar.skip(e + 1);
                } else {
                    throw new EOFException();
                }
            } else {
                j9 = 2;
            }
            if (((g5 >> 4) & 1) == 1) {
                long j11 = j9;
                long e10 = oVar.e((byte) 0, 0L, Long.MAX_VALUE);
                if (e10 != -1) {
                    if (z3) {
                        j9 = j11;
                        kVar = this;
                        kVar.e(fVar2, 0L, e10 + 1);
                    } else {
                        kVar = this;
                        j9 = j11;
                    }
                    oVar.skip(e10 + 1);
                } else {
                    throw new EOFException();
                }
            } else {
                kVar = this;
            }
            if (z3) {
                oVar.B(j9);
                short readShort2 = fVar2.readShort();
                c((short) (((readShort2 & 255) << 8) | ((readShort2 & 65280) >>> 8)), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            kVar.P = (byte) 1;
        }
        if (kVar.P == 1) {
            long j12 = fVar.Q;
            long s10 = kVar.S.s(fVar, 8192L);
            if (s10 != -1) {
                kVar.e(fVar, j12, s10);
                return s10;
            }
            kVar.P = (byte) 2;
        }
        if (kVar.P == 2) {
            c(oVar.g(), (int) crc32.getValue(), "CRC");
            c(oVar.g(), (int) kVar.R.getBytesWritten(), "ISIZE");
            kVar.P = (byte) 3;
            if (!oVar.c()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }
}
