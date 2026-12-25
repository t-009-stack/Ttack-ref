package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e2 implements q3.a {
    public final q2 P;
    public boolean Q;

    public e2(q2 q2Var, boolean z3) {
        this.P = q2Var;
        this.Q = z3;
    }

    @Override // q3.a
    public final long M(long j7, int i10, long j9) {
        if (this.Q) {
            q2 q2Var = this.P;
            if (!q2Var.f3434a.b()) {
                return q2Var.h(q2Var.d(q2Var.f3434a.e(q2Var.d(q2Var.g(j9)))));
            }
            return 0L;
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // q3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Z(long r5, long r7, h8.c r9) {
        /*
            r4 = this;
            boolean r5 = r9 instanceof f1.d2
            if (r5 == 0) goto L13
            r5 = r9
            f1.d2 r5 = (f1.d2) r5
            int r6 = r5.V
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r6 & r0
            if (r1 == 0) goto L13
            int r6 = r6 - r0
            r5.V = r6
            goto L1a
        L13:
            f1.d2 r5 = new f1.d2
            j8.c r9 = (j8.c) r9
            r5.<init>(r4, r9)
        L1a:
            java.lang.Object r6 = r5.T
            i8.a r9 = i8.a.P
            int r0 = r5.V
            r1 = 1
            if (r0 == 0) goto L33
            if (r0 != r1) goto L2b
            long r7 = r5.S
            za.b.H(r6)
            goto L4e
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            za.b.H(r6)
            boolean r6 = r4.Q
            r2 = 0
            if (r6 == 0) goto L56
            f1.q2 r4 = r4.P
            boolean r6 = r4.f3441i
            if (r6 == 0) goto L43
            goto L52
        L43:
            r5.S = r7
            r5.V = r1
            java.lang.Object r6 = r4.a(r7, r5)
            if (r6 != r9) goto L4e
            return r9
        L4e:
            u4.q r6 = (u4.q) r6
            long r2 = r6.f8684a
        L52:
            long r2 = u4.q.d(r7, r2)
        L56:
            u4.q r4 = new u4.q
            r4.<init>(r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.e2.Z(long, long, h8.c):java.lang.Object");
    }
}
