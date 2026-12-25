package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q6 extends j8.i implements r8.e {
    public int T;
    public int U;
    public int V;
    public final /* synthetic */ List W;
    public final /* synthetic */ k2.g1 X;
    public final /* synthetic */ k2.z0 Y;
    public final /* synthetic */ k2.g1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(List list, k2.g1 g1Var, k2.z0 z0Var, k2.g1 g1Var2, h8.c cVar) {
        super(2, cVar);
        this.W = list;
        this.X = g1Var;
        this.Y = z0Var;
        this.Z = g1Var2;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((q6) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new q6(this.W, this.X, this.Y, this.Z, cVar);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:12:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034 A[LOOP:0: B:7:0x0048->B:8:0x0034, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x007a -> B:5:0x007d). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r13) {
        /*
            r12 = this;
            i8.a r0 = i8.a.P
            int r1 = r12.V
            k2.g1 r2 = r12.Z
            java.util.List r3 = r12.W
            r4 = 0
            k2.g1 r5 = r12.X
            r6 = 1
            if (r1 == 0) goto L20
            if (r1 != r6) goto L18
            int r1 = r12.U
            int r7 = r12.T
            za.b.H(r13)
            goto L7d
        L18:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L20:
            za.b.H(r13)
            r5.i(r4)
            k2.z0 r13 = r12.Y
            java.lang.Object r13 = r13.getValue()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L7f
        L34:
            int r13 = r2.h()
            java.lang.Object r13 = r3.get(r13)
            c8.j r13 = (c8.j) r13
            java.lang.Object r13 = r13.Q
            java.util.Collection r13 = (java.util.Collection) r13
            int r13 = r13.size()
            r1 = r13
            r7 = r4
        L48:
            if (r7 >= r1) goto L34
            r5.i(r7)
            r13 = 2
            com.oxprobabillity.hardtack.ka.a(r13)
            int r13 = r2.h()
            java.lang.Object r13 = r3.get(r13)
            c8.j r13 = (c8.j) r13
            java.lang.Object r13 = r13.Q
            java.util.List r13 = (java.util.List) r13
            java.lang.Object r13 = r13.get(r7)
            c8.j r13 = (c8.j) r13
            java.lang.Object r13 = r13.Q
            java.lang.Number r13 = (java.lang.Number) r13
            long r8 = r13.longValue()
            r10 = 1000(0x3e8, double:4.94E-321)
            long r8 = r8 * r10
            r12.T = r7
            r12.U = r1
            r12.V = r6
            java.lang.Object r13 = d9.z.g(r8, r12)
            if (r13 != r0) goto L7d
            return r0
        L7d:
            int r7 = r7 + r6
            goto L48
        L7f:
            c8.a0 r12 = c8.a0.f1343a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.q6.o(java.lang.Object):java.lang.Object");
    }
}
