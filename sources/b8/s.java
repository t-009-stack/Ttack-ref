package b8;

import java.io.IOException;
import java.util.Iterator;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final int f993a;

    /* renamed from: b, reason: collision with root package name */
    public final int f994b;

    /* renamed from: c, reason: collision with root package name */
    public final long f995c;

    /* renamed from: d, reason: collision with root package name */
    public final long f996d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final long f997f;

    /* renamed from: g, reason: collision with root package name */
    public final long f998g;

    /* renamed from: h, reason: collision with root package name */
    public final long f999h;

    /* renamed from: i, reason: collision with root package name */
    public final Long f1000i;

    public s(m mVar) {
        Long valueOf;
        long j7;
        long j9 = mVar.T;
        byte[] e = mVar.e(0L, 80);
        if (d1.l(e, 0, 4, e.length) == 72173914) {
            if (e.length == 80) {
                int l10 = (int) d1.l(e, 4, 2, e.length);
                this.f993a = l10;
                this.f994b = (int) d1.l(e, 6, 2, e.length);
                if (l10 != 5 && l10 != 6) {
                    throw new IOException(d1.b("This book uses format {0}, which Hardtack can't read.", String.valueOf(l10)), null);
                }
                new UUID(a(8, e), a(16, e));
                long l11 = d1.l(e, 24, 4, e.length);
                this.f995c = l11;
                long l12 = d1.l(e, 28, 4, e.length);
                this.f996d = l12;
                long l13 = d1.l(e, 64, 4, e.length);
                if (l13 == 4294967295L) {
                    valueOf = null;
                } else {
                    valueOf = Long.valueOf(l13);
                }
                this.f1000i = valueOf;
                long l14 = d1.l(e, 32, 8, e.length);
                this.e = l14;
                this.f997f = d1.l(e, 40, 8, e.length);
                long l15 = d1.l(e, 48, 8, e.length);
                this.f998g = l15;
                long l16 = d1.l(e, 56, 8, e.length);
                this.f999h = l16;
                long l17 = d1.l(e, 72, 8, e.length);
                if (l14 >= 0 && l15 >= 0 && l16 >= 0 && l17 >= 0) {
                    if (l17 == 0) {
                        j7 = 0;
                    } else {
                        j7 = l17 + 16;
                    }
                    for (c8.j jVar : z.c.K(new c8.j(Long.valueOf(l14), Long.valueOf(l11)), new c8.j(Long.valueOf(l15), Long.valueOf(l12)))) {
                        long longValue = (((Number) jVar.Q).longValue() * 8) + ((Number) jVar.P).longValue();
                        if (longValue >= 0) {
                            j7 = Math.max(j7, longValue);
                        } else {
                            throw new a1("header", (Exception) null);
                        }
                    }
                    if (j7 <= j9) {
                        long j10 = this.f999h;
                        if (j10 < j9) {
                            if (j10 >= 72) {
                                return;
                            } else {
                                throw new a1("header", (Exception) null);
                            }
                        }
                    }
                    throw new a1(3);
                }
                throw new a1("header", (Exception) null);
            }
            throw new a1(3);
        }
        throw new a1(2);
    }

    public static final long a(int i10, byte[] bArr) {
        Iterator it = f2.e.T(i10, i10 + 8).iterator();
        long j7 = 0;
        while (true) {
            if (((x8.c) it).R) {
                j7 = (j7 << 8) | (bArr[r2.nextInt()] & 255);
            } else {
                return j7;
            }
        }
    }

    public final boolean b() {
        int i10 = this.f993a;
        if (i10 > 6 || (i10 == 6 && this.f994b >= 1)) {
            return true;
        }
        return false;
    }
}
