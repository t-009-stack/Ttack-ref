package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class vd extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ d9.b1 V;
    public final /* synthetic */ y7.g W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vd(d9.b1 b1Var, y7.g gVar, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = b1Var;
        this.W = gVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((vd) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((vd) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new vd(this.V, this.W, cVar, 0);
            default:
                return new vd(this.V, this.W, cVar, 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0057, code lost:
    
        if (r11.v(r10) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        if (d9.z.z(r11, r4, r10) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003a, code lost:
    
        if (r4.o(r10) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b2, code lost:
    
        if (r11.v(r10) == r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a7, code lost:
    
        if (d9.z.z(r11, r4, r10) == r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0094, code lost:
    
        if (r4.o(r10) == r0) goto L47;
     */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r11) {
        /*
            r10 = this;
            int r0 = r10.T
            c8.a0 r1 = c8.a0.f1343a
            r2 = 0
            y7.g r3 = r10.W
            d9.b1 r4 = r10.V
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r6 = 2
            r7 = 3
            r8 = 1
            switch(r0) {
                case 0: goto L6b;
                default: goto L11;
            }
        L11:
            i8.a r0 = i8.a.P
            int r9 = r10.U
            if (r9 == 0) goto L2f
            if (r9 == r8) goto L2b
            if (r9 == r6) goto L27
            if (r9 != r7) goto L21
            za.b.H(r11)
            goto L5b
        L21:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r10.<init>(r5)
            throw r10
        L27:
            za.b.H(r11)
            goto L4f
        L2b:
            za.b.H(r11)
            goto L3d
        L2f:
            za.b.H(r11)
            if (r4 == 0) goto L3d
            r10.U = r8
            java.lang.Object r11 = r4.o(r10)
            if (r11 != r0) goto L3d
            goto L59
        L3d:
            k9.e r11 = d9.j0.f2961a
            k9.d r11 = k9.d.R
            com.oxprobabillity.hardtack.ud r4 = new com.oxprobabillity.hardtack.ud
            r4.<init>(r3, r2, r8)
            r10.U = r6
            java.lang.Object r11 = d9.z.z(r11, r4, r10)
            if (r11 != r0) goto L4f
            goto L59
        L4f:
            com.oxprobabillity.hardtack.fe r11 = com.oxprobabillity.hardtack.fe.f1630a
            r10.U = r7
            java.lang.Object r10 = r11.v(r10)
            if (r10 != r0) goto L5b
        L59:
            r1 = r0
            goto L6a
        L5b:
            com.oxprobabillity.hardtack.fe r10 = com.oxprobabillity.hardtack.fe.f1630a
            k2.g1 r10 = com.oxprobabillity.hardtack.fe.f1641m
            int r11 = r10.h()
            int r11 = r11 + r8
            r10.i(r11)
            com.oxprobabillity.hardtack.fe.x()
        L6a:
            return r1
        L6b:
            i8.a r0 = i8.a.P
            int r9 = r10.U
            if (r9 == 0) goto L89
            if (r9 == r8) goto L85
            if (r9 == r6) goto L81
            if (r9 != r7) goto L7b
            za.b.H(r11)
            goto Lb6
        L7b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r10.<init>(r5)
            throw r10
        L81:
            za.b.H(r11)
            goto Laa
        L85:
            za.b.H(r11)
            goto L97
        L89:
            za.b.H(r11)
            if (r4 == 0) goto L97
            r10.U = r8
            java.lang.Object r11 = r4.o(r10)
            if (r11 != r0) goto L97
            goto Lb4
        L97:
            k9.e r11 = d9.j0.f2961a
            k9.d r11 = k9.d.R
            com.oxprobabillity.hardtack.ud r4 = new com.oxprobabillity.hardtack.ud
            r5 = 0
            r4.<init>(r3, r2, r5)
            r10.U = r6
            java.lang.Object r11 = d9.z.z(r11, r4, r10)
            if (r11 != r0) goto Laa
            goto Lb4
        Laa:
            com.oxprobabillity.hardtack.fe r11 = com.oxprobabillity.hardtack.fe.f1630a
            r10.U = r7
            java.lang.Object r10 = r11.v(r10)
            if (r10 != r0) goto Lb6
        Lb4:
            r1 = r0
            goto Lc5
        Lb6:
            com.oxprobabillity.hardtack.fe r10 = com.oxprobabillity.hardtack.fe.f1630a
            k2.g1 r10 = com.oxprobabillity.hardtack.fe.f1641m
            int r11 = r10.h()
            int r11 = r11 + r8
            r10.i(r11)
            com.oxprobabillity.hardtack.fe.x()
        Lc5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.vd.o(java.lang.Object):java.lang.Object");
    }
}
