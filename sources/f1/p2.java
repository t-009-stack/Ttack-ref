package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p2 extends j8.i implements r8.e {
    public long T;
    public int U;
    public /* synthetic */ long V;
    public final /* synthetic */ q2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(q2 q2Var, h8.c cVar) {
        super(2, cVar);
        this.W = q2Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        long j7 = ((u4.q) obj).f8684a;
        p2 p2Var = new p2(this.W, (h8.c) obj2);
        p2Var.V = j7;
        return p2Var.o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        p2 p2Var = new p2(this.W, cVar);
        p2Var.V = ((u4.q) obj).f8684a;
        return p2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003e, code lost:
    
        if (r15 == r0) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r15) {
        /*
            r14 = this;
            i8.a r0 = i8.a.P
            int r1 = r14.U
            r2 = 3
            r3 = 2
            r4 = 1
            f1.q2 r5 = r14.W
            if (r1 == 0) goto L2f
            if (r1 == r4) goto L29
            if (r1 == r3) goto L21
            if (r1 != r2) goto L19
            long r0 = r14.T
            long r2 = r14.V
            za.b.H(r15)
            goto L71
        L19:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L21:
            long r3 = r14.T
            long r6 = r14.V
            za.b.H(r15)
            goto L57
        L29:
            long r6 = r14.V
            za.b.H(r15)
            goto L41
        L2f:
            za.b.H(r15)
            long r6 = r14.V
            q3.d r15 = r5.f3438f
            r14.V = r6
            r14.U = r4
            java.lang.Object r15 = r15.b(r6, r14)
            if (r15 != r0) goto L41
            goto L6e
        L41:
            u4.q r15 = (u4.q) r15
            long r8 = r15.f8684a
            long r8 = u4.q.d(r6, r8)
            r14.V = r6
            r14.T = r8
            r14.U = r3
            java.lang.Object r15 = r5.a(r8, r14)
            if (r15 != r0) goto L56
            goto L6e
        L56:
            r3 = r8
        L57:
            u4.q r15 = (u4.q) r15
            long r11 = r15.f8684a
            q3.d r8 = r5.f3438f
            long r9 = u4.q.d(r3, r11)
            r14.V = r6
            r14.T = r11
            r14.U = r2
            r13 = r14
            java.lang.Object r15 = r8.a(r9, r11, r13)
            if (r15 != r0) goto L6f
        L6e:
            return r0
        L6f:
            r2 = r6
            r0 = r11
        L71:
            u4.q r15 = (u4.q) r15
            long r14 = r15.f8684a
            long r14 = u4.q.d(r0, r14)
            long r14 = u4.q.d(r2, r14)
            u4.q r0 = new u4.q
            r0.<init>(r14)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.p2.o(java.lang.Object):java.lang.Object");
    }
}
