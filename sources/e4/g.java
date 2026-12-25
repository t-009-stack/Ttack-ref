package e4;

import j4.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public int f3059a;

    /* renamed from: b, reason: collision with root package name */
    public float f3060b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f3061c;

    public g(int i10, c cVar) {
        this.f3059a = i10;
        this.f3061c = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public float a(int r6, boolean r7, boolean r8, boolean r9) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f3061c
            j4.j r0 = (j4.j) r0
            r1 = 1
            r2 = 0
            if (r7 == 0) goto L1d
            android.text.Layout r3 = r0.f5473f
            int r3 = j4.g.d(r3, r6, r7)
            android.text.Layout r4 = r0.f5473f
            int r4 = r4.getLineStart(r3)
            int r3 = r0.f(r3)
            if (r6 == r4) goto L1f
            if (r6 != r3) goto L1d
            goto L1f
        L1d:
            r3 = r2
            goto L20
        L1f:
            r3 = r1
        L20:
            int r4 = r6 * 4
            if (r9 == 0) goto L28
            if (r3 == 0) goto L2d
            r1 = r2
            goto L2d
        L28:
            if (r3 == 0) goto L2c
            r1 = 2
            goto L2d
        L2c:
            r1 = 3
        L2d:
            int r4 = r4 + r1
            int r1 = r5.f3059a
            if (r1 != r4) goto L35
            float r5 = r5.f3060b
            return r5
        L35:
            if (r9 == 0) goto L3c
            float r6 = r0.h(r6, r7)
            goto L40
        L3c:
            float r6 = r0.i(r6, r7)
        L40:
            if (r8 == 0) goto L46
            r5.f3059a = r4
            r5.f3060b = r6
        L46:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.g.a(int, boolean, boolean, boolean):float");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(float r5, j8.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof e4.f
            if (r0 == 0) goto L13
            r0 = r6
            e4.f r0 = (e4.f) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            e4.f r0 = new e4.f
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.S
            i8.a r1 = i8.a.P
            int r2 = r0.U
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            za.b.H(r6)
            goto L44
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            za.b.H(r6)
            java.lang.Object r6 = r4.f3061c
            e4.c r6 = (e4.c) r6
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r5)
            r0.U = r3
            java.lang.Object r6 = r6.e(r2, r0)
            if (r6 != r1) goto L44
            return r1
        L44:
            java.lang.Number r6 = (java.lang.Number) r6
            float r5 = r6.floatValue()
            float r6 = r4.f3060b
            float r6 = r6 + r5
            r4.f3060b = r6
            c8.a0 r4 = c8.a0.f1343a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.g.b(float, j8.c):java.lang.Object");
    }

    public g(j jVar) {
        this.f3061c = jVar;
        this.f3059a = -1;
    }
}
