package g1;

import f1.v1;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final float f3783a = 400;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, s8.r] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(f1.v1 r10, float r11, b1.n r12, b1.w r13, r8.c r14, j8.c r15) {
        /*
            boolean r0 = r15 instanceof g1.h
            if (r0 == 0) goto L13
            r0 = r15
            g1.h r0 = (g1.h) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.W = r1
            goto L18
        L13:
            g1.h r0 = new g1.h
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.V
            i8.a r1 = i8.a.P
            int r2 = r0.W
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            float r11 = r0.S
            s8.r r10 = r0.U
            b1.n r12 = r0.T
            za.b.H(r15)
            goto L6a
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            za.b.H(r15)
            s8.r r6 = new s8.r
            r6.<init>()
            java.lang.Object r15 = r12.a()
            java.lang.Number r15 = (java.lang.Number) r15
            float r15 = r15.floatValue()
            r2 = 0
            int r15 = (r15 > r2 ? 1 : (r15 == r2 ? 0 : -1))
            if (r15 != 0) goto L4e
            r15 = r3
            goto L4f
        L4e:
            r15 = 0
        L4f:
            r15 = r15 ^ r3
            g1.g r4 = new g1.g
            r9 = 0
            r7 = r10
            r5 = r11
            r8 = r14
            r4.<init>(r5, r6, r7, r8, r9)
            r0.T = r12
            r0.U = r6
            r0.S = r5
            r0.W = r3
            java.lang.Object r10 = b1.e.f(r12, r13, r15, r4, r0)
            if (r10 != r1) goto L68
            return r1
        L68:
            r11 = r5
            r10 = r6
        L6a:
            g1.a r13 = new g1.a
            float r10 = r10.P
            float r11 = r11 - r10
            java.lang.Float r10 = new java.lang.Float
            r10.<init>(r11)
            r13.<init>(r10, r12)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.j.a(f1.v1, float, b1.n, b1.w, r8.c, j8.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, s8.r] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(f1.v1 r16, float r17, float r18, b1.n r19, b1.y0 r20, r8.c r21, j8.c r22) {
        /*
            r0 = r17
            r1 = r22
            boolean r2 = r1 instanceof g1.i
            if (r2 == 0) goto L18
            r2 = r1
            g1.i r2 = (g1.i) r2
            int r3 = r2.X
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.X = r3
        L16:
            r8 = r2
            goto L1e
        L18:
            g1.i r2 = new g1.i
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r8.W
            i8.a r2 = i8.a.P
            int r3 = r8.X
            r9 = 0
            r4 = 1
            if (r3 == 0) goto L40
            if (r3 != r4) goto L38
            float r0 = r8.T
            float r2 = r8.S
            s8.r r3 = r8.V
            b1.n r4 = r8.U
            za.b.H(r1)
            r1 = r0
            r0 = r2
            goto L91
        L38:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L40:
            za.b.H(r1)
            s8.r r12 = new s8.r
            r12.<init>()
            java.lang.Object r1 = r19.a()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r0)
            java.lang.Object r5 = r19.a()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 != 0) goto L67
            r5 = r4
            goto L68
        L67:
            r5 = 0
        L68:
            r6 = r5 ^ 1
            g1.g r10 = new g1.g
            r15 = 1
            r13 = r16
            r11 = r18
            r14 = r21
            r10.<init>(r11, r12, r13, r14, r15)
            r5 = r3
            r3 = r19
            r8.U = r3
            r8.V = r12
            r8.S = r0
            r8.T = r1
            r8.X = r4
            r4 = r5
            r7 = r10
            r5 = r20
            java.lang.Object r4 = b1.e.h(r3, r4, r5, r6, r7, r8)
            if (r4 != r2) goto L8e
            return r2
        L8e:
            r4 = r19
            r3 = r12
        L91:
            java.lang.Object r2 = r4.a()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r1 = d(r2, r1)
            g1.a r2 = new g1.a
            float r3 = r3.P
            float r0 = r0 - r3
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r0)
            r0 = 29
            b1.n r0 = b1.e.k(r4, r9, r1, r0)
            r2.<init>(r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.j.b(f1.v1, float, float, b1.n, b1.y0, r8.c, j8.c):java.lang.Object");
    }

    public static final void c(b1.l lVar, v1 v1Var, r8.c cVar, float f10) {
        float f11;
        try {
            f11 = v1Var.a(f10);
        } catch (CancellationException unused) {
            lVar.a();
            f11 = 0.0f;
        }
        cVar.g(Float.valueOf(f11));
        if (Math.abs(f10 - f11) > 0.5f) {
            lVar.a();
        }
    }

    public static final float d(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        if (f11 <= 0.0f ? f10 < f11 : f10 > f11) {
            return f11;
        }
        return f10;
    }
}
