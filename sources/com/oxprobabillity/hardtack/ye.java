package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ye extends j8.i implements r8.e {
    public int T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye(h8.c cVar) {
        super(2, cVar);
        rd rdVar = rd.f2111a;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((ye) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        rd rdVar = rd.f2111a;
        return new ye(cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0043 -> B:5:0x0046). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r8) {
        /*
            r7 = this;
            com.oxprobabillity.hardtack.rd r0 = com.oxprobabillity.hardtack.rd.f2111a
            i8.a r0 = i8.a.P
            int r1 = r7.U
            r2 = 0
            c8.a0 r3 = c8.a0.f1343a
            r4 = 1
            if (r1 == 0) goto L1c
            if (r1 != r4) goto L14
            int r1 = r7.T
            za.b.H(r8)
            goto L46
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1c:
            za.b.H(r8)
            k2.j1 r8 = com.oxprobabillity.hardtack.rk.f2145c
            java.lang.Object r8 = r8.getValue()
            com.oxprobabillity.hardtack.je r8 = (com.oxprobabillity.hardtack.je) r8
            if (r8 != 0) goto L2b
            goto Lbd
        L2b:
            r1 = r2
        L2c:
            r8 = 100
            if (r1 >= r8) goto L48
            com.oxprobabillity.hardtack.id r8 = com.oxprobabillity.hardtack.rd.f2112b
            if (r8 == 0) goto L39
            org.maplibre.android.maps.j0 r8 = r8.f1777d
            if (r8 == 0) goto L39
            goto L48
        L39:
            r7.T = r1
            r7.U = r4
            r5 = 60
            java.lang.Object r8 = d9.z.g(r5, r7)
            if (r8 != r0) goto L46
            return r0
        L46:
            int r1 = r1 + r4
            goto L2c
        L48:
            k2.j1 r7 = com.oxprobabillity.hardtack.rk.f2145c
            java.lang.Object r8 = r7.getValue()
            com.oxprobabillity.hardtack.je r8 = (com.oxprobabillity.hardtack.je) r8
            if (r8 == 0) goto Lbd
            r0 = 0
            r7.setValue(r0)
            com.oxprobabillity.hardtack.rd.v(r2)
            boolean r7 = com.oxprobabillity.hardtack.rd.k()
            if (r7 == 0) goto L66
            boolean r7 = r8 instanceof com.oxprobabillity.hardtack.ge
            if (r7 != 0) goto L66
            com.oxprobabillity.hardtack.rd.g()
        L66:
            boolean r7 = com.oxprobabillity.hardtack.rd.j()
            if (r7 == 0) goto L6f
            com.oxprobabillity.hardtack.rd.e()
        L6f:
            boolean r7 = r8 instanceof com.oxprobabillity.hardtack.ge
            if (r7 == 0) goto L81
            com.oxprobabillity.hardtack.bg r7 = com.oxprobabillity.hardtack.rd.i()
            com.oxprobabillity.hardtack.ge r8 = (com.oxprobabillity.hardtack.ge) r8
            com.oxprobabillity.hardtack.bg r8 = r8.f1668a
            if (r7 == r8) goto Lbd
            com.oxprobabillity.hardtack.rd.q(r8)
            return r3
        L81:
            boolean r7 = r8 instanceof com.oxprobabillity.hardtack.he
            if (r7 == 0) goto L99
            com.oxprobabillity.hardtack.rd.f()
            com.oxprobabillity.hardtack.he r8 = (com.oxprobabillity.hardtack.he) r8
            y7.u r7 = r8.f1726a
            java.lang.String r8 = r8.f1727b
            com.oxprobabillity.hardtack.rd.u(r7, r8, r0)
            com.oxprobabillity.hardtack.id r8 = com.oxprobabillity.hardtack.rd.f2112b
            if (r8 == 0) goto Lbd
            com.oxprobabillity.hardtack.id.e(r8, r7)
            return r3
        L99:
            com.oxprobabillity.hardtack.ie r7 = com.oxprobabillity.hardtack.ie.f1784a
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto Lb7
            com.oxprobabillity.hardtack.wc r7 = com.oxprobabillity.hardtack.wc.f2330a
            y7.u r7 = com.oxprobabillity.hardtack.wc.i()
            if (r7 != 0) goto Lb2
            com.oxprobabillity.hardtack.id r7 = com.oxprobabillity.hardtack.rd.f2112b
            if (r7 == 0) goto Lb3
            y7.u r0 = r7.d()
            goto Lb3
        Lb2:
            r0 = r7
        Lb3:
            com.oxprobabillity.hardtack.rd.b(r0)
            return r3
        Lb7:
            c8.f r7 = new c8.f
            r7.<init>()
            throw r7
        Lbd:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.ye.o(java.lang.Object):java.lang.Object");
    }
}
