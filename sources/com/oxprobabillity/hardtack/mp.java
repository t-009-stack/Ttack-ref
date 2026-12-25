package com.oxprobabillity.hardtack;

import java.io.InputStream;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class mp extends InputStream {
    public final b8.y0 P;
    public final String Q;
    public final long R;
    public long S;
    public byte[] T;
    public long U;

    public mp(b8.y0 y0Var, String str, long j7) {
        s8.j.f("path", str);
        this.P = y0Var;
        this.Q = str;
        this.R = j7;
        this.T = new byte[0];
    }

    @Override // java.io.InputStream
    public final int available() {
        return (int) Math.min(this.R - this.S, 2147483647L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c() {
        x8.g eVar;
        byte[] bArr;
        long j7 = this.S;
        long j9 = this.R;
        if (j7 < j9) {
            long j10 = this.U;
            if (j7 < j10 || j7 >= j10 + this.T.length) {
                this.U = j7;
                long min = Math.min(j9, 1048576 + j7);
                if (min <= Long.MIN_VALUE) {
                    eVar = x8.g.S;
                } else {
                    eVar = new x8.e(j7, min - 1);
                }
                b8.y0 y0Var = this.P;
                y0Var.getClass();
                String str = this.Q;
                s8.j.f("path", str);
                s8.j.f("range", eVar);
                b8.j m10 = y0Var.m(str);
                if (m10 != null) {
                    bArr = y0Var.j(m10, eVar);
                } else {
                    bArr = null;
                }
                if (bArr != null) {
                    this.T = bArr;
                    if (bArr.length == 0) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (!c()) {
            return -1;
        }
        byte[] bArr = this.T;
        long j7 = this.S;
        this.S = 1 + j7;
        return bArr[(int) (j7 - this.U)] & 255;
    }

    @Override // java.io.InputStream
    public final long skip(long j7) {
        long m10 = f2.e.m(j7, 0L, this.R - this.S);
        this.S += m10;
        return m10;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        s8.j.f("b", bArr);
        if (i11 == 0) {
            return 0;
        }
        if (!c()) {
            return -1;
        }
        int i12 = (int) (this.S - this.U);
        int min = Math.min(i11, this.T.length - i12);
        System.arraycopy(this.T, i12, bArr, i10, min);
        this.S += min;
        return min;
    }
}
