package ba;

import com.github.luben.zstd.BuildConfig;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t implements Closeable {
    public static final Logger S;
    public final ha.h P;
    public final s Q;
    public final c R;

    static {
        Logger logger = Logger.getLogger(f.class.getName());
        s8.j.e("getLogger(Http2::class.java.name)", logger);
        S = logger;
    }

    public t(ha.o oVar) {
        s8.j.f("source", oVar);
        this.P = oVar;
        s sVar = new s(oVar);
        this.Q = sVar;
        this.R = new c(sVar);
    }

    public final boolean c(boolean z3, k kVar) {
        int i10;
        int readInt;
        int i11;
        Object[] array;
        String h6;
        int i12 = 0;
        try {
            this.P.B(9L);
            int r4 = v9.b.r(this.P);
            if (r4 <= 16384) {
                int readByte = this.P.readByte() & 255;
                byte readByte2 = this.P.readByte();
                int i13 = readByte2 & 255;
                int readInt2 = this.P.readInt();
                int i14 = readInt2 & Integer.MAX_VALUE;
                Logger logger = S;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(f.a(true, i14, r4, readByte, i13));
                }
                if (z3 && readByte != 4) {
                    StringBuilder sb2 = new StringBuilder("Expected a SETTINGS frame but was ");
                    String[] strArr = f.f1096b;
                    if (readByte < strArr.length) {
                        h6 = strArr[readByte];
                    } else {
                        h6 = v9.b.h("0x%02x", Integer.valueOf(readByte));
                    }
                    sb2.append(h6);
                    throw new IOException(sb2.toString());
                }
                int i15 = 2;
                switch (readByte) {
                    case 0:
                        e(kVar, r4, i13, i14);
                        return true;
                    case BuildConfig.VERSION_CODE /* 1 */:
                        j(kVar, r4, i13, i14);
                        return true;
                    case org.maplibre.android.log.Logger.VERBOSE /* 2 */:
                        if (r4 == 5) {
                            if (i14 != 0) {
                                ha.h hVar = this.P;
                                hVar.readInt();
                                hVar.readByte();
                                return true;
                            }
                            throw new IOException("TYPE_PRIORITY streamId == 0");
                        }
                        throw new IOException(e2.a.h(r4, "TYPE_PRIORITY length: ", " != 5"));
                    case org.maplibre.android.log.Logger.DEBUG /* 3 */:
                        if (r4 == 4) {
                            if (i14 != 0) {
                                int readInt3 = this.P.readInt();
                                int[] k10 = s.y.k(14);
                                int length = k10.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 < length) {
                                        int i17 = k10[i16];
                                        if (s.y.h(i17) == readInt3) {
                                            i10 = i17;
                                        } else {
                                            i16++;
                                        }
                                    } else {
                                        i10 = 0;
                                    }
                                }
                                if (i10 != 0) {
                                    p pVar = (p) kVar.R;
                                    if (i14 != 0 && (readInt2 & 1) == 0) {
                                        i12 = 1;
                                    }
                                    if (i12 != 0) {
                                        pVar.X.c(new j(pVar.R + '[' + i14 + "] onReset", pVar, i14, i10, 1), 0L);
                                        return true;
                                    }
                                    x g5 = pVar.g(i14);
                                    if (g5 == null) {
                                        return true;
                                    }
                                    g5.j(i10);
                                    return true;
                                }
                                throw new IOException(s.y.c(readInt3, "TYPE_RST_STREAM unexpected error code: "));
                            }
                            throw new IOException("TYPE_RST_STREAM streamId == 0");
                        }
                        throw new IOException(e2.a.h(r4, "TYPE_RST_STREAM length: ", " != 4"));
                    case org.maplibre.android.log.Logger.INFO /* 4 */:
                        ha.h hVar2 = this.P;
                        if (i14 == 0) {
                            if ((readByte2 & 1) != 0) {
                                if (r4 != 0) {
                                    throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                                }
                            } else {
                                if (r4 % 6 == 0) {
                                    b0 b0Var = new b0();
                                    x8.b P = f2.e.P(f2.e.T(0, r4), 6);
                                    int i18 = P.P;
                                    int i19 = P.Q;
                                    int i20 = P.R;
                                    if ((i20 > 0 && i18 <= i19) || (i20 < 0 && i19 <= i18)) {
                                        while (true) {
                                            short readShort = hVar2.readShort();
                                            byte[] bArr = v9.b.f9108a;
                                            int i21 = readShort & 65535;
                                            readInt = hVar2.readInt();
                                            if (i21 != 2) {
                                                if (i21 != 3) {
                                                    if (i21 != 4) {
                                                        if (i21 == 5 && (readInt < 16384 || readInt > 16777215)) {
                                                        }
                                                    } else if (readInt >= 0) {
                                                        i21 = 7;
                                                    } else {
                                                        throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                                    }
                                                } else {
                                                    i21 = 4;
                                                }
                                            } else if (readInt != 0 && readInt != 1) {
                                                throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                            }
                                            b0Var.c(i21, readInt);
                                            if (i18 != i19) {
                                                i18 += i20;
                                            }
                                        }
                                        throw new IOException(s.y.c(readInt, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                                    }
                                    p pVar2 = (p) kVar.R;
                                    pVar2.W.c(new i(a1.a.p(new StringBuilder(), pVar2.R, " applyAndAckSettings"), kVar, b0Var, i15), 0L);
                                    return true;
                                }
                                throw new IOException(s.y.c(r4, "TYPE_SETTINGS length % 6 != 0: "));
                            }
                        } else {
                            throw new IOException("TYPE_SETTINGS streamId != 0");
                        }
                        break;
                    case 5:
                        l(kVar, r4, i13, i14);
                        return true;
                    case 6:
                        if (r4 == 8) {
                            if (i14 == 0) {
                                int readInt4 = this.P.readInt();
                                int readInt5 = this.P.readInt();
                                if ((readByte2 & 1) != 0) {
                                    i12 = 1;
                                }
                                if (i12 != 0) {
                                    p pVar3 = (p) kVar.R;
                                    synchronized (pVar3) {
                                        try {
                                            if (readInt4 != 1) {
                                                if (readInt4 != 2) {
                                                    if (readInt4 == 3) {
                                                        pVar3.notifyAll();
                                                    }
                                                } else {
                                                    pVar3.f1116c0++;
                                                }
                                            } else {
                                                pVar3.f1114a0++;
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    return true;
                                }
                                ((p) kVar.R).W.c(new j(a1.a.p(new StringBuilder(), ((p) kVar.R).R, " ping"), (p) kVar.R, readInt4, readInt5, 0), 0L);
                                return true;
                            }
                            throw new IOException("TYPE_PING streamId != 0");
                        }
                        throw new IOException(s.y.c(r4, "TYPE_PING length != 8: "));
                    case 7:
                        if (r4 >= 8) {
                            if (i14 == 0) {
                                int readInt6 = this.P.readInt();
                                int readInt7 = this.P.readInt();
                                int i22 = r4 - 8;
                                int[] k11 = s.y.k(14);
                                int length2 = k11.length;
                                int i23 = 0;
                                while (true) {
                                    if (i23 < length2) {
                                        i11 = k11[i23];
                                        if (s.y.h(i11) != readInt7) {
                                            i23++;
                                        }
                                    } else {
                                        i11 = 0;
                                    }
                                }
                                if (i11 != 0) {
                                    ha.i iVar = ha.i.S;
                                    if (i22 > 0) {
                                        iVar = this.P.i(i22);
                                    }
                                    s8.j.f("debugData", iVar);
                                    iVar.a();
                                    p pVar4 = (p) kVar.R;
                                    synchronized (pVar4) {
                                        array = pVar4.Q.values().toArray(new x[0]);
                                        pVar4.U = true;
                                    }
                                    x[] xVarArr = (x[]) array;
                                    int length3 = xVarArr.length;
                                    while (i12 < length3) {
                                        x xVar = xVarArr[i12];
                                        if (xVar.f1136a > readInt6 && xVar.g()) {
                                            xVar.j(8);
                                            ((p) kVar.R).g(xVar.f1136a);
                                        }
                                        i12++;
                                    }
                                    break;
                                } else {
                                    throw new IOException(s.y.c(readInt7, "TYPE_GOAWAY unexpected error code: "));
                                }
                            } else {
                                throw new IOException("TYPE_GOAWAY streamId != 0");
                            }
                        } else {
                            throw new IOException(s.y.c(r4, "TYPE_GOAWAY length < 8: "));
                        }
                    case 8:
                        if (r4 == 4) {
                            long readInt8 = 2147483647L & this.P.readInt();
                            if (readInt8 != 0) {
                                if (i14 == 0) {
                                    p pVar5 = (p) kVar.R;
                                    synchronized (pVar5) {
                                        pVar5.f1123j0 += readInt8;
                                        pVar5.notifyAll();
                                    }
                                    return true;
                                }
                                x e = ((p) kVar.R).e(i14);
                                if (e != null) {
                                    synchronized (e) {
                                        e.f1140f += readInt8;
                                        if (readInt8 > 0) {
                                            e.notifyAll();
                                        }
                                    }
                                    return true;
                                }
                            } else {
                                throw new IOException("windowSizeIncrement was 0");
                            }
                        } else {
                            throw new IOException(s.y.c(r4, "TYPE_WINDOW_UPDATE length !=4: "));
                        }
                        break;
                    default:
                        this.P.skip(r4);
                        return true;
                }
                return true;
            }
            throw new IOException(s.y.c(r4, "FRAME_SIZE_ERROR: "));
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.P.close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [ha.f, java.lang.Object] */
    public final void e(k kVar, int i10, int i11, int i12) {
        boolean z3;
        int i13;
        boolean z10;
        boolean z11;
        long j7;
        boolean z12;
        boolean z13;
        if (i12 != 0) {
            if ((i11 & 1) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((i11 & 32) == 0) {
                if ((i11 & 8) != 0) {
                    byte readByte = this.P.readByte();
                    byte[] bArr = v9.b.f9108a;
                    i13 = readByte & 255;
                } else {
                    i13 = 0;
                }
                int a10 = r.a(i10, i11, i13);
                ha.h hVar = this.P;
                s8.j.f("source", hVar);
                p pVar = (p) kVar.R;
                long j9 = 0;
                if (i12 != 0 && (i12 & 1) == 0) {
                    ?? obj = new Object();
                    long j10 = a10;
                    hVar.B(j10);
                    hVar.s(obj, j10);
                    pVar.X.c(new l(pVar.R + '[' + i12 + "] onData", pVar, i12, obj, a10, z3), 0L);
                } else {
                    x e = pVar.e(i12);
                    if (e == null) {
                        ((p) kVar.R).n(i12, 2);
                        long j11 = a10;
                        ((p) kVar.R).l(j11);
                        hVar.skip(j11);
                    } else {
                        byte[] bArr2 = v9.b.f9108a;
                        v vVar = e.f1143i;
                        long j12 = a10;
                        vVar.getClass();
                        long j13 = j12;
                        while (true) {
                            if (j13 > j9) {
                                synchronized (vVar.U) {
                                    z11 = vVar.Q;
                                    j7 = j9;
                                    z10 = z3;
                                    if (vVar.S.Q + j13 > vVar.P) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                }
                                if (z12) {
                                    hVar.skip(j13);
                                    vVar.U.e(4);
                                    break;
                                }
                                if (z11) {
                                    hVar.skip(j13);
                                    break;
                                }
                                long s10 = hVar.s(vVar.R, j13);
                                if (s10 != -1) {
                                    j13 -= s10;
                                    x xVar = vVar.U;
                                    synchronized (xVar) {
                                        try {
                                            if (vVar.T) {
                                                ha.f fVar = vVar.R;
                                                fVar.skip(fVar.Q);
                                            } else {
                                                ha.f fVar2 = vVar.S;
                                                if (fVar2.Q == j7) {
                                                    z13 = true;
                                                } else {
                                                    z13 = false;
                                                }
                                                fVar2.y(vVar.R);
                                                if (z13) {
                                                    xVar.notifyAll();
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    j9 = j7;
                                    z3 = z10;
                                } else {
                                    throw new EOFException();
                                }
                            } else {
                                z10 = z3;
                                x xVar2 = vVar.U;
                                byte[] bArr3 = v9.b.f9108a;
                                xVar2.f1137b.l(j12);
                                break;
                            }
                        }
                        if (z10) {
                            e.i(v9.b.f9109b, true);
                        }
                    }
                }
                this.P.skip(i13);
                return;
            }
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
    }

    public final List g(int i10, int i11, int i12, int i13) {
        s sVar = this.Q;
        sVar.T = i10;
        sVar.Q = i10;
        sVar.U = i11;
        sVar.R = i12;
        sVar.S = i13;
        c cVar = this.R;
        ha.o oVar = cVar.f1082c;
        ArrayList arrayList = cVar.f1081b;
        while (!oVar.c()) {
            byte readByte = oVar.readByte();
            byte[] bArr = v9.b.f9108a;
            int i14 = readByte & 255;
            if (i14 != 128) {
                if ((readByte & 128) == 128) {
                    int e = cVar.e(i14, 127);
                    int i15 = e - 1;
                    if (i15 >= 0) {
                        b[] bVarArr = e.f1093a;
                        if (i15 <= bVarArr.length - 1) {
                            arrayList.add(bVarArr[i15]);
                        }
                    }
                    int length = cVar.e + 1 + (i15 - e.f1093a.length);
                    if (length >= 0) {
                        b[] bVarArr2 = cVar.f1083d;
                        if (length < bVarArr2.length) {
                            b bVar = bVarArr2[length];
                            s8.j.c(bVar);
                            arrayList.add(bVar);
                        }
                    }
                    throw new IOException(s.y.c(e, "Header index too large "));
                }
                if (i14 == 64) {
                    b[] bVarArr3 = e.f1093a;
                    ha.i d10 = cVar.d();
                    e.a(d10);
                    cVar.c(new b(d10, cVar.d()));
                } else if ((readByte & 64) == 64) {
                    cVar.c(new b(cVar.b(cVar.e(i14, 63) - 1), cVar.d()));
                } else if ((readByte & 32) == 32) {
                    int e10 = cVar.e(i14, 31);
                    cVar.f1080a = e10;
                    if (e10 >= 0 && e10 <= 4096) {
                        int i16 = cVar.f1085g;
                        if (e10 < i16) {
                            if (e10 == 0) {
                                d8.l.b0(r5, 0, cVar.f1083d.length);
                                cVar.e = cVar.f1083d.length - 1;
                                cVar.f1084f = 0;
                                cVar.f1085g = 0;
                            } else {
                                cVar.a(i16 - e10);
                            }
                        }
                    } else {
                        throw new IOException("Invalid dynamic table size update " + cVar.f1080a);
                    }
                } else if (i14 != 16 && i14 != 0) {
                    arrayList.add(new b(cVar.b(cVar.e(i14, 15) - 1), cVar.d()));
                } else {
                    b[] bVarArr4 = e.f1093a;
                    ha.i d11 = cVar.d();
                    e.a(d11);
                    arrayList.add(new b(d11, cVar.d()));
                }
            } else {
                throw new IOException("index == 0");
            }
        }
        List H0 = d8.o.H0(arrayList);
        arrayList.clear();
        return H0;
    }

    public final void j(k kVar, int i10, int i11, int i12) {
        boolean z3;
        if (i12 != 0) {
            int i13 = 0;
            int i14 = 1;
            if ((i11 & 1) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((i11 & 8) != 0) {
                byte readByte = this.P.readByte();
                byte[] bArr = v9.b.f9108a;
                i13 = readByte & 255;
            }
            if ((i11 & 32) != 0) {
                ha.h hVar = this.P;
                hVar.readInt();
                hVar.readByte();
                byte[] bArr2 = v9.b.f9108a;
                i10 -= 5;
            }
            List g5 = g(r.a(i10, i11, i13), i13, i11, i12);
            p pVar = (p) kVar.R;
            if (i12 != 0 && (i12 & 1) == 0) {
                pVar.X.c(new m(pVar.R + '[' + i12 + "] onHeaders", pVar, i12, g5, z3), 0L);
                return;
            }
            synchronized (pVar) {
                x e = pVar.e(i12);
                if (e == null) {
                    if (pVar.U) {
                        return;
                    }
                    if (i12 <= pVar.S) {
                        return;
                    }
                    if (i12 % 2 == pVar.T % 2) {
                        return;
                    }
                    x xVar = new x(i12, pVar, false, z3, v9.b.t(g5));
                    pVar.S = i12;
                    pVar.Q.put(Integer.valueOf(i12), xVar);
                    pVar.V.e().c(new i(pVar.R + '[' + i12 + "] onStream", pVar, xVar, i14), 0L);
                    return;
                }
                e.i(v9.b.t(g5), z3);
                return;
            }
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
    }

    public final void l(k kVar, int i10, int i11, int i12) {
        int i13;
        if (i12 != 0) {
            if ((i11 & 8) != 0) {
                byte readByte = this.P.readByte();
                byte[] bArr = v9.b.f9108a;
                i13 = readByte & 255;
            } else {
                i13 = 0;
            }
            int readInt = this.P.readInt() & Integer.MAX_VALUE;
            List g5 = g(r.a(i10 - 4, i11, i13), i13, i11, i12);
            p pVar = (p) kVar.R;
            synchronized (pVar) {
                if (pVar.f1127n0.contains(Integer.valueOf(readInt))) {
                    pVar.n(readInt, 2);
                    return;
                }
                pVar.f1127n0.add(Integer.valueOf(readInt));
                pVar.X.c(new m(pVar.R + '[' + readInt + "] onRequest", pVar, readInt, g5), 0L);
                return;
            }
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
    }
}
