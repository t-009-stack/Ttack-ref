package ha;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n implements g {
    public final s P;
    public final f Q;
    public boolean R;

    /* JADX WARN: Type inference failed for: r2v1, types: [ha.f, java.lang.Object] */
    public n(s sVar) {
        s8.j.f("sink", sVar);
        this.P = sVar;
        this.Q = new Object();
    }

    @Override // ha.g
    public final g D(String str) {
        s8.j.f("string", str);
        if (!this.R) {
            this.Q.I(str);
            c();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    public final g c() {
        if (!this.R) {
            f fVar = this.Q;
            long j7 = fVar.Q;
            if (j7 == 0) {
                j7 = 0;
            } else {
                p pVar = fVar.P;
                s8.j.c(pVar);
                p pVar2 = pVar.f4519g;
                s8.j.c(pVar2);
                if (pVar2.f4516c < 8192 && pVar2.e) {
                    j7 -= r6 - pVar2.f4515b;
                }
            }
            if (j7 > 0) {
                this.P.w(fVar, j7);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // ha.s, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        s sVar = this.P;
        if (!this.R) {
            try {
                f fVar = this.Q;
                long j7 = fVar.Q;
                if (j7 > 0) {
                    sVar.w(fVar, j7);
                }
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                sVar.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            this.R = true;
            if (th != null) {
                throw th;
            }
        }
    }

    @Override // ha.s
    public final w d() {
        return this.P.d();
    }

    @Override // ha.g, ha.s, java.io.Flushable
    public final void flush() {
        if (!this.R) {
            f fVar = this.Q;
            long j7 = fVar.Q;
            s sVar = this.P;
            if (j7 > 0) {
                sVar.w(fVar, j7);
            }
            sVar.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // ha.g
    public final g h(long j7) {
        if (!this.R) {
            this.Q.A(j7);
            c();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.R;
    }

    @Override // ha.g
    public final g t(i iVar) {
        s8.j.f("byteString", iVar);
        if (!this.R) {
            this.Q.v(iVar);
            c();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    public final String toString() {
        return "buffer(" + this.P + ')';
    }

    @Override // ha.s
    public final void w(f fVar, long j7) {
        s8.j.f("source", fVar);
        if (!this.R) {
            this.Q.w(fVar, j7);
            c();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        s8.j.f("source", byteBuffer);
        if (!this.R) {
            int write = this.Q.write(byteBuffer);
            c();
            return write;
        }
        throw new IllegalStateException("closed");
    }

    @Override // ha.g
    public final g writeByte(int i10) {
        if (!this.R) {
            this.Q.z(i10);
            c();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // ha.g
    public final g writeInt(int i10) {
        if (!this.R) {
            this.Q.C(i10);
            c();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // ha.g
    public final g writeShort(int i10) {
        if (!this.R) {
            this.Q.E(i10);
            c();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // ha.g
    public final g write(byte[] bArr) {
        if (!this.R) {
            this.Q.u(bArr.length, bArr);
            c();
            return this;
        }
        throw new IllegalStateException("closed");
    }
}
