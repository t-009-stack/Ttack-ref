package g9;

import a1.p1;
import com.oxprobabillity.hardtack.i8;
import com.oxprobabillity.hardtack.qc;
import d9.j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    public static final i9.t f3932a = new i9.t("NO_VALUE", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final i9.t f3933b = new i9.t("NONE", 0);

    /* renamed from: c, reason: collision with root package name */
    public static final i9.t f3934c = new i9.t("PENDING", 0);

    public static t a(int i10, f9.a aVar) {
        int i11;
        int i12 = 0;
        if ((i10 & 1) != 0) {
            i11 = 0;
        } else {
            i11 = 1;
        }
        if ((i10 & 2) == 0) {
            i12 = 16;
        }
        if (i11 <= 0 && i12 <= 0 && aVar != f9.a.P) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + aVar).toString());
        }
        int i13 = i12 + i11;
        if (i13 < 0) {
            i13 = Integer.MAX_VALUE;
        }
        return new t(i11, i13, aVar);
    }

    public static final d0 b(Object obj) {
        if (obj == null) {
            obj = h9.c.f4503b;
        }
        return new d0(obj);
    }

    public static final void c(Object[] objArr, long j7, Object obj) {
        objArr[((int) j7) & (objArr.length - 1)] = obj;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [j8.i, r8.f] */
    public static f d(c cVar, int i10) {
        f9.a aVar;
        f9.a aVar2 = f9.a.P;
        if (i10 < 0 && i10 != -2 && i10 != -1) {
            throw new IllegalArgumentException(s.y.c(i10, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
        }
        if (i10 == -1) {
            aVar2 = f9.a.Q;
            i10 = 0;
        }
        f9.a aVar3 = cVar.R;
        int i11 = cVar.Q;
        h8.h hVar = cVar.P;
        s8.j.f("context", hVar);
        if (aVar2 != f9.a.P) {
            aVar = aVar2;
        } else {
            if (i11 != -3) {
                if (i10 != -3) {
                    if (i11 != -2) {
                        if (i10 != -2) {
                            i10 += i11;
                            if (i10 < 0) {
                                i10 = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
                i10 = i11;
            }
            aVar = aVar3;
        }
        int i12 = i10;
        if (!s8.j.b(hVar, hVar) || i12 != i11 || aVar != aVar3) {
            switch (cVar.S) {
                case 0:
                    return new c((qc) cVar.U, hVar, i12, aVar);
                default:
                    return new c(cVar.U, (f) cVar.T, hVar, i12, aVar);
            }
        }
        return cVar;
    }

    public static final Object e(f fVar, r8.e eVar, j8.i iVar) {
        int i10 = l.f3930a;
        Object e = d(new c(new i8(eVar, (h8.c) null), fVar, h8.i.P, -2, f9.a.P), 0).e(h9.j.P, iVar);
        i8.a aVar = i8.a.P;
        c8.a0 a0Var = c8.a0.f1343a;
        if (e != aVar) {
            e = a0Var;
        }
        if (e == aVar) {
            return e;
        }
        return a0Var;
    }

    public static final f f(f fVar) {
        if (fVar instanceof b0) {
            return fVar;
        }
        if (fVar instanceof e) {
            return fVar;
        }
        return new e(fVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0081, code lost:
    
        if (r10 == r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006f A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x002f, B:14:0x0052, B:20:0x0067, B:22:0x006f, B:32:0x0047, B:34:0x004e), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r0v2, types: [j8.c, g9.h, h8.c] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v9, types: [f9.b] */
    /* JADX WARN: Type inference failed for: r2v1, types: [g9.g] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r8v5, types: [f9.r] */
    /* JADX WARN: Type inference failed for: r8v7, types: [f9.r] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0081 -> B:13:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object g(g9.g r7, f9.p r8, boolean r9, j8.c r10) {
        /*
            boolean r0 = r10 instanceof g9.h
            if (r0 == 0) goto L13
            r0 = r10
            g9.h r0 = (g9.h) r0
            int r1 = r0.X
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.X = r1
            goto L18
        L13:
            g9.h r0 = new g9.h
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.W
            i8.a r1 = i8.a.P
            int r2 = r0.X
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L37
            boolean r9 = r0.V
            f9.b r7 = r0.U
            f9.r r8 = r0.T
            g9.g r2 = r0.S
            za.b.H(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r2
            goto L52
        L35:
            r7 = move-exception
            goto L8c
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            boolean r9 = r0.V
            f9.b r7 = r0.U
            f9.r r8 = r0.T
            g9.g r2 = r0.S
            za.b.H(r10)     // Catch: java.lang.Throwable -> L35
            goto L67
        L4b:
            za.b.H(r10)
            f9.b r10 = r8.iterator()     // Catch: java.lang.Throwable -> L35
        L52:
            r0.S = r7     // Catch: java.lang.Throwable -> L35
            r0.T = r8     // Catch: java.lang.Throwable -> L35
            r0.U = r10     // Catch: java.lang.Throwable -> L35
            r0.V = r9     // Catch: java.lang.Throwable -> L35
            r0.X = r5     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r10.b(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L63
            goto L83
        L63:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L67:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L84
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.S = r2     // Catch: java.lang.Throwable -> L35
            r0.T = r8     // Catch: java.lang.Throwable -> L35
            r0.U = r7     // Catch: java.lang.Throwable -> L35
            r0.V = r9     // Catch: java.lang.Throwable -> L35
            r0.X = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r2.k(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r1) goto L32
        L83:
            return r1
        L84:
            if (r9 == 0) goto L89
            r8.e(r3)
        L89:
            c8.a0 r7 = c8.a0.f1343a
            return r7
        L8c:
            throw r7     // Catch: java.lang.Throwable -> L8d
        L8d:
            r10 = move-exception
            if (r9 == 0) goto La6
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L97
            r3 = r7
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        L97:
            if (r3 != 0) goto La3
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r3.<init>(r9)
            r3.initCause(r7)
        La3:
            r8.e(r3)
        La6:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: g9.u.g(g9.g, f9.p, boolean, j8.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(g9.f r6, r8.e r7, j8.c r8) {
        /*
            i9.t r0 = h9.c.f4503b
            boolean r1 = r8 instanceof g9.n
            if (r1 == 0) goto L15
            r1 = r8
            g9.n r1 = (g9.n) r1
            int r2 = r1.V
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.V = r2
            goto L1a
        L15:
            g9.n r1 = new g9.n
            r1.<init>(r8)
        L1a:
            java.lang.Object r8 = r1.U
            i8.a r2 = i8.a.P
            int r3 = r1.V
            r4 = 1
            if (r3 == 0) goto L37
            if (r3 != r4) goto L2f
            d2.w0 r6 = r1.T
            a9.l r7 = r1.S
            za.b.H(r8)     // Catch: h9.a -> L2d
            goto L66
        L2d:
            r8 = move-exception
            goto L5a
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            za.b.H(r8)
            a9.l r8 = new a9.l
            r8.<init>()
            r8.Q = r0
            d2.w0 r3 = new d2.w0
            r5 = 3
            r3.<init>(r5, r7, r8)
            r1.S = r8     // Catch: h9.a -> L56
            r1.T = r3     // Catch: h9.a -> L56
            r1.V = r4     // Catch: h9.a -> L56
            java.lang.Object r6 = r6.e(r3, r1)     // Catch: h9.a -> L56
            if (r6 != r2) goto L54
            return r2
        L54:
            r7 = r8
            goto L66
        L56:
            r6 = move-exception
            r7 = r8
            r8 = r6
            r6 = r3
        L5a:
            java.lang.Object r2 = r8.P
            if (r2 != r6) goto L73
            h8.h r6 = r1.Q
            s8.j.c(r6)
            d9.z.h(r6)
        L66:
            java.lang.Object r6 = r7.Q
            if (r6 == r0) goto L6b
            return r6
        L6b:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.String r7 = "Expected at least one element matching the predicate"
            r6.<init>(r7)
            throw r6
        L73:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: g9.u.h(g9.f, r8.e, j8.c):java.lang.Object");
    }

    public static final q i(p1 p1Var, i9.d dVar, a0 a0Var, Float f10) {
        d9.y yVar;
        d9.a aVar;
        f9.g.I.getClass();
        f9.f fVar = f9.f.f3734a;
        f9.a aVar2 = f9.a.P;
        b2.s sVar = new b2.s(20, p1Var, h8.i.P);
        d0 b10 = b(f10);
        h8.h hVar = (h8.h) sVar.R;
        f fVar2 = (f) sVar.Q;
        if (a0Var.equals(x.f3937a)) {
            yVar = d9.y.P;
        } else {
            yVar = d9.y.S;
        }
        b1.f fVar3 = new b1.f(a0Var, fVar2, b10, f10, null, 16);
        h8.h s10 = d9.z.s(dVar, hVar);
        if (yVar == d9.y.Q) {
            aVar = new j1(s10, fVar3);
        } else {
            aVar = new d9.a(s10, true);
        }
        aVar.l0(yVar, aVar, fVar3);
        return new q(b10);
    }
}
