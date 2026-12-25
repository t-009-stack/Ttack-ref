package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s7 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ o7 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s7(o7 o7Var, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = o7Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((s7) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((s7) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new s7(this.V, cVar, 0);
            default:
                return new s7(this.V, cVar, 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00aa, code lost:
    
        if (d9.z.g(300000, r9) == r2) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0075, code lost:
    
        if (r10 == r2) goto L34;
     */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r10) {
        /*
            r9 = this;
            int r0 = r9.T
            c8.a0 r1 = c8.a0.f1343a
            com.oxprobabillity.hardtack.o7 r2 = r9.V
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r4 = 1
            switch(r0) {
                case 0: goto L43;
                default: goto Lc;
            }
        Lc:
            i8.a r0 = i8.a.P
            int r5 = r9.U
            if (r5 == 0) goto L1e
            if (r5 != r4) goto L18
            za.b.H(r10)
            goto L3d
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r3)
            throw r9
        L1e:
            za.b.H(r10)
            int r10 = r2.f1986i
            int r10 = r10 + r4
            r2 = 6
            int r10 = java.lang.Math.min(r10, r2)
            r2 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 << r10
            r5 = 60000(0xea60, double:2.9644E-319)
            long r2 = java.lang.Math.min(r5, r2)
            r9.U = r4
            java.lang.Object r9 = d9.z.g(r2, r9)
            if (r9 != r0) goto L3d
            r1 = r0
            goto L42
        L3d:
            com.oxprobabillity.hardtack.b8 r9 = com.oxprobabillity.hardtack.b8.f1465a
            com.oxprobabillity.hardtack.b8.r()
        L42:
            return r1
        L43:
            com.oxprobabillity.hardtack.of r0 = r2.f1979a
            i8.a r2 = i8.a.P
            int r5 = r9.U
            r6 = 2
            if (r5 == 0) goto L5e
            if (r5 == r4) goto L5a
            if (r5 != r6) goto L54
            za.b.H(r10)
            goto Lae
        L54:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r3)
            throw r9
        L5a:
            za.b.H(r10)
            goto L78
        L5e:
            za.b.H(r10)
            java.lang.String r10 = r0.f1998f
            r9.U = r4
            k9.e r3 = d9.j0.f2961a
            k9.d r3 = k9.d.R
            b2.n r5 = new b2.n
            r7 = 11
            r8 = 0
            r5.<init>(r10, r8, r7)
            java.lang.Object r10 = d9.z.z(r3, r5, r9)
            if (r10 != r2) goto L78
            goto Lac
        L78:
            java.util.List r10 = (java.util.List) r10
            java.util.HashSet r3 = com.oxprobabillity.hardtack.b8.f1475l
            java.lang.String r5 = r0.f1994a
            r3.remove(r5)
            java.util.HashMap r3 = com.oxprobabillity.hardtack.b8.f1474k
            java.lang.String r5 = r0.f1994a
            boolean r7 = r10.isEmpty()
            if (r7 == 0) goto L92
            java.lang.String r7 = r0.f1998f
            java.util.List r7 = z.c.J(r7)
            goto L93
        L92:
            r7 = r10
        L93:
            r3.put(r5, r7)
            com.oxprobabillity.hardtack.b8 r3 = com.oxprobabillity.hardtack.b8.f1465a
            com.oxprobabillity.hardtack.b8.r()
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto Lca
            r9.U = r6
            r5 = 300000(0x493e0, double:1.482197E-318)
            java.lang.Object r9 = d9.z.g(r5, r9)
            if (r9 != r2) goto Lae
        Lac:
            r1 = r2
            goto Lca
        Lae:
            java.util.HashMap r9 = com.oxprobabillity.hardtack.b8.f1474k
            java.lang.String r10 = r0.f1994a
            java.lang.Object r10 = r9.get(r10)
            java.util.List r10 = (java.util.List) r10
            if (r10 == 0) goto Lca
            int r10 = r10.size()
            if (r10 != r4) goto Lca
            java.lang.String r10 = r0.f1994a
            r9.remove(r10)
            com.oxprobabillity.hardtack.b8 r9 = com.oxprobabillity.hardtack.b8.f1465a
            com.oxprobabillity.hardtack.b8.r()
        Lca:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.s7.o(java.lang.Object):java.lang.Object");
    }
}
