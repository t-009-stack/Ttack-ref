package d2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p0 extends j8.h implements r8.e {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ r8.c U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p0(int i10, h8.c cVar, r8.c cVar2) {
        super(2, cVar);
        this.R = i10;
        this.U = cVar2;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        r3.k0 k0Var = (r3.k0) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.R) {
            case 0:
                ((p0) m(cVar, k0Var)).o(c8.a0.f1343a);
                return i8.a.P;
            default:
                return ((p0) m(cVar, k0Var)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.R) {
            case 0:
                p0 p0Var = new p0(0, cVar, this.U);
                p0Var.T = obj;
                return p0Var;
            default:
                p0 p0Var2 = new p0(1, cVar, this.U);
                p0Var2.T = obj;
                return p0Var2;
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x008b -> B:25:0x008e). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r7) {
        /*
            r6 = this;
            int r0 = r6.R
            r8.c r1 = r6.U
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r3 = 1
            switch(r0) {
                case 0: goto L63;
                default: goto La;
            }
        La:
            i8.a r0 = i8.a.P
            int r4 = r6.S
            r5 = 2
            if (r4 == 0) goto L27
            if (r4 == r3) goto L1f
            if (r4 != r5) goto L19
            za.b.H(r7)
            goto L59
        L19:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r2)
            throw r6
        L1f:
            java.lang.Object r2 = r6.T
            r3.k0 r2 = (r3.k0) r2
            za.b.H(r7)
            goto L3a
        L27:
            za.b.H(r7)
            java.lang.Object r7 = r6.T
            r2 = r7
            r3.k0 r2 = (r3.k0) r2
            r6.T = r2
            r6.S = r3
            java.lang.Object r7 = f2.c.b(r2, r6)
            if (r7 != r0) goto L3a
            goto L62
        L3a:
            r3.u r7 = (r3.u) r7
            r7.a()
            long r3 = r7.f7935c
            e3.b r7 = new e3.b
            r7.<init>(r3)
            r1.g(r7)
            r7 = 0
            r6.T = r7
            r6.S = r5
            f1.p0 r7 = f1.a3.f3321a
            r3.m r7 = r3.m.Q
            java.lang.Object r7 = f1.a3.i(r2, r7, r6)
            if (r7 != r0) goto L59
            goto L62
        L59:
            r3.u r7 = (r3.u) r7
            if (r7 == 0) goto L60
            r7.a()
        L60:
            c8.a0 r0 = c8.a0.f1343a
        L62:
            return r0
        L63:
            i8.a r0 = i8.a.P
            int r4 = r6.S
            if (r4 == 0) goto L79
            if (r4 != r3) goto L73
            java.lang.Object r2 = r6.T
            r3.k0 r2 = (r3.k0) r2
            za.b.H(r7)
            goto L8e
        L73:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r2)
            throw r6
        L79:
            za.b.H(r7)
            java.lang.Object r7 = r6.T
            r3.k0 r7 = (r3.k0) r7
            r2 = r7
        L81:
            r3.m r7 = r3.m.P
            r6.T = r2
            r6.S = r3
            java.lang.Object r7 = r2.a(r7, r6)
            if (r7 != r0) goto L8e
            return r0
        L8e:
            r3.l r7 = (r3.l) r7
            boolean r7 = d2.f1.v(r7)
            r7 = r7 ^ r3
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            r1.g(r7)
            goto L81
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.p0.o(java.lang.Object):java.lang.Object");
    }
}
