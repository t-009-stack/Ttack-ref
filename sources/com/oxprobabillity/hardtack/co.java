package com.oxprobabillity.hardtack;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class co extends j8.i implements r8.e {
    public long T;
    public Iterator U;
    public int V;
    public int W;
    public final /* synthetic */ List X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co(List list, boolean z3, boolean z10, h8.c cVar) {
        super(2, cVar);
        this.X = list;
        this.Y = z3;
        this.Z = z10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        ((co) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
        return i8.a.P;
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new co(this.X, this.Y, this.Z, cVar);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[LOOP:0: B:7:0x002c->B:9:0x0024, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00a5 -> B:5:0x0013). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r15) {
        /*
            r14 = this;
            i8.a r0 = i8.a.P
            int r1 = r14.W
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L15
            int r1 = r14.V
            long r4 = r14.T
            java.util.Iterator r6 = r14.U
            za.b.H(r15)
        L13:
            r15 = r1
            goto L2c
        L15:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L1d:
            za.b.H(r15)
            long r4 = java.lang.System.nanoTime()
        L24:
            java.util.List r15 = r14.X
            java.util.Iterator r15 = r15.iterator()
            r6 = r15
            r15 = r2
        L2c:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L24
            int r1 = r15 + 1
            java.lang.Object r7 = r6.next()
            java.lang.Number r7 = (java.lang.Number) r7
            double r7 = r7.doubleValue()
            int r15 = r15 % 2
            if (r15 != 0) goto L44
            r15 = r3
            goto L45
        L44:
            r15 = r2
        L45:
            boolean r9 = r14.Y
            if (r9 == 0) goto L4e
            r9 = 1065353216(0x3f800000, float:1.0)
            com.oxprobabillity.hardtack.eo.f(r9, r15)
        L4e:
            boolean r9 = r14.Z
            if (r9 == 0) goto L80
            com.oxprobabillity.hardtack.rn r9 = com.oxprobabillity.hardtack.nn.f1969a
            if (r9 != 0) goto L7a
            if (r15 == 0) goto L7a
            if (r9 == 0) goto L5c
            r9.f2154d = r2
        L5c:
            com.oxprobabillity.hardtack.rn r9 = new com.oxprobabillity.hardtack.rn
            r10 = 4649808285585637376(0x4087700000000000, double:750.0)
            r12 = 0
            r9.<init>(r10, r12)
            com.oxprobabillity.hardtack.nn.f1969a = r9
            java.lang.Thread r10 = new java.lang.Thread
            a3.a r11 = new a3.a
            r12 = 7
            r11.<init>(r12, r9)
            java.lang.String r9 = "tone"
            r10.<init>(r11, r9)
            r10.start()
        L7a:
            com.oxprobabillity.hardtack.rn r9 = com.oxprobabillity.hardtack.nn.f1969a
            if (r9 == 0) goto L80
            r9.f2153c = r15
        L80:
            r9 = 4741671816366391296(0x41cdcd6500000000, double:1.0E9)
            double r7 = r7 * r9
            long r7 = (long) r7
            long r4 = r4 + r7
            long r7 = java.lang.System.nanoTime()
            long r7 = r4 - r7
            r15 = 1000000(0xf4240, float:1.401298E-39)
            long r9 = (long) r15
            long r7 = r7 / r9
            r9 = 0
            long r7 = java.lang.Math.max(r9, r7)
            r14.U = r6
            r14.T = r4
            r14.V = r1
            r14.W = r3
            java.lang.Object r15 = d9.z.g(r7, r14)
            if (r15 != r0) goto L13
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.co.o(java.lang.Object):java.lang.Object");
    }
}
