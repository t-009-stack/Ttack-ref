package g9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z extends j8.i implements r8.f {
    public int T;
    public /* synthetic */ g U;
    public /* synthetic */ int V;
    public final /* synthetic */ a0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var, h8.c cVar) {
        super(3, cVar);
        this.W = a0Var;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        int intValue = ((Number) obj2).intValue();
        z zVar = new z(this.W, (h8.c) obj3);
        zVar.U = (g) obj;
        zVar.V = intValue;
        return zVar.o(c8.a0.f1343a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x007d, code lost:
    
        if (r1.k(r8, r7) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006f, code lost:
    
        if (d9.z.g(Long.MAX_VALUE, r7) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        if (r1.k(r8, r7) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0045, code lost:
    
        if (r1.k(r8, r7) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0052, code lost:
    
        if (d9.z.g(0, r7) == r0) goto L32;
     */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r8) {
        /*
            r7 = this;
            i8.a r0 = i8.a.P
            int r1 = r7.T
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L34
            if (r1 == r6) goto L30
            if (r1 == r5) goto L2a
            if (r1 == r4) goto L24
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            goto L30
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1e:
            g9.g r1 = r7.U
            za.b.H(r8)
            goto L72
        L24:
            g9.g r1 = r7.U
            za.b.H(r8)
            goto L62
        L2a:
            g9.g r1 = r7.U
            za.b.H(r8)
            goto L55
        L30:
            za.b.H(r8)
            goto L80
        L34:
            za.b.H(r8)
            g9.g r1 = r7.U
            int r8 = r7.V
            if (r8 <= 0) goto L48
            g9.w r8 = g9.w.P
            r7.T = r6
            java.lang.Object r7 = r1.k(r8, r7)
            if (r7 != r0) goto L80
            goto L7f
        L48:
            r7.U = r1
            r7.T = r5
            r5 = 0
            java.lang.Object r8 = d9.z.g(r5, r7)
            if (r8 != r0) goto L55
            goto L7f
        L55:
            g9.w r8 = g9.w.Q
            r7.U = r1
            r7.T = r4
            java.lang.Object r8 = r1.k(r8, r7)
            if (r8 != r0) goto L62
            goto L7f
        L62:
            r7.U = r1
            r7.T = r3
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r8 = d9.z.g(r3, r7)
            if (r8 != r0) goto L72
            goto L7f
        L72:
            g9.w r8 = g9.w.R
            r3 = 0
            r7.U = r3
            r7.T = r2
            java.lang.Object r7 = r1.k(r8, r7)
            if (r7 != r0) goto L80
        L7f:
            return r0
        L80:
            c8.a0 r7 = c8.a0.f1343a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: g9.z.o(java.lang.Object):java.lang.Object");
    }
}
