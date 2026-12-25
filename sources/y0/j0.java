package y0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j0 extends j8.h implements r8.e {
    public q2.c R;
    public k0 S;
    public long[] T;
    public int U;
    public int V;
    public int W;
    public int X;
    public long Y;
    public int Z;

    /* renamed from: a0, reason: collision with root package name */
    public /* synthetic */ Object f9581a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ k0 f9582b0;

    /* renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ q2.c f9583c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(k0 k0Var, q2.c cVar, h8.c cVar2) {
        super(2, cVar2);
        this.f9582b0 = k0Var;
        this.f9583c0 = cVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((j0) m((h8.c) obj2, (z8.i) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        j0 j0Var = new j0(this.f9582b0, this.f9583c0, cVar);
        j0Var.f9581a0 = obj;
        return j0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0069  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0052 -> B:14:0x00a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0054 -> B:6:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0070 -> B:5:0x0097). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            i8.a r1 = i8.a.P
            int r2 = r0.Z
            r3 = 0
            r4 = 8
            r5 = 1
            if (r2 == 0) goto L2f
            if (r2 != r5) goto L27
            int r2 = r0.X
            int r6 = r0.W
            long r7 = r0.Y
            int r9 = r0.V
            int r10 = r0.U
            long[] r11 = r0.T
            y0.k0 r12 = r0.S
            q2.c r13 = r0.R
            java.lang.Object r14 = r0.f9581a0
            z8.i r14 = (z8.i) r14
            za.b.H(r22)
            goto L97
        L27:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2f:
            za.b.H(r22)
            java.lang.Object r2 = r0.f9581a0
            z8.i r2 = (z8.i) r2
            y0.k0 r6 = r0.f9582b0
            y0.i0 r7 = r6.Q
            long[] r7 = r7.f9576a
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto La7
            q2.c r9 = r0.f9583c0
            r10 = r3
        L44:
            r11 = r7[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto La2
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = r2
            r2 = r3
            r19 = r11
            r12 = r6
            r11 = r7
            r6 = r13
            r13 = r9
            r9 = r10
            r10 = r8
            r7 = r19
        L67:
            if (r2 >= r6) goto L9a
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r7
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L97
            int r3 = r9 << 3
            int r3 = r3 + r2
            r13.Q = r3
            y0.i0 r4 = r12.Q
            java.lang.Object[] r4 = r4.f9577b
            r3 = r4[r3]
            r0.f9581a0 = r14
            r0.R = r13
            r0.S = r12
            r0.T = r11
            r0.U = r10
            r0.V = r9
            r0.Y = r7
            r0.W = r6
            r0.X = r2
            r0.Z = r5
            r14.b(r0, r3)
            i8.a r0 = i8.a.P
            return r1
        L97:
            long r7 = r7 >> r4
            int r2 = r2 + r5
            goto L67
        L9a:
            if (r6 != r4) goto La7
            r8 = r10
            r7 = r11
            r6 = r12
            r2 = r14
            r10 = r9
            r9 = r13
        La2:
            if (r10 == r8) goto La7
            int r10 = r10 + 1
            goto L44
        La7:
            c8.a0 r0 = c8.a0.f1343a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.j0.o(java.lang.Object):java.lang.Object");
    }
}
