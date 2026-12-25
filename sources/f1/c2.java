package f1;

import com.oxprobabillity.hardtack.cm;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c2 {

    /* renamed from: a, reason: collision with root package name */
    public static final cm f3339a = new cm(28);

    /* renamed from: b, reason: collision with root package name */
    public static final z1 f3340b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final y1 f3341c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final a2 f3342d = new Object();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, s8.r] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(f1.q2 r11, long r12, j8.c r14) {
        /*
            boolean r0 = r14 instanceof f1.b2
            if (r0 == 0) goto L13
            r0 = r14
            f1.b2 r0 = (f1.b2) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            f1.b2 r0 = new f1.b2
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.U
            i8.a r1 = i8.a.P
            int r2 = r0.V
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            s8.r r11 = r0.T
            f1.q2 r12 = r0.S
            za.b.H(r14)
            r8 = r11
            r11 = r12
            goto L56
        L2d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L35:
            za.b.H(r14)
            s8.r r8 = new s8.r
            r8.<init>()
            d1.g1 r14 = d1.g1.P
            com.oxprobabillity.hardtack.wd r4 = new com.oxprobabillity.hardtack.wd
            r9 = 0
            r10 = 4
            r5 = r11
            r6 = r12
            r4.<init>(r5, r6, r8, r9, r10)
            r0.S = r5
            r0.T = r8
            r0.V = r3
            java.lang.Object r11 = r5.f(r14, r4, r0)
            if (r11 != r1) goto L55
            return r1
        L55:
            r11 = r5
        L56:
            float r12 = r8.P
            long r11 = r11.h(r12)
            e3.b r13 = new e3.b
            r13.<init>(r11)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.c2.a(f1.q2, long, j8.c):java.lang.Object");
    }

    public static y2.r b(s1.e1 e1Var, n1 n1Var, boolean z3, boolean z10, h1.k kVar) {
        return new x1(e1Var, n1Var, z3, z10, kVar);
    }
}
