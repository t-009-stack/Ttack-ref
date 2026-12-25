package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v5 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v5(long j7, Object obj, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = j7;
        this.W = obj;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                ((v5) m(cVar, xVar)).o(c8.a0.f1343a);
                return i8.a.P;
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((v5) m(cVar, xVar)).o(c8.a0.f1343a);
            case Logger.VERBOSE /* 2 */:
                return ((v5) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((v5) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new v5(this.V, (k2.h1) this.W, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new v5((b1.d) this.W, this.V, cVar, 1);
            case Logger.VERBOSE /* 2 */:
                return new v5(this.V, (r3.k0) this.W, cVar, 2);
            default:
                return new v5((x4.h) this.W, this.V, cVar, 3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0060, code lost:
    
        if (d9.z.g(8, r13) == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0057, code lost:
    
        if (d9.z.g(r2 - 8, r13) == r0) goto L27;
     */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r14) {
        /*
            r13 = this;
            int r0 = r13.T
            c8.a0 r1 = c8.a0.f1343a
            long r2 = r13.V
            java.lang.Object r4 = r13.W
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r6 = 1
            switch(r0) {
                case 0: goto La4;
                case 1: goto L77;
                case 2: goto L31;
                default: goto Le;
            }
        Le:
            i8.a r0 = i8.a.P
            int r7 = r13.U
            if (r7 == 0) goto L20
            if (r7 != r6) goto L1a
            za.b.H(r14)
            goto L30
        L1a:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>(r5)
            throw r13
        L20:
            za.b.H(r14)
            x4.h r4 = (x4.h) r4
            q3.d r14 = r4.P
            r13.U = r6
            java.lang.Object r13 = r14.b(r2, r13)
            if (r13 != r0) goto L30
            r1 = r0
        L30:
            return r1
        L31:
            i8.a r0 = i8.a.P
            int r7 = r13.U
            r8 = 8
            r10 = 2
            if (r7 == 0) goto L4c
            if (r7 == r6) goto L48
            if (r7 != r10) goto L42
            za.b.H(r14)
            goto L64
        L42:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>(r5)
            throw r13
        L48:
            za.b.H(r14)
            goto L5a
        L4c:
            za.b.H(r14)
            long r11 = r2 - r8
            r13.U = r6
            java.lang.Object r14 = d9.z.g(r11, r13)
            if (r14 != r0) goto L5a
            goto L62
        L5a:
            r13.U = r10
            java.lang.Object r13 = d9.z.g(r8, r13)
            if (r13 != r0) goto L64
        L62:
            r1 = r0
            goto L76
        L64:
            r3.k0 r4 = (r3.k0) r4
            d9.k r13 = r4.R
            if (r13 == 0) goto L76
            r3.n r14 = new r3.n
            r14.<init>(r2)
            c8.l r14 = za.b.d(r14)
            r13.q(r14)
        L76:
            return r1
        L77:
            i8.a r0 = i8.a.P
            int r7 = r13.U
            if (r7 == 0) goto L89
            if (r7 != r6) goto L83
            za.b.H(r14)
            goto La3
        L83:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>(r5)
            throw r13
        L89:
            za.b.H(r14)
            b1.d r4 = (b1.d) r4
            e3.b r7 = new e3.b
            r7.<init>(r2)
            b1.y0 r8 = d2.x0.f2799d
            r13.U = r6
            r9 = 0
            r11 = 12
            r10 = r13
            r6 = r4
            java.lang.Object r13 = b1.d.c(r6, r7, r8, r9, r10, r11)
            if (r13 != r0) goto La3
            r1 = r0
        La3:
            return r1
        La4:
            r10 = r13
            i8.a r13 = i8.a.P
            int r0 = r10.U
            if (r0 == 0) goto Lb4
            if (r0 != r6) goto Lae
            goto Lb4
        Lae:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>(r5)
            throw r13
        Lb4:
            za.b.H(r14)
        Lb7:
            r14 = r4
            k2.h1 r14 = (k2.h1) r14
            long r0 = java.lang.System.currentTimeMillis()
            k2.v2 r5 = com.oxprobabillity.hardtack.w5.f2323a
            r14.i(r0)
            r10.U = r6
            java.lang.Object r14 = d9.z.g(r2, r10)
            if (r14 != r13) goto Lb7
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.v5.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v5(Object obj, long j7, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.W = obj;
        this.V = j7;
    }
}
