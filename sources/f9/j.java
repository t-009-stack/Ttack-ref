package f9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final i f3737a = new Object();

    public static c a(int i10, int i11, a aVar) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            aVar = a.P;
        }
        if (i10 != -2) {
            if (i10 != -1) {
                if (i10 != 0) {
                    if (i10 != Integer.MAX_VALUE) {
                        if (aVar == a.P) {
                            return new c(i10);
                        }
                        return new n(i10, aVar);
                    }
                    return new c(Integer.MAX_VALUE);
                }
                if (aVar == a.P) {
                    return new c(0);
                }
                return new n(1, aVar);
            }
            if (aVar == a.P) {
                return new n(1, a.Q);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (aVar == a.P) {
            g.I.getClass();
            return new c(f.f3735b);
        }
        return new n(1, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(f9.q r4, a8.u r5, j8.c r6) {
        /*
            boolean r0 = r6 instanceof f9.o
            if (r0 == 0) goto L13
            r0 = r6
            f9.o r0 = (f9.o) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            f9.o r0 = new f9.o
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.T
            i8.a r1 = i8.a.P
            int r2 = r0.U
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            a8.u r5 = r0.S
            za.b.H(r6)     // Catch: java.lang.Throwable -> L29
            goto L65
        L29:
            r4 = move-exception
            goto L6b
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            za.b.H(r6)
            h8.h r6 = r0.Q
            s8.j.c(r6)
            d9.u r2 = d9.u.Q
            h8.f r6 = r6.C(r2)
            if (r6 != r4) goto L6f
            r0.S = r5     // Catch: java.lang.Throwable -> L29
            r0.U = r3     // Catch: java.lang.Throwable -> L29
            d9.k r6 = new d9.k     // Catch: java.lang.Throwable -> L29
            h8.c r0 = f2.f.B(r0)     // Catch: java.lang.Throwable -> L29
            r6.<init>(r3, r0)     // Catch: java.lang.Throwable -> L29
            r6.s()     // Catch: java.lang.Throwable -> L29
            com.oxprobabillity.hardtack.z2 r0 = new com.oxprobabillity.hardtack.z2     // Catch: java.lang.Throwable -> L29
            r2 = 2
            r0.<init>(r2, r6)     // Catch: java.lang.Throwable -> L29
            f9.p r4 = (f9.p) r4     // Catch: java.lang.Throwable -> L29
            r4.n0(r0)     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r6.r()     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L65
            return r1
        L65:
            r5.a()
            c8.a0 r4 = c8.a0.f1343a
            return r4
        L6b:
            r5.a()
            throw r4
        L6f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: f9.j.b(f9.q, a8.u, j8.c):java.lang.Object");
    }
}
