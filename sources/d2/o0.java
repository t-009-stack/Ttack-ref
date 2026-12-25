package d2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o0 extends j8.h implements r8.e {
    public final /* synthetic */ int R = 0;
    public long S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(long j7, s8.t tVar, h8.c cVar) {
        super(2, cVar);
        this.S = j7;
        this.V = tVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        r3.k0 k0Var = (r3.k0) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.R) {
            case 0:
                return ((o0) m(cVar, k0Var)).o(c8.a0.f1343a);
            default:
                return ((o0) m(cVar, k0Var)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.R) {
            case 0:
                o0 o0Var = new o0(this.S, (s8.t) this.V, cVar);
                o0Var.U = obj;
                return o0Var;
            default:
                o0 o0Var2 = new o0((r3.u) this.V, cVar);
                o0Var2.U = obj;
                return o0Var2;
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0044 -> B:7:0x0047). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r9) {
        /*
            r8 = this;
            int r0 = r8.R
            switch(r0) {
                case 0: goto L51;
                default: goto L5;
            }
        L5:
            i8.a r0 = i8.a.P
            int r1 = r8.T
            r2 = 1
            if (r1 == 0) goto L20
            if (r1 != r2) goto L18
            long r3 = r8.S
            java.lang.Object r1 = r8.U
            r3.k0 r1 = (r3.k0) r1
            za.b.H(r9)
            goto L47
        L18:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L20:
            za.b.H(r9)
            java.lang.Object r9 = r8.U
            r3.k0 r9 = (r3.k0) r9
            java.lang.Object r1 = r8.V
            r3.u r1 = (r3.u) r1
            long r3 = r1.f7934b
            y3.l2 r1 = r9.f()
            r1.getClass()
            r5 = 40
            long r5 = r5 + r3
            r1 = r9
            r3 = r5
        L39:
            r8.U = r1
            r8.S = r3
            r8.T = r2
            r9 = 3
            java.lang.Object r9 = f1.a3.c(r1, r8, r9)
            if (r9 != r0) goto L47
            goto L50
        L47:
            r3.u r9 = (r3.u) r9
            long r5 = r9.f7934b
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L39
            r0 = r9
        L50:
            return r0
        L51:
            java.lang.Object r0 = r8.V
            s8.t r0 = (s8.t) r0
            i8.a r1 = i8.a.P
            int r2 = r8.T
            r3 = 1
            if (r2 == 0) goto L6e
            if (r2 != r3) goto L66
            java.lang.Object r8 = r8.U
            r3.k0 r8 = (r3.k0) r8
            za.b.H(r9)
            goto L8c
        L66:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L6e:
            za.b.H(r9)
            java.lang.Object r9 = r8.U
            r3.k0 r9 = (r3.k0) r9
            long r4 = r8.S
            a9.v r2 = new a9.v
            r6 = 18
            r2.<init>(r6, r0)
            r8.U = r9
            r8.T = r3
            java.lang.Object r8 = f1.h0.e(r9, r4, r2, r8)
            if (r8 != r1) goto L89
            goto Lbe
        L89:
            r7 = r9
            r9 = r8
            r8 = r7
        L8c:
            r3.u r9 = (r3.u) r9
            if (r9 == 0) goto La4
            long r0 = r0.P
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r0 = r0 & r2
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r9 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r9 == 0) goto La4
            d2.k r1 = d2.k.Q
            goto Lbe
        La4:
            r3.l0 r8 = r8.U
            r3.l r8 = r8.f7920h0
            java.lang.Object r8 = r8.f7911a
            java.lang.Object r8 = d8.o.h0(r8)
            r3.u r8 = (r3.u) r8
            boolean r9 = r3.t.d(r8)
            if (r9 == 0) goto Lbc
            r8.a()
            d2.k r1 = d2.k.P
            goto Lbe
        Lbc:
            d2.k r1 = d2.k.S
        Lbe:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.o0.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(r3.u uVar, h8.c cVar) {
        super(2, cVar);
        this.V = uVar;
    }
}
