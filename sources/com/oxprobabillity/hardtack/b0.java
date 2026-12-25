package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ d1.t1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d1.t1 t1Var, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                r rVar = r.f2083a;
                this.V = t1Var;
                super(2, cVar);
                return;
            default:
                r rVar2 = r.f2083a;
                this.V = t1Var;
                return;
        }
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((b0) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((b0) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        int i10 = this.T;
        d1.t1 t1Var = this.V;
        switch (i10) {
            case 0:
                r rVar = r.f2083a;
                return new b0(t1Var, cVar, 0);
            default:
                r rVar2 = r.f2083a;
                return new b0(t1Var, cVar, 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        if (k2.s.t(r2).a(r10, r9) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ab, code lost:
    
        if (k2.s.t(r2).a(r10, r9) == r0) goto L41;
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
            h8.h r2 = r9.Q
            r3 = 17
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            d1.t1 r5 = r9.V
            r6 = 1
            r7 = 2
            switch(r0) {
                case 0: goto L72;
                default: goto L11;
            }
        L11:
            i8.a r0 = i8.a.P
            int r8 = r9.U
            if (r8 == 0) goto L29
            if (r8 == r6) goto L25
            if (r8 != r7) goto L1f
            za.b.H(r10)
            goto L71
        L1f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r4)
            throw r9
        L25:
            za.b.H(r10)
            goto L5a
        L29:
            za.b.H(r10)
            com.oxprobabillity.hardtack.r r10 = com.oxprobabillity.hardtack.r.f2083a
            boolean r10 = com.oxprobabillity.hardtack.r.d()
            if (r10 == 0) goto L71
            k2.g1 r10 = r5.e
            int r10 = r10.h()
            k2.g1 r4 = r5.f2593a
            int r4 = r4.h()
            int r10 = r10 - r4
            r4 = 700(0x2bc, float:9.81E-43)
            if (r10 >= r4) goto L71
            com.oxprobabillity.hardtack.cm r10 = new com.oxprobabillity.hardtack.cm
            r10.<init>(r3)
            r9.U = r6
            s8.j.c(r2)
            k2.e r2 = k2.s.t(r2)
            java.lang.Object r10 = r2.a(r10, r9)
            if (r10 != r0) goto L5a
            goto L70
        L5a:
            k2.g1 r10 = r5.e
            int r10 = r10.h()
            r9.U = r7
            k2.g1 r2 = r5.f2593a
            int r2 = r2.h()
            int r10 = r10 - r2
            float r10 = (float) r10
            java.lang.Object r9 = f1.b3.k(r5, r10, r9)
            if (r9 != r0) goto L71
        L70:
            r1 = r0
        L71:
            return r1
        L72:
            i8.a r0 = i8.a.P
            int r8 = r9.U
            if (r8 == 0) goto L8a
            if (r8 == r6) goto L86
            if (r8 != r7) goto L80
            za.b.H(r10)
            goto Ld0
        L80:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r4)
            throw r9
        L86:
            za.b.H(r10)
            goto Lae
        L8a:
            za.b.H(r10)
            com.oxprobabillity.hardtack.r r10 = com.oxprobabillity.hardtack.r.f2083a
            java.util.List r10 = com.oxprobabillity.hardtack.r.c()
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto Ld0
            com.oxprobabillity.hardtack.cm r10 = new com.oxprobabillity.hardtack.cm
            r10.<init>(r3)
            r9.U = r6
            s8.j.c(r2)
            k2.e r2 = k2.s.t(r2)
            java.lang.Object r10 = r2.a(r10, r9)
            if (r10 != r0) goto Lae
            goto Lcf
        Lae:
            k2.g1 r10 = r5.e
            int r10 = r10.h()
            r9.U = r7
            b1.y0 r2 = new b1.y0
            r3 = 0
            r4 = 7
            r2.<init>(r4, r3)
            k2.g1 r3 = r5.f2593a
            int r3 = r3.h()
            int r10 = r10 - r3
            float r10 = (float) r10
            java.lang.Object r9 = f1.b3.d(r5, r10, r2, r9)
            if (r9 != r0) goto Lcc
            goto Lcd
        Lcc:
            r9 = r1
        Lcd:
            if (r9 != r0) goto Ld0
        Lcf:
            r1 = r0
        Ld0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.b0.o(java.lang.Object):java.lang.Object");
    }
}
