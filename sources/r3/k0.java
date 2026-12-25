package r3;

import y3.l2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k0 implements u4.c, h8.c {
    public final /* synthetic */ l0 P;
    public final d9.k Q;
    public d9.k R;
    public m S = m.Q;
    public final h8.i T = h8.i.P;
    public final /* synthetic */ l0 U;

    public k0(l0 l0Var, d9.k kVar) {
        this.U = l0Var;
        this.P = l0Var;
        this.Q = kVar;
    }

    @Override // u4.c
    public final float J(long j7) {
        return this.P.J(j7);
    }

    @Override // u4.c
    public final int P(float f10) {
        return this.P.P(f10);
    }

    @Override // u4.c
    public final long Y(long j7) {
        return this.P.Y(j7);
    }

    public final Object a(m mVar, j8.a aVar) {
        d9.k kVar = new d9.k(1, f2.f.B(aVar));
        kVar.s();
        this.S = mVar;
        this.R = kVar;
        Object r4 = kVar.r();
        i8.a aVar2 = i8.a.P;
        return r4;
    }

    @Override // u4.c
    public final float b() {
        return this.P.b();
    }

    @Override // u4.c
    public final float b0(long j7) {
        return this.P.b0(j7);
    }

    public final long e() {
        l0 l0Var = this.U;
        l0Var.getClass();
        long Y = l0Var.Y(x3.l.v(l0Var).f9307q0.g());
        long j7 = l0Var.f7925m0;
        float max = Math.max(0.0f, Float.intBitsToFloat((int) (Y >> 32)) - ((int) (j7 >> 32))) / 2.0f;
        float max2 = Math.max(0.0f, Float.intBitsToFloat((int) (Y & 4294967295L)) - ((int) (j7 & 4294967295L))) / 2.0f;
        return (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max2) & 4294967295L);
    }

    public final l2 f() {
        l0 l0Var = this.U;
        l0Var.getClass();
        return x3.l.v(l0Var).f9307q0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, r3.k0] */
    /* JADX WARN: Type inference failed for: r10v1, types: [d9.b1] */
    /* JADX WARN: Type inference failed for: r10v4, types: [d9.b1] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r13v0, types: [r8.e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(long r11, r8.e r13, j8.a r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof r3.i0
            if (r0 == 0) goto L13
            r0 = r14
            r3.i0 r0 = (r3.i0) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            r3.i0 r0 = new r3.i0
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.T
            i8.a r1 = i8.a.P
            int r2 = r0.V
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            d9.p1 r10 = r0.S
            za.b.H(r14)     // Catch: java.lang.Throwable -> L29
            goto L6c
        L29:
            r0 = move-exception
            r11 = r0
            goto L72
        L2c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L34:
            za.b.H(r14)
            r4 = 0
            int r14 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r14 > 0) goto L4d
            d9.k r14 = r10.R
            if (r14 == 0) goto L4d
            r3.n r2 = new r3.n
            r2.<init>(r11)
            c8.l r2 = za.b.d(r2)
            r14.q(r2)
        L4d:
            r3.l0 r14 = r10.U
            d9.x r14 = r14.C0()
            com.oxprobabillity.hardtack.v5 r4 = new com.oxprobabillity.hardtack.v5
            r9 = 2
            r8 = 0
            r7 = r10
            r5 = r11
            r4.<init>(r5, r7, r8, r9)
            r10 = 3
            d9.p1 r10 = d9.z.r(r14, r8, r8, r4, r10)
            r0.S = r10     // Catch: java.lang.Throwable -> L29
            r0.V = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r14 = r13.e(r7, r0)     // Catch: java.lang.Throwable -> L29
            if (r14 != r1) goto L6c
            return r1
        L6c:
            r3.b r11 = r3.b.Q
            r10.e(r11)
            return r14
        L72:
            r3.b r12 = r3.b.Q
            r10.e(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.k0.g(long, r8.e, j8.a):java.lang.Object");
    }

    @Override // h8.c
    public final h8.h h() {
        return this.T;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(long r5, r8.e r7, j8.a r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof r3.j0
            if (r0 == 0) goto L13
            r0 = r8
            r3.j0 r0 = (r3.j0) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            r3.j0 r0 = new r3.j0
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.S
            i8.a r1 = i8.a.P
            int r2 = r0.U
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            za.b.H(r8)     // Catch: r3.n -> L3c
            return r8
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            za.b.H(r8)
            r0.U = r3     // Catch: r3.n -> L3c
            java.lang.Object r4 = r4.g(r5, r7, r0)     // Catch: r3.n -> L3c
            if (r4 != r1) goto L3b
            return r1
        L3b:
            return r4
        L3c:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.k0.i(long, r8.e, j8.a):java.lang.Object");
    }

    @Override // u4.c
    public final float j() {
        return this.P.j();
    }

    @Override // u4.c
    public final long l0(float f10) {
        return this.P.l0(f10);
    }

    @Override // h8.c
    public final void q(Object obj) {
        l0 l0Var = this.U;
        synchronized (l0Var.f7922j0) {
            l0Var.f7921i0.j(this);
        }
        this.Q.q(obj);
    }

    @Override // u4.c
    public final float t0(int i10) {
        return this.P.t0(i10);
    }

    @Override // u4.c
    public final long v(float f10) {
        return this.P.v(f10);
    }

    @Override // u4.c
    public final long x(long j7) {
        return this.P.x(j7);
    }

    @Override // u4.c
    public final float z(float f10) {
        return this.P.b() * f10;
    }

    @Override // u4.c
    public final float z0(float f10) {
        return f10 / this.P.b();
    }
}
