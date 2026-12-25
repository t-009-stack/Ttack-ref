package y3;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j1 extends j8.i implements r8.e {
    public final /* synthetic */ int T = 0;
    public int U;
    public Object V;
    public Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(f9.c cVar, h8.c cVar2) {
        super(2, cVar2);
        this.X = cVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((j1) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                j1 j1Var = (j1) m(cVar, xVar);
                c8.a0 a0Var = c8.a0.f1343a;
                j1Var.o(a0Var);
                return a0Var;
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new j1((f9.c) this.X, cVar);
            default:
                j1 j1Var = new j1((AtomicInteger) this.W, this.U, (r8.c) this.X, cVar);
                j1Var.V = obj;
                return j1Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0074 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x0043, B:17:0x006c, B:19:0x0074, B:20:0x0082, B:27:0x0090, B:29:0x005f, B:33:0x0093, B:36:0x0098, B:37:0x0099, B:44:0x0059, B:22:0x0083, B:24:0x0089), top: B:12:0x0037, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Type inference failed for: r4v6, types: [f9.r] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0069 -> B:16:0x006c). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r8) {
        /*
            r7 = this;
            int r0 = r7.T
            switch(r0) {
                case 0: goto L31;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r7.V
            d9.x r0 = (d9.x) r0
            i8.a r1 = i8.a.P
            za.b.H(r8)
        Le:
            h8.h r8 = r0.i()
            d9.z.h(r8)
            java.lang.Object r8 = r7.W
            java.util.concurrent.atomic.AtomicInteger r8 = (java.util.concurrent.atomic.AtomicInteger) r8
            int r8 = r8.getAndIncrement()
            int r1 = r7.U
            if (r8 >= r1) goto L2e
            java.lang.Object r1 = r7.X
            r8.c r1 = (r8.c) r1
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r8)
            r1.g(r2)
            goto Le
        L2e:
            c8.a0 r7 = c8.a0.f1343a
            return r7
        L31:
            i8.a r0 = i8.a.P
            int r1 = r7.U
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L51
            if (r1 != r3) goto L49
            java.lang.Object r1 = r7.W
            f9.b r1 = (f9.b) r1
            java.lang.Object r4 = r7.V
            f9.r r4 = (f9.r) r4
            za.b.H(r8)     // Catch: java.lang.Throwable -> L47
            goto L6c
        L47:
            r7 = move-exception
            goto La0
        L49:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L51:
            za.b.H(r8)
            java.lang.Object r8 = r7.X
            r4 = r8
            f9.c r4 = (f9.c) r4
            f9.b r8 = new f9.b     // Catch: java.lang.Throwable -> L47
            r8.<init>(r4)     // Catch: java.lang.Throwable -> L47
            r1 = r8
        L5f:
            r7.V = r4     // Catch: java.lang.Throwable -> L47
            r7.W = r1     // Catch: java.lang.Throwable -> L47
            r7.U = r3     // Catch: java.lang.Throwable -> L47
            java.lang.Object r8 = r1.b(r7)     // Catch: java.lang.Throwable -> L47
            if (r8 != r0) goto L6c
            goto L9f
        L6c:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L47
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L47
            if (r8 == 0) goto L9a
            java.lang.Object r8 = r1.c()     // Catch: java.lang.Throwable -> L47
            c8.a0 r8 = (c8.a0) r8     // Catch: java.lang.Throwable -> L47
            java.util.concurrent.atomic.AtomicBoolean r8 = y3.k1.f9751b     // Catch: java.lang.Throwable -> L47
            r5 = 0
            r8.set(r5)     // Catch: java.lang.Throwable -> L47
            java.lang.Object r8 = w2.l.f9156c     // Catch: java.lang.Throwable -> L47
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L47
            w2.a r6 = w2.l.f9162j     // Catch: java.lang.Throwable -> L97
            y0.i0 r6 = r6.f9128h     // Catch: java.lang.Throwable -> L97
            if (r6 == 0) goto L90
            boolean r6 = r6.h()     // Catch: java.lang.Throwable -> L97
            if (r6 != r3) goto L90
            r5 = r3
        L90:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L47
            if (r5 == 0) goto L5f
            w2.l.a()     // Catch: java.lang.Throwable -> L47
            goto L5f
        L97:
            r7 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L47
            throw r7     // Catch: java.lang.Throwable -> L47
        L9a:
            r4.e(r2)
            c8.a0 r0 = c8.a0.f1343a
        L9f:
            return r0
        La0:
            throw r7     // Catch: java.lang.Throwable -> La1
        La1:
            r8 = move-exception
            boolean r0 = r7 instanceof java.util.concurrent.CancellationException
            if (r0 == 0) goto La9
            r2 = r7
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        La9:
            if (r2 != 0) goto Lb5
            java.lang.String r0 = "Channel was consumed, consumer had failed"
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            r2.<init>(r0)
            r2.initCause(r7)
        Lb5:
            r4.e(r2)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.j1.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(AtomicInteger atomicInteger, int i10, r8.c cVar, h8.c cVar2) {
        super(2, cVar2);
        this.W = atomicInteger;
        this.U = i10;
        this.X = cVar;
    }
}
