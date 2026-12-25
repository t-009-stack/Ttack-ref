package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class gl extends j8.i implements r8.e {
    public long T;
    public int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ hl W;
    public final /* synthetic */ double X;
    public final /* synthetic */ double Y;
    public final /* synthetic */ double Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ double f1676a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ double f1677b0;

    /* renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ double f1678c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl(boolean z3, hl hlVar, double d10, double d11, double d12, double d13, double d14, double d15, h8.c cVar) {
        super(2, cVar);
        this.V = z3;
        this.W = hlVar;
        this.X = d10;
        this.Y = d11;
        this.Z = d12;
        this.f1676a0 = d13;
        this.f1677b0 = d14;
        this.f1678c0 = d15;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((gl) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new gl(this.V, this.W, this.X, this.Y, this.Z, this.f1676a0, this.f1677b0, this.f1678c0, cVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0069, code lost:
    
        if (r2 == r1) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003d, code lost:
    
        if (r2 == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0098  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0052 -> B:7:0x0072). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0069 -> B:6:0x006c). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            i8.a r1 = i8.a.P
            int r2 = r0.U
            h8.h r3 = r0.Q
            r4 = 1
            r5 = 2
            if (r2 == 0) goto L26
            if (r2 == r4) goto L20
            if (r2 != r5) goto L18
            long r6 = r0.T
            za.b.H(r17)
            r2 = r17
            goto L6c
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            za.b.H(r17)
            r2 = r17
            goto L40
        L26:
            za.b.H(r17)
            com.oxprobabillity.hardtack.vc r2 = new com.oxprobabillity.hardtack.vc
            r6 = 29
            r2.<init>(r6)
            r0.U = r4
            s8.j.c(r3)
            k2.e r4 = k2.s.t(r3)
            java.lang.Object r2 = r4.a(r2, r0)
            if (r2 != r1) goto L40
            goto L6b
        L40:
            java.lang.Number r2 = (java.lang.Number) r2
            long r6 = r2.longValue()
            r8 = 0
        L48:
            r10 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r2 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r2 >= 0) goto L98
            boolean r2 = r0.V
            if (r2 == 0) goto L54
            r8 = r10
            goto L72
        L54:
            com.oxprobabillity.hardtack.fl r2 = new com.oxprobabillity.hardtack.fl
            r4 = 0
            r2.<init>(r6, r4)
            r0.T = r6
            r0.U = r5
            s8.j.c(r3)
            k2.e r4 = k2.s.t(r3)
            java.lang.Object r2 = r4.a(r2, r0)
            if (r2 != r1) goto L6c
        L6b:
            return r1
        L6c:
            java.lang.Number r2 = (java.lang.Number) r2
            double r8 = r2.doubleValue()
        L72:
            double r10 = r8 * r8
            r2 = 3
            double r12 = (double) r2
            double r14 = (double) r5
            double r14 = r14 * r8
            double r12 = r12 - r14
            double r12 = r12 * r10
            double r10 = r0.Y
            double r10 = r10 * r12
            double r14 = r0.X
            double r10 = r10 + r14
            com.oxprobabillity.hardtack.hl r2 = r0.W
            r2.f1756q = r10
            double r10 = r0.f1676a0
            double r14 = r0.Z
            double r10 = r10 - r14
            double r10 = r10 * r12
            double r10 = r10 + r14
            r2.f1757r = r10
            double r10 = r0.f1678c0
            double r14 = r0.f1677b0
            double r10 = r10 - r14
            double r10 = r10 * r12
            double r10 = r10 + r14
            r2.a(r10)
            goto L48
        L98:
            c8.a0 r0 = c8.a0.f1343a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.gl.o(java.lang.Object):java.lang.Object");
    }
}
