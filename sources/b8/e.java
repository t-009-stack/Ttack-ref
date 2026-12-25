package b8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final m f891a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f892b;

    /* renamed from: c, reason: collision with root package name */
    public final long f893c;

    /* renamed from: d, reason: collision with root package name */
    public final int f894d;
    public final x e;

    /* renamed from: f, reason: collision with root package name */
    public final long f895f;

    /* renamed from: g, reason: collision with root package name */
    public final long f896g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f897h;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b A[Catch: all -> 0x0065, TryCatch #0 {all -> 0x0065, blocks: (B:22:0x0061, B:31:0x006b, B:32:0x007a, B:35:0x0085, B:37:0x008b, B:39:0x0093, B:43:0x00a7, B:45:0x00b0, B:48:0x00b4, B:49:0x00bb, B:50:0x00bc, B:51:0x00c1, B:52:0x00c2, B:54:0x00ca, B:55:0x00cf, B:57:0x00d0, B:58:0x00d5, B:59:0x0070), top: B:21:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0070 A[Catch: all -> 0x0065, TryCatch #0 {all -> 0x0065, blocks: (B:22:0x0061, B:31:0x006b, B:32:0x007a, B:35:0x0085, B:37:0x008b, B:39:0x0093, B:43:0x00a7, B:45:0x00b0, B:48:0x00b4, B:49:0x00bb, B:50:0x00bc, B:51:0x00c1, B:52:0x00c2, B:54:0x00ca, B:55:0x00cf, B:57:0x00d0, B:58:0x00d5, B:59:0x0070), top: B:21:0x0061 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e(long r21, b8.m r23) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.e.<init>(long, b8.m):void");
    }

    public final k a(long j7) {
        long l10;
        long j9;
        long j10;
        if (j7 >= 0 && j7 < this.f896g) {
            int i10 = this.f894d;
            x xVar = this.e;
            if (xVar != null) {
                long j11 = i10;
                j9 = xVar.b(j7 * j11, i10);
                l10 = xVar.b((j7 + 1) * j11, i10);
                j10 = xVar.f1041i;
            } else {
                long j12 = i10;
                long j13 = this.f893c;
                m mVar = this.f891a;
                byte[] c10 = mVar.c((j7 * j12) + j13, j12 * 2);
                long l11 = d1.l(c10, 0, i10, c10.length);
                l10 = d1.l(c10, i10, i10, c10.length);
                j9 = l11;
                j10 = mVar.T - j13;
            }
            if (j9 >= this.f895f && j9 <= l10 && l10 <= j10) {
                return new k(j9, l10 - j9);
            }
            throw new a1("blob offsets", (Exception) null);
        }
        throw new a1("blob number", (Exception) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006a A[Catch: all -> 0x0029, TRY_LEAVE, TryCatch #1 {all -> 0x0029, blocks: (B:4:0x0003, B:6:0x000d, B:9:0x0025, B:10:0x001d, B:11:0x002c, B:13:0x0030, B:27:0x0066, B:29:0x006a, B:35:0x0073, B:37:0x0077, B:38:0x007c, B:19:0x003d, B:23:0x0050, B:26:0x0058, B:32:0x0064), top: B:3:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] b(long r11, x8.g r13) {
        /*
            r10 = this;
            java.lang.Object r1 = r10.f892b
            monitor-enter(r1)
            b8.k r11 = r10.a(r11)     // Catch: java.lang.Throwable -> L29
            long r2 = r11.f947a     // Catch: java.lang.Throwable -> L29
            long r8 = r11.f948b     // Catch: java.lang.Throwable -> L29
            if (r13 == 0) goto L2c
            long r4 = r13.P     // Catch: java.lang.Throwable -> L29
            r6 = 0
            long r11 = f2.e.m(r4, r6, r8)     // Catch: java.lang.Throwable -> L29
            long r4 = r13.Q     // Catch: java.lang.Throwable -> L29
            int r13 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r13 >= 0) goto L1d
            r4 = r11
            goto L25
        L1d:
            r6 = 1
            long r8 = r8 - r6
            long r4 = java.lang.Math.min(r4, r8)     // Catch: java.lang.Throwable -> L29
            long r4 = r4 + r6
        L25:
            long r2 = r2 + r11
            long r8 = r4 - r11
            goto L2c
        L29:
            r0 = move-exception
            r10 = r0
            goto L7d
        L2c:
            b8.x r11 = r10.e     // Catch: java.lang.Throwable -> L29
            if (r11 != 0) goto L3b
            b8.m r11 = r10.f891a     // Catch: java.lang.Throwable -> L29
            long r12 = r10.f893c     // Catch: java.lang.Throwable -> L29
            long r12 = r12 + r2
            byte[] r10 = r11.c(r12, r8)     // Catch: java.lang.Throwable -> L29
            monitor-exit(r1)
            return r10
        L3b:
            long r12 = r2 + r8
            r11.c(r12)     // Catch: java.lang.Throwable -> L71
            b8.x r11 = r10.e     // Catch: java.lang.Throwable -> L71
            r11.getClass()     // Catch: java.lang.Throwable -> L71
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r6 = 0
            if (r0 < 0) goto L64
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 <= 0) goto L64
            int r0 = r11.f1040h     // Catch: java.lang.Throwable -> L71
            long r4 = (long) r0     // Catch: java.lang.Throwable -> L71
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 <= 0) goto L58
            goto L64
        L58:
            byte[] r12 = b8.d1.c(r8)     // Catch: java.lang.Throwable -> L71
            byte[] r11 = r11.f1039g     // Catch: java.lang.Throwable -> L71
            int r13 = (int) r2     // Catch: java.lang.Throwable -> L71
            int r0 = r12.length     // Catch: java.lang.Throwable -> L71
            java.lang.System.arraycopy(r11, r13, r12, r6, r0)     // Catch: java.lang.Throwable -> L71
            goto L66
        L64:
            byte[] r12 = new byte[r6]     // Catch: java.lang.Throwable -> L71
        L66:
            boolean r11 = r10.f897h     // Catch: java.lang.Throwable -> L29
            if (r11 == 0) goto L6f
            b8.x r10 = r10.e     // Catch: java.lang.Throwable -> L29
            r10.d()     // Catch: java.lang.Throwable -> L29
        L6f:
            monitor-exit(r1)
            return r12
        L71:
            r0 = move-exception
            r11 = r0
            boolean r12 = r10.f897h     // Catch: java.lang.Throwable -> L29
            if (r12 == 0) goto L7c
            b8.x r10 = r10.e     // Catch: java.lang.Throwable -> L29
            r10.d()     // Catch: java.lang.Throwable -> L29
        L7c:
            throw r11     // Catch: java.lang.Throwable -> L29
        L7d:
            monitor-exit(r1)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.e.b(long, x8.g):byte[]");
    }
}
