package g1;

import b1.w;
import b1.y0;
import f1.b3;
import f1.c2;
import f1.m2;
import f1.t0;
import f1.y1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final k f3779a;

    /* renamed from: b, reason: collision with root package name */
    public final w f3780b;

    /* renamed from: c, reason: collision with root package name */
    public final y0 f3781c;

    /* renamed from: d, reason: collision with root package name */
    public final y1 f3782d = c2.f3341c;

    public f(k kVar, w wVar, y0 y0Var) {
        this.f3779a = kVar;
        this.f3780b = wVar;
        this.f3781c = y0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(g1.f r9, f1.v1 r10, float r11, float r12, g1.c r13, j8.c r14) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.f.b(g1.f, f1.v1, float, float, g1.c, j8.c):java.lang.Object");
    }

    @Override // f1.t0
    public Object a(m2 m2Var, float f10, h8.c cVar) {
        return d(m2Var, f10, b3.f3333a, (j8.c) cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(f1.v1 r11, float r12, r8.c r13, j8.c r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof g1.b
            if (r0 == 0) goto L13
            r0 = r14
            g1.b r0 = (g1.b) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            g1.b r0 = new g1.b
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.T
            i8.a r1 = i8.a.P
            int r2 = r0.V
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            r8.c r13 = r0.S
            za.b.H(r14)
            goto L4c
        L29:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L31:
            za.b.H(r14)
            f1.j r4 = new f1.j
            r9 = 0
            r5 = r10
            r8 = r11
            r6 = r12
            r7 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            r0.S = r7
            r0.V = r3
            f1.y1 r10 = r5.f3782d
            java.lang.Object r14 = d9.z.z(r10, r4, r0)
            if (r14 != r1) goto L4b
            return r1
        L4b:
            r13 = r7
        L4c:
            g1.a r14 = (g1.a) r14
            java.lang.Float r10 = new java.lang.Float
            r11 = 0
            r10.<init>(r11)
            r13.g(r10)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.f.c(f1.v1, float, r8.c, j8.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(f1.v1 r5, float r6, r8.c r7, j8.c r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof g1.d
            if (r0 == 0) goto L13
            r0 = r8
            g1.d r0 = (g1.d) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            g1.d r0 = new g1.d
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.S
            i8.a r1 = i8.a.P
            int r2 = r0.U
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            za.b.H(r8)
            goto L3b
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            za.b.H(r8)
            r0.U = r3
            java.lang.Object r8 = r4.c(r5, r6, r7, r0)
            if (r8 != r1) goto L3b
            return r1
        L3b:
            g1.a r8 = (g1.a) r8
            java.lang.Float r4 = r8.f3777a
            float r4 = r4.floatValue()
            b1.n r5 = r8.f3778b
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L4b
            goto L55
        L4b:
            java.lang.Object r4 = r5.a()
            java.lang.Number r4 = (java.lang.Number) r4
            float r6 = r4.floatValue()
        L55:
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.f.d(f1.v1, float, r8.c, j8.c):java.lang.Object");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.f3781c.equals(this.f3781c) && s8.j.b(fVar.f3780b, this.f3780b) && fVar.f3779a.equals(this.f3779a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3779a.hashCode() + ((this.f3780b.hashCode() + (this.f3781c.hashCode() * 31)) * 31);
    }
}
