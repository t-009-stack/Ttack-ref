package d1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v0 extends y2.q implements x3.r1 {

    /* renamed from: d0, reason: collision with root package name */
    public h1.k f2617d0;

    /* renamed from: e0, reason: collision with root package name */
    public h1.h f2618e0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r5v3, types: [h1.h, h1.j, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object O0(d1.v0 r4, j8.c r5) {
        /*
            boolean r0 = r5 instanceof d1.s0
            if (r0 == 0) goto L13
            r0 = r5
            d1.s0 r0 = (d1.s0) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            d1.s0 r0 = new d1.s0
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.T
            i8.a r1 = i8.a.P
            int r2 = r0.V
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            h1.h r0 = r0.S
            za.b.H(r5)
            goto L4b
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            za.b.H(r5)
            h1.h r5 = r4.f2618e0
            if (r5 != 0) goto L4d
            h1.h r5 = new h1.h
            r5.<init>()
            h1.k r2 = r4.f2617d0
            r0.S = r5
            r0.V = r3
            java.lang.Object r0 = r2.a(r5, r0)
            if (r0 != r1) goto L4a
            return r1
        L4a:
            r0 = r5
        L4b:
            r4.f2618e0 = r0
        L4d:
            c8.a0 r4 = c8.a0.f1343a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.v0.O0(d1.v0, j8.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object P0(d1.v0 r4, j8.c r5) {
        /*
            boolean r0 = r5 instanceof d1.t0
            if (r0 == 0) goto L13
            r0 = r5
            d1.t0 r0 = (d1.t0) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            d1.t0 r0 = new d1.t0
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.S
            i8.a r1 = i8.a.P
            int r2 = r0.U
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            za.b.H(r5)
            goto L46
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            za.b.H(r5)
            h1.h r5 = r4.f2618e0
            if (r5 == 0) goto L49
            h1.i r2 = new h1.i
            r2.<init>(r5)
            h1.k r5 = r4.f2617d0
            r0.U = r3
            java.lang.Object r5 = r5.a(r2, r0)
            if (r5 != r1) goto L46
            return r1
        L46:
            r5 = 0
            r4.f2618e0 = r5
        L49:
            c8.a0 r4 = c8.a0.f1343a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.v0.P0(d1.v0, j8.c):java.lang.Object");
    }

    @Override // y2.q
    public final void H0() {
        Q0();
    }

    public final void Q0() {
        h1.h hVar = this.f2618e0;
        if (hVar != null) {
            this.f2617d0.b(new h1.i(hVar));
            this.f2618e0 = null;
        }
    }

    @Override // x3.r1
    public final void e0() {
        Q0();
    }

    @Override // x3.r1
    public final void y(r3.l lVar, r3.m mVar, long j7) {
        if (mVar == r3.m.Q) {
            int i10 = lVar.f7915f;
            h8.c cVar = null;
            if (i10 == 4) {
                d9.z.r(C0(), null, null, new u0(this, cVar, 0), 3);
            } else if (i10 == 5) {
                d9.z.r(C0(), null, null, new u0(this, cVar, 1), 3);
            }
        }
    }
}
