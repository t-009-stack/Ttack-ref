package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z6 extends j8.h implements r8.e {
    public long R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ k2.z0 U;
    public final /* synthetic */ k2.h1 V;
    public final /* synthetic */ k2.z0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6(k2.z0 z0Var, k2.h1 h1Var, k2.z0 z0Var2, h8.c cVar) {
        super(2, cVar);
        this.U = z0Var;
        this.V = h1Var;
        this.W = z0Var2;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((z6) m((h8.c) obj2, (r3.k0) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        z6 z6Var = new z6(this.U, this.V, this.W, cVar);
        z6Var.T = obj;
        return z6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0035, code lost:
    
        if (r14 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00b2  */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.T
            r3.k0 r0 = (r3.k0) r0
            i8.a r1 = i8.a.P
            int r2 = r13.S
            k2.z0 r3 = r13.U
            r4 = 2
            k2.z0 r5 = r13.W
            k2.h1 r6 = r13.V
            r7 = 1
            if (r2 == 0) goto L29
            if (r2 == r7) goto L25
            if (r2 != r4) goto L1d
            long r0 = r13.R
            za.b.H(r14)
            goto La1
        L1d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L25:
            za.b.H(r14)
            goto L38
        L29:
            za.b.H(r14)
            r13.T = r0
            r13.S = r7
            r14 = 3
            java.lang.Object r14 = f1.a3.c(r0, r13, r14)
            if (r14 != r1) goto L38
            goto L9f
        L38:
            r3.u r14 = (r3.u) r14
            r14.a()
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.Boolean r14 = java.lang.Boolean.TRUE
            r3.setValue(r14)
            long r9 = r6.h()
            r11 = 0
            int r14 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r14 <= 0) goto L8e
            long r9 = r6.h()
            long r9 = r7 - r9
            r11 = 1600(0x640, double:7.905E-321)
            int r14 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r14 <= 0) goto L77
            java.lang.Object r14 = r5.getValue()
            java.lang.String r14 = (java.lang.String) r14
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r14)
            java.lang.String r14 = " / "
        L6c:
            r2.append(r14)
            java.lang.String r14 = r2.toString()
            r5.setValue(r14)
            goto L8e
        L77:
            r11 = 600(0x258, double:2.964E-321)
            int r14 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r14 <= 0) goto L8e
            java.lang.Object r14 = r5.getValue()
            java.lang.String r14 = (java.lang.String) r14
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r14)
            java.lang.String r14 = " "
            goto L6c
        L8e:
            r14 = 0
            r13.T = r14
            r13.R = r7
            r13.S = r4
            f1.p0 r14 = f1.a3.f3321a
            r3.m r14 = r3.m.Q
            java.lang.Object r13 = f1.a3.i(r0, r14, r13)
            if (r13 != r1) goto La0
        L9f:
            return r1
        La0:
            r0 = r7
        La1:
            java.lang.Object r13 = r5.getValue()
            java.lang.String r13 = (java.lang.String) r13
            long r7 = java.lang.System.currentTimeMillis()
            long r7 = r7 - r0
            r0 = 250(0xfa, double:1.235E-321)
            int r14 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r14 <= 0) goto Lb5
            java.lang.String r14 = "-"
            goto Lb7
        Lb5:
            java.lang.String r14 = "."
        Lb7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r13)
            r0.append(r14)
            java.lang.String r13 = r0.toString()
            r5.setValue(r13)
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            r3.setValue(r13)
            long r13 = java.lang.System.currentTimeMillis()
            r6.i(r13)
            c8.a0 r13 = c8.a0.f1343a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.z6.o(java.lang.Object):java.lang.Object");
    }
}
