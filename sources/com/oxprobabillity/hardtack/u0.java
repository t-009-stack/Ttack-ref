package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u0 extends InputStream {
    public final /* synthetic */ int P;
    public final /* synthetic */ Closeable Q;

    public /* synthetic */ u0(Closeable closeable, int i10) {
        this.P = i10;
        this.Q = closeable;
    }

    @Override // java.io.InputStream
    public int available() {
        long min;
        switch (this.P) {
            case BuildConfig.VERSION_CODE /* 1 */:
                min = Math.min(((ha.f) this.Q).Q, Integer.MAX_VALUE);
                break;
            case Logger.VERBOSE /* 2 */:
                ha.o oVar = (ha.o) this.Q;
                if (!oVar.R) {
                    min = Math.min(oVar.Q.Q, Integer.MAX_VALUE);
                    break;
                } else {
                    throw new IOException("closed");
                }
            default:
                return super.available();
        }
        return (int) min;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.P) {
            case 0:
                ((RandomAccessFile) this.Q).close();
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                return;
            default:
                ((ha.o) this.Q).close();
                return;
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        switch (this.P) {
            case 0:
                return ((RandomAccessFile) this.Q).read();
            case BuildConfig.VERSION_CODE /* 1 */:
                ha.f fVar = (ha.f) this.Q;
                if (fVar.Q > 0) {
                    return fVar.readByte() & 255;
                }
                return -1;
            default:
                ha.o oVar = (ha.o) this.Q;
                ha.f fVar2 = oVar.Q;
                if (oVar.R) {
                    throw new IOException("closed");
                }
                if (fVar2.Q == 0 && oVar.P.s(fVar2, 8192L) == -1) {
                    return -1;
                }
                return fVar2.readByte() & 255;
        }
    }

    public String toString() {
        switch (this.P) {
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((ha.f) this.Q) + ".inputStream()";
            case Logger.VERBOSE /* 2 */:
                return ((ha.o) this.Q) + ".inputStream()";
            default:
                return super.toString();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        switch (this.P) {
            case 0:
                s8.j.f("b", bArr);
                return ((RandomAccessFile) this.Q).read(bArr, i10, i11);
            case BuildConfig.VERSION_CODE /* 1 */:
                s8.j.f("sink", bArr);
                return ((ha.f) this.Q).read(bArr, i10, i11);
            default:
                s8.j.f("data", bArr);
                ha.o oVar = (ha.o) this.Q;
                ha.f fVar = oVar.Q;
                if (!oVar.R) {
                    f2.g.o(bArr.length, i10, i11);
                    if (fVar.Q == 0 && oVar.P.s(fVar, 8192L) == -1) {
                        return -1;
                    }
                    return fVar.read(bArr, i10, i11);
                }
                throw new IOException("closed");
        }
    }

    private final void c() {
    }
}
