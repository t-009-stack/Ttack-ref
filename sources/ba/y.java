package ba;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y implements Closeable {
    public static final Logger U = Logger.getLogger(f.class.getName());
    public final ha.g P;
    public final ha.f Q;
    public int R;
    public boolean S;
    public final d T;

    /* JADX WARN: Type inference failed for: r2v1, types: [ha.f, java.lang.Object] */
    public y(ha.n nVar) {
        s8.j.f("sink", nVar);
        this.P = nVar;
        ?? obj = new Object();
        this.Q = obj;
        this.R = 16384;
        this.T = new d(obj);
    }

    public final synchronized void c(b0 b0Var) {
        int i10;
        try {
            s8.j.f("peerSettings", b0Var);
            if (!this.S) {
                int i11 = this.R;
                int i12 = b0Var.f1078a;
                if ((i12 & 32) != 0) {
                    i11 = b0Var.f1079b[5];
                }
                this.R = i11;
                int i13 = -1;
                if ((i12 & 2) != 0) {
                    i10 = b0Var.f1079b[1];
                } else {
                    i10 = -1;
                }
                if (i10 != -1) {
                    d dVar = this.T;
                    if ((i12 & 2) != 0) {
                        i13 = b0Var.f1079b[1];
                    }
                    dVar.getClass();
                    int min = Math.min(i13, 16384);
                    int i14 = dVar.f1089d;
                    if (i14 != min) {
                        if (min < i14) {
                            dVar.f1087b = Math.min(dVar.f1087b, min);
                        }
                        dVar.f1088c = true;
                        dVar.f1089d = min;
                        int i15 = dVar.f1092h;
                        if (min < i15) {
                            if (min == 0) {
                                b[] bVarArr = dVar.e;
                                d8.l.b0(bVarArr, 0, bVarArr.length);
                                dVar.f1090f = dVar.e.length - 1;
                                dVar.f1091g = 0;
                                dVar.f1092h = 0;
                            } else {
                                dVar.a(i15 - min);
                            }
                        }
                    }
                }
                g(0, 0, 4, 1);
                this.P.flush();
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.S = true;
        this.P.close();
    }

    public final synchronized void e(boolean z3, int i10, ha.f fVar, int i11) {
        if (!this.S) {
            g(i10, i11, 0, z3 ? 1 : 0);
            if (i11 > 0) {
                ha.g gVar = this.P;
                s8.j.c(fVar);
                gVar.w(fVar, i11);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void flush() {
        if (!this.S) {
            this.P.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final void g(int i10, int i11, int i12, int i13) {
        Level level = Level.FINE;
        Logger logger = U;
        if (logger.isLoggable(level)) {
            logger.fine(f.a(false, i10, i11, i12, i13));
        }
        if (i11 <= this.R) {
            if ((Integer.MIN_VALUE & i10) == 0) {
                byte[] bArr = v9.b.f9108a;
                ha.g gVar = this.P;
                s8.j.f("<this>", gVar);
                gVar.writeByte((i11 >>> 16) & 255);
                gVar.writeByte((i11 >>> 8) & 255);
                gVar.writeByte(i11 & 255);
                gVar.writeByte(i12 & 255);
                gVar.writeByte(i13 & 255);
                gVar.writeInt(i10 & Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException(s.y.c(i10, "reserved bit set: ").toString());
        }
        throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.R + ": " + i11).toString());
    }

    public final synchronized void j(byte[] bArr, int i10, int i11) {
        e2.a.q(i11, "errorCode");
        if (!this.S) {
            if (s.y.h(i11) != -1) {
                g(0, bArr.length + 8, 7, 0);
                this.P.writeInt(i10);
                this.P.writeInt(s.y.h(i11));
                if (bArr.length != 0) {
                    this.P.write(bArr);
                }
                this.P.flush();
            } else {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void l(boolean z3, int i10, ArrayList arrayList) {
        int i11;
        int i12;
        if (!this.S) {
            this.T.d(arrayList);
            long j7 = this.Q.Q;
            long min = Math.min(this.R, j7);
            if (j7 == min) {
                i11 = 4;
            } else {
                i11 = 0;
            }
            if (z3) {
                i11 |= 1;
            }
            g(i10, (int) min, 1, i11);
            this.P.w(this.Q, min);
            if (j7 > min) {
                long j9 = j7 - min;
                while (j9 > 0) {
                    long min2 = Math.min(this.R, j9);
                    j9 -= min2;
                    int i13 = (int) min2;
                    if (j9 == 0) {
                        i12 = 4;
                    } else {
                        i12 = 0;
                    }
                    g(i10, i13, 9, i12);
                    this.P.w(this.Q, min2);
                }
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void m(int i10, int i11, boolean z3) {
        if (!this.S) {
            g(0, 8, 6, z3 ? 1 : 0);
            this.P.writeInt(i10);
            this.P.writeInt(i11);
            this.P.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void n(int i10, int i11) {
        e2.a.q(i11, "errorCode");
        if (!this.S) {
            if (s.y.h(i11) != -1) {
                g(i10, 4, 3, 0);
                this.P.writeInt(s.y.h(i11));
                this.P.flush();
            } else {
                throw new IllegalArgumentException("Failed requirement.");
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void o(long j7, int i10) {
        if (!this.S) {
            if (j7 != 0 && j7 <= 2147483647L) {
                g(i10, 4, 8, 0);
                this.P.writeInt((int) j7);
                this.P.flush();
            } else {
                throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j7).toString());
            }
        } else {
            throw new IOException("closed");
        }
    }
}
