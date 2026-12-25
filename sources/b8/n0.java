package b8;

import b1.e2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final e2 f964a;

    /* renamed from: b, reason: collision with root package name */
    public final d1 f965b;

    /* renamed from: c, reason: collision with root package name */
    public final long f966c;

    /* renamed from: d, reason: collision with root package name */
    public final long f967d;

    public n0(e2 e2Var, d1 d1Var, long j7, long j9) {
        this.f964a = e2Var;
        this.f965b = d1Var;
        this.f966c = j7;
        this.f967d = j9;
    }

    public final j a(long j7) {
        byte[] d10 = this.f965b.d((this.f966c + j7) * 4, 4);
        return this.f964a.j(d1.l(d10, 0, 4, d10.length));
    }

    public final long b(int i10, byte[] bArr) {
        long j7 = 0;
        long j9 = this.f967d;
        while (j7 < j9) {
            long j10 = (j7 + j9) / 2;
            j a10 = a(j10);
            int i11 = a10.f919b;
            if (i11 != i10) {
                if (i11 < i10) {
                    j7 = 1 + j10;
                } else {
                    j9 = j10;
                }
            } else {
                byte[] bArr2 = a10.f921d;
                if (bArr2.length == 0) {
                    bArr2 = a10.f920c;
                }
                if (d1.e(bArr2, bArr) < 0) {
                    j7 = 1 + j10;
                } else {
                    j9 = j10;
                }
            }
        }
        return j7;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n0(e2 e2Var, d1 d1Var) {
        this(e2Var, d1Var, 0L, d1Var.h() / 4);
        s8.j.f("directory", e2Var);
    }
}
