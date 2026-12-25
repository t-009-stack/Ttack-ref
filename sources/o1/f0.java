package o1;

import f1.t0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final g1.f f6987a;

    /* renamed from: b, reason: collision with root package name */
    public final b f6988b;

    public f0(g1.f fVar, b bVar) {
        this.f6987a = fVar;
        this.f6988b = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // f1.t0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(f1.m2 r7, float r8, h8.c r9) {
        /*
            r6 = this;
            o1.b r0 = r6.f6988b
            o1.t r1 = r0.f6947d
            boolean r2 = r9 instanceof o1.e0
            if (r2 == 0) goto L17
            r2 = r9
            o1.e0 r2 = (o1.e0) r2
            int r3 = r2.U
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.U = r3
            goto L1e
        L17:
            o1.e0 r2 = new o1.e0
            j8.c r9 = (j8.c) r9
            r2.<init>(r6, r9)
        L1e:
            java.lang.Object r9 = r2.S
            i8.a r3 = i8.a.P
            int r4 = r2.U
            r5 = 1
            if (r4 == 0) goto L35
            if (r4 != r5) goto L2d
            za.b.H(r9)
            goto L4a
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            za.b.H(r9)
            h2.k1 r9 = new h2.k1
            r4 = 19
            r9.<init>(r4, r6, r7)
            r2.U = r5
            g1.f r6 = r6.f6987a
            java.lang.Object r9 = r6.d(r7, r8, r9, r2)
            if (r9 != r3) goto L4a
            return r3
        L4a:
            java.lang.Number r9 = (java.lang.Number) r9
            float r6 = r9.floatValue()
            java.lang.Object r7 = r1.f7036d
            k2.f1 r7 = (k2.f1) r7
            float r7 = r7.h()
            r8 = 0
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 != 0) goto L5e
            goto L9e
        L5e:
            java.lang.Object r7 = r1.f7036d
            k2.f1 r7 = (k2.f1) r7
            float r7 = r7.h()
            float r7 = java.lang.Math.abs(r7)
            double r2 = (double) r7
            r4 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 >= 0) goto L9e
            java.lang.Object r7 = r1.f7035c
            k2.g1 r7 = (k2.g1) r7
            int r7 = r7.h()
            f1.m r9 = r0.f6953k
            boolean r9 = r9.b()
            if (r9 == 0) goto L99
            k2.j1 r9 = r0.f6958p
            java.lang.Object r9 = r9.getValue()
            o1.r r9 = (o1.r) r9
            d9.x r9 = r9.f7029s
            o1.n r1 = new o1.n
            r2 = 2
            r3 = 0
            r1.<init>(r0, r3, r2)
            r2 = 3
            d9.z.r(r9, r3, r3, r1, r2)
        L99:
            r9 = 0
            r0.t(r8, r7, r9)
            goto Lab
        L9e:
            java.lang.Object r7 = r1.f7036d
            k2.f1 r7 = (k2.f1) r7
            float r7 = r7.h()
            java.lang.Float r8 = new java.lang.Float
            r8.<init>(r7)
        Lab:
            java.lang.Float r7 = new java.lang.Float
            r7.<init>(r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.f0.a(f1.m2, float, h8.c):java.lang.Object");
    }
}
