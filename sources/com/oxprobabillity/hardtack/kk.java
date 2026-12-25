package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class kk extends j8.i implements r8.e {
    public /* synthetic */ Object T;
    public final /* synthetic */ AtomicInteger U;
    public final /* synthetic */ ArrayList V;
    public final /* synthetic */ AtomicInteger W;
    public final /* synthetic */ t3 X;
    public final /* synthetic */ byte[] Y;
    public final /* synthetic */ ConcurrentLinkedQueue Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk(AtomicInteger atomicInteger, ArrayList arrayList, AtomicInteger atomicInteger2, t3 t3Var, byte[] bArr, ConcurrentLinkedQueue concurrentLinkedQueue, h8.c cVar) {
        super(2, cVar);
        this.U = atomicInteger;
        this.V = arrayList;
        this.W = atomicInteger2;
        this.X = t3Var;
        this.Y = bArr;
        this.Z = concurrentLinkedQueue;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        kk kkVar = (kk) m((h8.c) obj2, (d9.x) obj);
        c8.a0 a0Var = c8.a0.f1343a;
        kkVar.o(a0Var);
        return a0Var;
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        kk kkVar = new kk(this.U, this.V, this.W, this.X, this.Y, this.Z, cVar);
        kkVar.T = obj;
        return kkVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0009 A[SYNTHETIC] */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.T
            d9.x r0 = (d9.x) r0
            i8.a r1 = i8.a.P
            za.b.H(r14)
        L9:
            java.util.concurrent.atomic.AtomicInteger r14 = r13.U
            int r1 = r14.get()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 >= r2) goto La6
            h8.h r1 = r0.i()
            d9.z.h(r1)
            java.util.concurrent.atomic.AtomicInteger r1 = r13.W
            int r1 = r1.getAndIncrement()
            java.util.ArrayList r2 = r13.V
            java.lang.Object r1 = d8.o.k0(r2, r1)
            com.oxprobabillity.hardtack.np r1 = (com.oxprobabillity.hardtack.np) r1
            if (r1 != 0) goto L2c
            goto La6
        L2c:
            com.oxprobabillity.hardtack.t3 r2 = r13.X
            b2.s r2 = r2.f2211a
            r3 = 16777216(0x1000000, float:2.3509887E-38)
            byte[] r2 = r2.C(r1, r3)
            if (r2 != 0) goto L39
            goto L9
        L39:
            java.util.Set r3 = com.oxprobabillity.hardtack.lk.f1908a
            byte[] r3 = r13.Y
            r4 = 0
            r5 = r3[r4]
            int r6 = r2.length
            int r7 = r3.length
            int r6 = r6 - r7
            r7 = 1
            if (r6 < 0) goto L5f
            r8 = r4
        L47:
            r9 = r2[r8]
            if (r9 != r5) goto L5a
            int r9 = r3.length
            r10 = r7
        L4d:
            if (r10 >= r9) goto L60
            int r11 = r8 + r10
            r11 = r2[r11]
            r12 = r3[r10]
            if (r11 != r12) goto L5a
            int r10 = r10 + 1
            goto L4d
        L5a:
            if (r8 == r6) goto L5f
            int r8 = r8 + 1
            goto L47
        L5f:
            r8 = -1
        L60:
            if (r8 < 0) goto L9
            r3 = r4
        L63:
            r5 = 10
            if (r4 >= r8) goto L72
            r6 = r2[r4]
            if (r6 != r5) goto L6f
            int r7 = r7 + 1
            int r3 = r4 + 1
        L6f:
            int r4 = r4 + 1
            goto L63
        L72:
            int r4 = r2.length
            if (r8 >= r4) goto L7c
            r4 = r2[r8]
            if (r4 == r5) goto L7c
            int r8 = r8 + 1
            goto L72
        L7c:
            r14.incrementAndGet()
            com.oxprobabillity.hardtack.p3 r14 = new com.oxprobabillity.hardtack.p3
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r7)
            java.lang.String r5 = new java.lang.String
            int r6 = r3 + 200
            int r6 = java.lang.Math.min(r8, r6)
            int r6 = r6 - r3
            java.nio.charset.Charset r7 = a9.b.f263a
            r5.<init>(r2, r3, r6, r7)
            java.lang.CharSequence r2 = a9.n.y0(r5)
            java.lang.String r2 = r2.toString()
            r14.<init>(r1, r4, r2)
            java.util.concurrent.ConcurrentLinkedQueue r1 = r13.Z
            r1.add(r14)
            goto L9
        La6:
            c8.a0 r13 = c8.a0.f1343a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.kk.o(java.lang.Object):java.lang.Object");
    }
}
