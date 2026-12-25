package o1;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ b V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(b bVar, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = bVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((n) m(cVar, xVar)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((n) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((n) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new n(this.V, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new n(this.V, cVar, 1);
            default:
                return new n(this.V, cVar, 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        r7 = r1.f(((k2.g1) r8.f7035c).h() + 1, b1.e.o(0.0f, 0.0f, null, 7), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009f, code lost:
    
        r7 = r1.f(((k2.g1) r8.f7035c).h() - 1, b1.e.o(0.0f, 0.0f, null, 7), r7);
     */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r8) {
        /*
            r7 = this;
            int r0 = r7.T
            o1.b r1 = r7.V
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r3 = 1
            c8.a0 r4 = c8.a0.f1343a
            switch(r0) {
                case 0: goto L79;
                case 1: goto L3a;
                default: goto Lc;
            }
        Lc:
            i8.a r0 = i8.a.P
            int r5 = r7.U
            if (r5 == 0) goto L1e
            if (r5 != r3) goto L18
            za.b.H(r8)
            goto L39
        L18:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r2)
            throw r7
        L1e:
            za.b.H(r8)
            r7.U = r3
            d1.g1 r8 = d1.g1.P
            com.oxprobabillity.hardtack.a0 r2 = new com.oxprobabillity.hardtack.a0
            r3 = 2
            r5 = 8
            r6 = 0
            r2.<init>(r3, r6, r5)
            java.lang.Object r7 = o1.a0.s(r1, r8, r2, r7)
            if (r7 != r0) goto L35
            goto L36
        L35:
            r7 = r4
        L36:
            if (r7 != r0) goto L39
            r4 = r0
        L39:
            return r4
        L3a:
            i8.a r0 = i8.a.P
            int r5 = r7.U
            if (r5 == 0) goto L4c
            if (r5 != r3) goto L46
            za.b.H(r8)
            goto L78
        L46:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r2)
            throw r7
        L4c:
            za.b.H(r8)
            o1.t r8 = r1.f6947d
            r7.U = r3
            float r2 = o1.d0.f6972a
            java.lang.Object r2 = r8.f7035c
            k2.g1 r2 = (k2.g1) r2
            int r2 = r2.h()
            int r2 = r2 + r3
            int r5 = r1.m()
            if (r2 >= r5) goto L74
            java.lang.Object r8 = r8.f7035c
            k2.g1 r8 = (k2.g1) r8
            int r8 = r8.h()
            int r8 = r8 + r3
            java.lang.Object r7 = o1.a0.g(r1, r8, r7)
            if (r7 != r0) goto L74
            goto L75
        L74:
            r7 = r4
        L75:
            if (r7 != r0) goto L78
            r4 = r0
        L78:
            return r4
        L79:
            i8.a r0 = i8.a.P
            int r5 = r7.U
            if (r5 == 0) goto L8b
            if (r5 != r3) goto L85
            za.b.H(r8)
            goto Lb3
        L85:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r2)
            throw r7
        L8b:
            za.b.H(r8)
            o1.t r8 = r1.f6947d
            r7.U = r3
            float r2 = o1.d0.f6972a
            java.lang.Object r2 = r8.f7035c
            k2.g1 r2 = (k2.g1) r2
            int r2 = r2.h()
            int r2 = r2 - r3
            if (r2 < 0) goto Laf
            java.lang.Object r8 = r8.f7035c
            k2.g1 r8 = (k2.g1) r8
            int r8 = r8.h()
            int r8 = r8 - r3
            java.lang.Object r7 = o1.a0.g(r1, r8, r7)
            if (r7 != r0) goto Laf
            goto Lb0
        Laf:
            r7 = r4
        Lb0:
            if (r7 != r0) goto Lb3
            r4 = r0
        Lb3:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.n.o(java.lang.Object):java.lang.Object");
    }
}
