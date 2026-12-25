package b8;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p {

    /* renamed from: h, reason: collision with root package name */
    public static final byte[] f970h = d8.l.l0(new byte[]{15, 13}, d1.v("Xapian Glass"));

    /* renamed from: a, reason: collision with root package name */
    public final d1 f971a;

    /* renamed from: b, reason: collision with root package name */
    public final q f972b;

    /* renamed from: c, reason: collision with root package name */
    public final q f973c;

    /* renamed from: d, reason: collision with root package name */
    public final long f974d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final long f975f;

    /* renamed from: g, reason: collision with root package name */
    public final o f976g = new o(0.75f, 16, true);

    public p(d1 d1Var) {
        boolean z3;
        this.f971a = d1Var;
        long j7 = 0;
        byte[] d10 = d1Var.d(0L, (int) Math.min(d1Var.h(), 2048L));
        byte[] bArr = f970h;
        if (d1.r(d10, bArr)) {
            a8.t0 t0Var = new a8.t0(d10, bArr.length + 18);
            t0Var.h();
            ArrayList arrayList = new ArrayList(6);
            int i10 = 0;
            for (int i11 = 6; i10 < i11; i11 = 6) {
                long h6 = t0Var.h();
                long h10 = t0Var.h();
                t0Var.h();
                long j9 = j7;
                long h11 = t0Var.h();
                t0Var.h();
                t0Var.e();
                if (1 <= h11 && h11 < 33) {
                    a8.t0 t0Var2 = t0Var;
                    long j10 = h10 >> 2;
                    if (j10 < 16) {
                        int i12 = (int) j10;
                        if ((h10 & 1) != j9) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        arrayList.add(new q(h6, i12, z3, ((int) h11) << 11));
                        i10++;
                        j7 = j9;
                        t0Var = t0Var2;
                    }
                }
                throw new a1("index header", (Exception) null);
            }
            a8.t0 t0Var3 = t0Var;
            this.f972b = (q) arrayList.get(0);
            this.f973c = (q) arrayList.get(1);
            this.f974d = t0Var3.h();
            t0Var3.h();
            this.e = t0Var3.h();
            t0Var3.h();
            t0Var3.h();
            t0Var3.h();
            this.f975f = t0Var3.h();
            return;
        }
        throw new a1("index header", (Exception) null);
    }

    public final byte[] a(long j7, q qVar, int i10) {
        byte[] bArr;
        s8.j.f("table", qVar);
        synchronized (this.f976g) {
            bArr = (byte[]) this.f976g.get(Long.valueOf(j7));
        }
        if (bArr != null) {
            if (bArr[4] == i10) {
                return bArr;
            }
            throw new a1("index block", (Exception) null);
        }
        d1 d1Var = this.f971a;
        int i11 = qVar.f983d;
        byte[] d10 = d1Var.d(i11 * j7, i11);
        int a10 = d1.a(9, d10);
        if (d10[4] == i10 && a10 >= 11 && a10 <= d10.length && a10 % 2 == 1) {
            synchronized (this.f976g) {
                this.f976g.put(Long.valueOf(j7), d10);
            }
            return d10;
        }
        throw new a1("index block", (Exception) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String b(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 2
            r1 = 0
            byte[] r0 = new byte[r0]     // Catch: b8.a1 -> L29
            r0 = {x0034: FILL_ARRAY_DATA , data: [0, -64} // fill-array     // Catch: b8.a1 -> L29
            byte[] r4 = b8.d1.v(r4)     // Catch: b8.a1 -> L29
            byte[] r4 = d8.l.l0(r0, r4)     // Catch: b8.a1 -> L29
            b8.q r0 = r3.f972b     // Catch: b8.a1 -> L29
            b8.n r2 = new b8.n     // Catch: b8.a1 -> L29
            r2.<init>(r3, r0)     // Catch: b8.a1 -> L29
            boolean r3 = r2.e(r4)     // Catch: b8.a1 -> L29
            if (r3 == 0) goto L29
            byte[] r3 = r2.f960f     // Catch: b8.a1 -> L29
            boolean r3 = java.util.Arrays.equals(r3, r4)     // Catch: b8.a1 -> L29
            if (r3 == 0) goto L29
            byte[] r3 = r2.g()     // Catch: b8.a1 -> L29
            goto L2a
        L29:
            r3 = r1
        L2a:
            if (r3 == 0) goto L32
            int r4 = r3.length
            r0 = 0
            java.lang.String r1 = b8.d1.g(r3, r0, r4)
        L32:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.p.b(java.lang.String):java.lang.String");
    }
}
