package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b3 extends j8.i implements r8.e {
    public wc T;
    public int U;
    public int V;
    public final /* synthetic */ k2.z0 W;
    public final /* synthetic */ k2.z0 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ k2.z0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(k2.z0 z0Var, k2.z0 z0Var2, String str, k2.z0 z0Var3, h8.c cVar) {
        super(2, cVar);
        h2 h2Var = h2.f1698a;
        this.W = z0Var;
        this.X = z0Var2;
        this.Y = str;
        this.Z = z0Var3;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((b3) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        h2 h2Var = h2.f1698a;
        return new b3(this.W, this.X, this.Y, this.Z, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0042 A[Catch: all -> 0x0018, TRY_ENTER, TryCatch #0 {all -> 0x0018, blocks: (B:6:0x0014, B:7:0x005a, B:10:0x0042, B:12:0x004b, B:16:0x005c, B:19:0x006b, B:22:0x007e), top: B:5:0x0014 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0057 -> B:7:0x005a). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r13) {
        /*
            r12 = this;
            i8.a r0 = i8.a.P
            int r1 = r12.V
            c8.a0 r2 = c8.a0.f1343a
            k2.z0 r3 = r12.X
            k2.z0 r4 = r12.W
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L23
            if (r1 != r6) goto L1b
            int r1 = r12.U
            com.oxprobabillity.hardtack.wc r7 = r12.T
            za.b.H(r13)     // Catch: java.lang.Throwable -> L18
            goto L5a
        L18:
            r12 = move-exception
            goto L8c
        L1b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L23:
            za.b.H(r13)
            com.oxprobabillity.hardtack.wc r13 = com.oxprobabillity.hardtack.wc.f2330a
            boolean r1 = com.oxprobabillity.hardtack.wc.d()
            if (r1 != 0) goto L39
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            r4.setValue(r12)
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            r3.setValue(r12)
            return r2
        L39:
            r13.b(r5)
            r7 = r13
            r1 = r5
        L3e:
            r13 = 24
            if (r1 >= r13) goto L5c
            r7.getClass()     // Catch: java.lang.Throwable -> L18
            boolean r13 = com.oxprobabillity.hardtack.wc.k()     // Catch: java.lang.Throwable -> L18
            if (r13 != 0) goto L5c
            r12.T = r7     // Catch: java.lang.Throwable -> L18
            r12.U = r1     // Catch: java.lang.Throwable -> L18
            r12.V = r6     // Catch: java.lang.Throwable -> L18
            r8 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r13 = d9.z.g(r8, r12)     // Catch: java.lang.Throwable -> L18
            if (r13 != r0) goto L5a
            return r0
        L5a:
            int r1 = r1 + r6
            goto L3e
        L5c:
            r7.getClass()     // Catch: java.lang.Throwable -> L18
            y7.u r13 = com.oxprobabillity.hardtack.wc.i()     // Catch: java.lang.Throwable -> L18
            boolean r0 = com.oxprobabillity.hardtack.wc.k()     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L7e
            if (r13 == 0) goto L7e
            com.oxprobabillity.hardtack.h2 r0 = com.oxprobabillity.hardtack.h2.f1698a     // Catch: java.lang.Throwable -> L18
            java.lang.String r0 = r12.Y     // Catch: java.lang.Throwable -> L18
            k2.z0 r12 = r12.Z     // Catch: java.lang.Throwable -> L18
            a8.s0 r1 = new a8.s0     // Catch: java.lang.Throwable -> L18
            double r8 = r13.f10210a     // Catch: java.lang.Throwable -> L18
            double r10 = r13.f10211b     // Catch: java.lang.Throwable -> L18
            r1.<init>(r8, r10)     // Catch: java.lang.Throwable -> L18
            com.oxprobabillity.hardtack.x5.i(r0, r12, r1)     // Catch: java.lang.Throwable -> L18
            goto L83
        L7e:
            java.lang.Boolean r12 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L18
            r3.setValue(r12)     // Catch: java.lang.Throwable -> L18
        L83:
            r7.c(r5)
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            r4.setValue(r12)
            return r2
        L8c:
            com.oxprobabillity.hardtack.wc r13 = com.oxprobabillity.hardtack.wc.f2330a
            r7.c(r5)
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            r4.setValue(r13)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.b3.o(java.lang.Object):java.lang.Object");
    }
}
