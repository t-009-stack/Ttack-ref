package ha;

import com.oxprobabillity.hardtack.u0;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o implements h {
    public final u P;
    public final f Q;
    public boolean R;

    /* JADX WARN: Type inference failed for: r2v1, types: [ha.f, java.lang.Object] */
    public o(u uVar) {
        s8.j.f("source", uVar);
        this.P = uVar;
        this.Q = new Object();
    }

    @Override // ha.h
    public final void B(long j7) {
        if (j(j7)) {
        } else {
            throw new EOFException();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        if (r0 == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
    
        z.c.d(16);
        z.c.d(16);
        r0 = java.lang.Integer.toString(r2, 16);
        s8.j.e("toString(this, checkRadix(radix))", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        throw new java.lang.NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(r0));
     */
    @Override // ha.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long F() {
        /*
            r6 = this;
            r0 = 1
            r6.B(r0)
            r0 = 0
        L6:
            int r1 = r0 + 1
            long r2 = (long) r1
            boolean r2 = r6.j(r2)
            ha.f r3 = r6.Q
            if (r2 == 0) goto L51
            long r4 = (long) r0
            byte r2 = r3.g(r4)
            r4 = 48
            if (r2 < r4) goto L1e
            r4 = 57
            if (r2 <= r4) goto L2f
        L1e:
            r4 = 97
            if (r2 < r4) goto L26
            r4 = 102(0x66, float:1.43E-43)
            if (r2 <= r4) goto L2f
        L26:
            r4 = 65
            if (r2 < r4) goto L31
            r4 = 70
            if (r2 <= r4) goto L2f
            goto L31
        L2f:
            r0 = r1
            goto L6
        L31:
            if (r0 == 0) goto L34
            goto L51
        L34:
            java.lang.NumberFormatException r6 = new java.lang.NumberFormatException
            r0 = 16
            z.c.d(r0)
            z.c.d(r0)
            java.lang.String r0 = java.lang.Integer.toString(r2, r0)
            java.lang.String r1 = "toString(this, checkRadix(radix))"
            s8.j.e(r1, r0)
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r0 = r1.concat(r0)
            r6.<init>(r0)
            throw r6
        L51:
            long r0 = r3.F()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.o.F():long");
    }

    @Override // ha.h
    public final InputStream H() {
        return new u0(this, 2);
    }

    public final boolean c() {
        if (!this.R) {
            f fVar = this.Q;
            if (fVar.e() && this.P.s(fVar, 8192L) == -1) {
                return true;
            }
            return false;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (!this.R) {
            this.R = true;
            this.P.close();
            f fVar = this.Q;
            fVar.skip(fVar.Q);
        }
    }

    @Override // ha.u
    public final w d() {
        return this.P.d();
    }

    public final long e(byte b10, long j7, long j9) {
        if (!this.R) {
            if (0 <= j9) {
                long j10 = 0;
                while (j10 < j9) {
                    f fVar = this.Q;
                    byte b11 = b10;
                    long j11 = j9;
                    long j12 = fVar.j(b11, j10, j11);
                    if (j12 != -1) {
                        return j12;
                    }
                    long j13 = fVar.Q;
                    if (j13 >= j11 || this.P.s(fVar, 8192L) == -1) {
                        break;
                    }
                    j10 = Math.max(j10, j13);
                    b10 = b11;
                    j9 = j11;
                }
                return -1L;
            }
            throw new IllegalArgumentException(("fromIndex=0 toIndex=" + j9).toString());
        }
        throw new IllegalStateException("closed");
    }

    public final int g() {
        B(4L);
        int readInt = this.Q.readInt();
        return ((readInt & 255) << 24) | (((-16777216) & readInt) >>> 24) | ((16711680 & readInt) >>> 8) | ((65280 & readInt) << 8);
    }

    @Override // ha.h
    public final i i(long j7) {
        B(j7);
        return this.Q.i(j7);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.R;
    }

    public final boolean j(long j7) {
        f fVar;
        if (j7 >= 0) {
            if (this.R) {
                throw new IllegalStateException("closed");
            }
            do {
                fVar = this.Q;
                if (fVar.Q >= j7) {
                    return true;
                }
            } while (this.P.s(fVar, 8192L) != -1);
            return false;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j7).toString());
    }

    @Override // ha.h
    public final String q() {
        return x(Long.MAX_VALUE);
    }

    @Override // ha.h
    public final byte[] r() {
        u uVar = this.P;
        f fVar = this.Q;
        fVar.y(uVar);
        return fVar.l(fVar.Q);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        s8.j.f("sink", byteBuffer);
        f fVar = this.Q;
        if (fVar.Q == 0 && this.P.s(fVar, 8192L) == -1) {
            return -1;
        }
        return fVar.read(byteBuffer);
    }

    @Override // ha.h
    public final byte readByte() {
        B(1L);
        return this.Q.readByte();
    }

    @Override // ha.h
    public final int readInt() {
        B(4L);
        return this.Q.readInt();
    }

    @Override // ha.h
    public final short readShort() {
        B(2L);
        return this.Q.readShort();
    }

    @Override // ha.u
    public final long s(f fVar, long j7) {
        s8.j.f("sink", fVar);
        if (j7 >= 0) {
            if (!this.R) {
                f fVar2 = this.Q;
                if (fVar2.Q == 0 && this.P.s(fVar2, 8192L) == -1) {
                    return -1L;
                }
                return fVar2.s(fVar, Math.min(j7, fVar2.Q));
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j7).toString());
    }

    @Override // ha.h
    public final void skip(long j7) {
        if (!this.R) {
            while (j7 > 0) {
                f fVar = this.Q;
                if (fVar.Q == 0 && this.P.s(fVar, 8192L) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j7, fVar.Q);
                fVar.skip(min);
                j7 -= min;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final String toString() {
        return "buffer(" + this.P + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [ha.f, java.lang.Object] */
    @Override // ha.h
    public final String x(long j7) {
        long j9;
        if (j7 >= 0) {
            if (j7 == Long.MAX_VALUE) {
                j9 = Long.MAX_VALUE;
            } else {
                j9 = j7 + 1;
            }
            long e = e((byte) 10, 0L, j9);
            f fVar = this.Q;
            if (e != -1) {
                return ia.a.a(fVar, e);
            }
            if (j9 < Long.MAX_VALUE && j(j9) && fVar.g(j9 - 1) == 13 && j(j9 + 1) && fVar.g(j9) == 10) {
                return ia.a.a(fVar, j9);
            }
            ?? obj = new Object();
            fVar.c(obj, 0L, Math.min(32, fVar.Q));
            throw new EOFException("\\n not found: limit=" + Math.min(fVar.Q, j7) + " content=" + obj.i(obj.Q).b() + (char) 8230);
        }
        throw new IllegalArgumentException(("limit < 0: " + j7).toString());
    }
}
