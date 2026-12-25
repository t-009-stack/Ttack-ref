package s1;

import k2.r1;
import k2.v2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final v2 f8419a = new r1(new f.c(28));

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f8420b;

    /* JADX WARN: Code restructure failed: missing block: B:32:0x003e, code lost:
    
        if (r16.g(r13) == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(i4.g r12, i4.p0 r13, m4.o r14, java.util.List r15, k2.r r16, int r17) {
        /*
            r0 = r16
            k2.v2 r1 = s1.r.f8419a
            java.lang.Object r1 = r0.k(r1)
            java.util.concurrent.Executor r1 = (java.util.concurrent.Executor) r1
            r2 = 0
            if (r1 == 0) goto L93
            java.lang.String r3 = r12.Q
            int r3 = r3.length()
            boolean r3 = b(r3)
            if (r3 == 0) goto L93
            r3 = -518761746(0xffffffffe11452ee, float:-1.7100586E20)
            r0.c0(r3)
            k2.v2 r3 = y3.e1.f9705n
            java.lang.Object r3 = r0.k(r3)
            r6 = r3
            u4.m r6 = (u4.m) r6
            k2.v2 r3 = y3.e1.f9699h
            java.lang.Object r3 = r0.k(r3)
            r9 = r3
            u4.c r9 = (u4.c) r9
            r3 = r17 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r4 = 1
            r5 = 32
            if (r3 <= r5) goto L40
            boolean r3 = r0.g(r13)     // Catch: java.util.concurrent.RejectedExecutionException -> L8f
            if (r3 != 0) goto L44
        L40:
            r3 = r17 & 48
            if (r3 != r5) goto L46
        L44:
            r3 = r4
            goto L47
        L46:
            r3 = r2
        L47:
            int r5 = r6.ordinal()     // Catch: java.util.concurrent.RejectedExecutionException -> L8f
            boolean r5 = r0.e(r5)     // Catch: java.util.concurrent.RejectedExecutionException -> L8f
            r3 = r3 | r5
            boolean r5 = r0.i(r15)     // Catch: java.util.concurrent.RejectedExecutionException -> L8f
            r3 = r3 | r5
            r5 = r17 & 14
            r5 = r5 ^ 6
            r7 = 4
            if (r5 <= r7) goto L62
            boolean r5 = r0.g(r12)     // Catch: java.util.concurrent.RejectedExecutionException -> L8f
            if (r5 != 0) goto L68
        L62:
            r5 = r17 & 6
            if (r5 != r7) goto L67
            goto L68
        L67:
            r4 = r2
        L68:
            r3 = r3 | r4
            boolean r4 = r0.g(r9)     // Catch: java.util.concurrent.RejectedExecutionException -> L8f
            r3 = r3 | r4
            boolean r4 = r0.i(r14)     // Catch: java.util.concurrent.RejectedExecutionException -> L8f
            r3 = r3 | r4
            java.lang.Object r4 = r0.Q()     // Catch: java.util.concurrent.RejectedExecutionException -> L8f
            if (r3 != 0) goto L7d
            k2.f r3 = k2.m.f5607a     // Catch: java.util.concurrent.RejectedExecutionException -> L8f
            if (r4 != r3) goto L8a
        L7d:
            o0.f r4 = new o0.f     // Catch: java.util.concurrent.RejectedExecutionException -> L8f
            r11 = 1
            r8 = r12
            r5 = r13
            r10 = r14
            r7 = r15
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.util.concurrent.RejectedExecutionException -> L8f
            r0.m0(r4)     // Catch: java.util.concurrent.RejectedExecutionException -> L8f
        L8a:
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.util.concurrent.RejectedExecutionException -> L8f
            r1.execute(r4)     // Catch: java.util.concurrent.RejectedExecutionException -> L8f
        L8f:
            r0.q(r2)
            return
        L93:
            r12 = -523310345(0xffffffffe0ceeaf7, float:-1.1928001E20)
            r0.c0(r12)
            r0.q(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s1.r.a(i4.g, i4.p0, m4.o, java.util.List, k2.r, int):void");
    }

    public static final boolean b(int i10) {
        boolean z3;
        if (i10 >= 8 && i10 < 1000) {
            if (f8420b == null) {
                if (Runtime.getRuntime().availableProcessors() >= 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                f8420b = Boolean.valueOf(z3);
            }
            Boolean bool = f8420b;
            s8.j.c(bool);
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
