package g9;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class t extends h9.b implements o, f {
    public final int T;
    public final int U;
    public final f9.a V;
    public Object[] W;
    public long X;
    public long Y;
    public int Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f3931a0;

    public t(int i10, int i11, f9.a aVar) {
        this.T = i10;
        this.U = i11;
        this.V = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0082 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0031, B:18:0x007a, B:20:0x0082, B:29:0x0095, B:32:0x009c, B:33:0x00a0, B:35:0x00a1, B:41:0x004b), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r5v1, types: [h9.b] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [g9.t] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [g9.g] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [h9.d] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [g9.v] */
    /* JADX WARN: Type inference failed for: r9v8, types: [g9.v] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00af -> B:15:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void i(g9.t r8, g9.g r9, h8.c r10) {
        /*
            boolean r0 = r10 instanceof g9.s
            if (r0 == 0) goto L13
            r0 = r10
            g9.s r0 = (g9.s) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            g9.s r0 = new g9.s
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.W
            i8.a r1 = i8.a.P
            int r2 = r0.Y
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L5e
            r8 = 1
            if (r2 == r8) goto L4f
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            d9.b1 r8 = r0.V
            g9.v r9 = r0.U
            g9.g r2 = r0.T
            g9.t r5 = r0.S
            za.b.H(r10)     // Catch: java.lang.Throwable -> L38
        L34:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L77
        L38:
            r8 = move-exception
            goto Lb5
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            d9.b1 r8 = r0.V
            g9.v r9 = r0.U
            g9.g r2 = r0.T
            g9.t r5 = r0.S
            za.b.H(r10)     // Catch: java.lang.Throwable -> L38
            goto L7a
        L4f:
            g9.v r9 = r0.U
            g9.g r8 = r0.T
            g9.t r2 = r0.S
            za.b.H(r10)     // Catch: java.lang.Throwable -> L5b
            r10 = r8
            r8 = r2
            goto L6a
        L5b:
            r8 = move-exception
            r5 = r2
            goto Lb5
        L5e:
            za.b.H(r10)
            h9.d r10 = r8.a()
            g9.v r10 = (g9.v) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L6a:
            h8.h r2 = r0.Q     // Catch: java.lang.Throwable -> Lb2
            s8.j.c(r2)     // Catch: java.lang.Throwable -> Lb2
            d9.u r5 = d9.u.Q     // Catch: java.lang.Throwable -> Lb2
            h8.f r2 = r2.C(r5)     // Catch: java.lang.Throwable -> Lb2
            d9.b1 r2 = (d9.b1) r2     // Catch: java.lang.Throwable -> Lb2
        L77:
            r5 = r8
            r8 = r2
            r2 = r10
        L7a:
            java.lang.Object r10 = r5.s(r9)     // Catch: java.lang.Throwable -> L38
            i9.t r6 = g9.u.f3932a     // Catch: java.lang.Throwable -> L38
            if (r10 != r6) goto L93
            r0.S = r5     // Catch: java.lang.Throwable -> L38
            r0.T = r2     // Catch: java.lang.Throwable -> L38
            r0.U = r9     // Catch: java.lang.Throwable -> L38
            r0.V = r8     // Catch: java.lang.Throwable -> L38
            r0.Y = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r5.g(r9, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L7a
            goto Lb1
        L93:
            if (r8 == 0) goto La1
            boolean r6 = r8.c()     // Catch: java.lang.Throwable -> L38
            if (r6 == 0) goto L9c
            goto La1
        L9c:
            java.util.concurrent.CancellationException r8 = r8.v()     // Catch: java.lang.Throwable -> L38
            throw r8     // Catch: java.lang.Throwable -> L38
        La1:
            r0.S = r5     // Catch: java.lang.Throwable -> L38
            r0.T = r2     // Catch: java.lang.Throwable -> L38
            r0.U = r9     // Catch: java.lang.Throwable -> L38
            r0.V = r8     // Catch: java.lang.Throwable -> L38
            r0.Y = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r2.k(r10, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L34
        Lb1:
            return
        Lb2:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lb5:
            r5.d(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: g9.t.i(g9.t, g9.g, h8.c):void");
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [g9.v, h9.d, java.lang.Object] */
    @Override // h9.b
    public final h9.d b() {
        ?? obj = new Object();
        obj.f3935a = -1L;
        return obj;
    }

    @Override // h9.b
    public final h9.d[] c() {
        return new v[2];
    }

    @Override // g9.f
    public final Object e(g gVar, h8.c cVar) {
        i(this, gVar, cVar);
        return i8.a.P;
    }

    public final Object g(v vVar, s sVar) {
        d9.k kVar = new d9.k(1, f2.f.B(sVar));
        kVar.s();
        synchronized (this) {
            try {
                if (r(vVar) < 0) {
                    vVar.f3936b = kVar;
                } else {
                    kVar.q(c8.a0.f1343a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object r4 = kVar.r();
        if (r4 == i8.a.P) {
            return r4;
        }
        return c8.a0.f1343a;
    }

    public final void h() {
        if (this.U != 0 || this.f3931a0 > 1) {
            Object[] objArr = this.W;
            s8.j.c(objArr);
            while (this.f3931a0 > 0) {
                long n9 = n();
                int i10 = this.Z;
                int i11 = this.f3931a0;
                if (objArr[((int) ((n9 + (i10 + i11)) - 1)) & (objArr.length - 1)] == u.f3932a) {
                    this.f3931a0 = i11 - 1;
                    u.c(objArr, n() + this.Z + this.f3931a0, null);
                } else {
                    return;
                }
            }
        }
    }

    public final void j() {
        h9.d[] dVarArr;
        Object[] objArr = this.W;
        s8.j.c(objArr);
        u.c(objArr, n(), null);
        this.Z--;
        long n9 = n() + 1;
        if (this.X < n9) {
            this.X = n9;
        }
        if (this.Y < n9) {
            if (this.Q != 0 && (dVarArr = this.P) != null) {
                for (h9.d dVar : dVarArr) {
                    if (dVar != null) {
                        v vVar = (v) dVar;
                        long j7 = vVar.f3935a;
                        if (j7 >= 0 && j7 < n9) {
                            vVar.f3935a = n9;
                        }
                    }
                }
            }
            this.Y = n9;
        }
    }

    @Override // g9.g
    public final Object k(Object obj, h8.c cVar) {
        t tVar;
        Throwable th;
        h8.c[] m10;
        r rVar;
        if (p(obj)) {
            return c8.a0.f1343a;
        }
        d9.k kVar = new d9.k(1, f2.f.B(cVar));
        kVar.s();
        h8.c[] cVarArr = h9.c.f4502a;
        synchronized (this) {
            try {
                if (q(obj)) {
                    try {
                        kVar.q(c8.a0.f1343a);
                        m10 = m(cVarArr);
                        rVar = null;
                        tVar = this;
                    } catch (Throwable th2) {
                        th = th2;
                        tVar = this;
                        throw th;
                    }
                } else {
                    try {
                        tVar = this;
                        try {
                            r rVar2 = new r(tVar, n() + this.Z + this.f3931a0, obj, kVar);
                            tVar.l(rVar2);
                            tVar.f3931a0++;
                            if (tVar.U == 0) {
                                cVarArr = tVar.m(cVarArr);
                            }
                            m10 = cVarArr;
                            rVar = rVar2;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th4) {
                        tVar = this;
                        th = th4;
                        throw th;
                    }
                }
                if (rVar != null) {
                    kVar.x(new d9.h(2, rVar));
                }
                for (h8.c cVar2 : m10) {
                    if (cVar2 != null) {
                        cVar2.q(c8.a0.f1343a);
                    }
                }
                Object r4 = kVar.r();
                i8.a aVar = i8.a.P;
                if (r4 != aVar) {
                    r4 = c8.a0.f1343a;
                }
                if (r4 == aVar) {
                    return r4;
                }
                return c8.a0.f1343a;
            } catch (Throwable th5) {
                th = th5;
                tVar = this;
            }
        }
    }

    public final void l(Object obj) {
        int i10 = this.Z + this.f3931a0;
        Object[] objArr = this.W;
        if (objArr == null) {
            objArr = o(null, 0, 2);
        } else if (i10 >= objArr.length) {
            objArr = o(objArr, i10, objArr.length * 2);
        }
        u.c(objArr, n() + i10, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object[], java.lang.Object] */
    public final h8.c[] m(h8.c[] cVarArr) {
        h9.d[] dVarArr;
        v vVar;
        d9.k kVar;
        int length = cVarArr.length;
        if (this.Q != 0 && (dVarArr = this.P) != null) {
            int length2 = dVarArr.length;
            int i10 = 0;
            cVarArr = cVarArr;
            while (i10 < length2) {
                h9.d dVar = dVarArr[i10];
                if (dVar != null && (kVar = (vVar = (v) dVar).f3936b) != null && r(vVar) >= 0) {
                    int length3 = cVarArr.length;
                    cVarArr = cVarArr;
                    if (length >= length3) {
                        ?? copyOf = Arrays.copyOf(cVarArr, Math.max(2, cVarArr.length * 2));
                        s8.j.e("copyOf(...)", copyOf);
                        cVarArr = copyOf;
                    }
                    cVarArr[length] = kVar;
                    vVar.f3936b = null;
                    length++;
                }
                i10++;
                cVarArr = cVarArr;
            }
        }
        return cVarArr;
    }

    public final long n() {
        return Math.min(this.Y, this.X);
    }

    public final Object[] o(Object[] objArr, int i10, int i11) {
        if (i11 > 0) {
            Object[] objArr2 = new Object[i11];
            this.W = objArr2;
            if (objArr != null) {
                long n9 = n();
                for (int i12 = 0; i12 < i10; i12++) {
                    long j7 = i12 + n9;
                    u.c(objArr2, j7, objArr[((int) j7) & (objArr.length - 1)]);
                }
            }
            return objArr2;
        }
        throw new IllegalStateException("Buffer size overflow");
    }

    public final boolean p(Object obj) {
        int i10;
        boolean z3;
        h8.c[] cVarArr = h9.c.f4502a;
        synchronized (this) {
            if (q(obj)) {
                cVarArr = m(cVarArr);
                z3 = true;
            } else {
                z3 = false;
            }
        }
        for (h8.c cVar : cVarArr) {
            if (cVar != null) {
                cVar.q(c8.a0.f1343a);
            }
        }
        return z3;
    }

    public final boolean q(Object obj) {
        int i10 = this.Q;
        int i11 = this.T;
        if (i10 == 0) {
            if (i11 != 0) {
                l(obj);
                int i12 = this.Z + 1;
                this.Z = i12;
                if (i12 > i11) {
                    j();
                }
                this.Y = n() + this.Z;
                return true;
            }
        } else {
            int i13 = this.Z;
            int i14 = this.U;
            if (i13 >= i14 && this.Y <= this.X) {
                int ordinal = this.V.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            throw new RuntimeException();
                        }
                    }
                } else {
                    return false;
                }
            }
            l(obj);
            int i15 = this.Z + 1;
            this.Z = i15;
            if (i15 > i14) {
                j();
            }
            long n9 = n() + this.Z;
            long j7 = this.X;
            if (((int) (n9 - j7)) > i11) {
                t(1 + j7, this.Y, n() + this.Z, n() + this.Z + this.f3931a0);
            }
        }
        return true;
    }

    public final long r(v vVar) {
        long j7 = vVar.f3935a;
        if (j7 >= n() + this.Z && (this.U > 0 || j7 > n() || this.f3931a0 == 0)) {
            return -1L;
        }
        return j7;
    }

    public final Object s(v vVar) {
        Object obj;
        h8.c[] cVarArr = h9.c.f4502a;
        synchronized (this) {
            try {
                long r4 = r(vVar);
                if (r4 < 0) {
                    obj = u.f3932a;
                } else {
                    long j7 = vVar.f3935a;
                    Object[] objArr = this.W;
                    s8.j.c(objArr);
                    Object obj2 = objArr[((int) r4) & (objArr.length - 1)];
                    if (obj2 instanceof r) {
                        obj2 = ((r) obj2).R;
                    }
                    vVar.f3935a = r4 + 1;
                    Object obj3 = obj2;
                    cVarArr = u(j7);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (h8.c cVar : cVarArr) {
            if (cVar != null) {
                cVar.q(c8.a0.f1343a);
            }
        }
        return obj;
    }

    public final void t(long j7, long j9, long j10, long j11) {
        long min = Math.min(j9, j7);
        for (long n9 = n(); n9 < min; n9++) {
            Object[] objArr = this.W;
            s8.j.c(objArr);
            u.c(objArr, n9, null);
        }
        this.X = j7;
        this.Y = j9;
        this.Z = (int) (j10 - min);
        this.f3931a0 = (int) (j11 - j10);
    }

    public final h8.c[] u(long j7) {
        int i10;
        long j9;
        long j10;
        long j11;
        h8.c[] cVarArr;
        long j12;
        h8.c[] cVarArr2;
        h9.d[] dVarArr;
        i9.t tVar = u.f3932a;
        h8.c[] cVarArr3 = h9.c.f4502a;
        if (j7 <= this.Y) {
            long n9 = n();
            long j13 = this.Z + n9;
            int i11 = this.U;
            if (i11 == 0 && this.f3931a0 > 0) {
                j13++;
            }
            int i12 = 0;
            if (this.Q != 0 && (dVarArr = this.P) != null) {
                for (h9.d dVar : dVarArr) {
                    if (dVar != null) {
                        long j14 = ((v) dVar).f3935a;
                        if (j14 >= 0 && j14 < j13) {
                            j13 = j14;
                        }
                    }
                }
            }
            if (j13 > this.Y) {
                long n10 = n() + this.Z;
                if (this.Q > 0) {
                    i10 = Math.min(this.f3931a0, i11 - ((int) (n10 - j13)));
                } else {
                    i10 = this.f3931a0;
                }
                long j15 = this.f3931a0 + n10;
                if (i10 > 0) {
                    j11 = 1;
                    Object[] objArr = this.W;
                    s8.j.c(objArr);
                    j9 = n9;
                    h8.c[] cVarArr4 = new h8.c[i10];
                    long j16 = n10;
                    while (true) {
                        if (n10 < j15) {
                            cVarArr2 = cVarArr4;
                            Object obj = objArr[(objArr.length - 1) & ((int) n10)];
                            if (obj != tVar) {
                                s8.j.d("null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter", obj);
                                r rVar = (r) obj;
                                int i13 = i12 + 1;
                                j10 = j13;
                                cVarArr2[i12] = rVar.S;
                                u.c(objArr, n10, tVar);
                                u.c(objArr, j16, rVar.R);
                                j16++;
                                if (i13 >= i10) {
                                    break;
                                }
                                i12 = i13;
                            } else {
                                j10 = j13;
                            }
                            n10++;
                            cVarArr4 = cVarArr2;
                            j13 = j10;
                        } else {
                            cVarArr2 = cVarArr4;
                            j10 = j13;
                            break;
                        }
                    }
                    n10 = j16;
                    cVarArr = cVarArr2;
                } else {
                    j9 = n9;
                    j10 = j13;
                    j11 = 1;
                    cVarArr = cVarArr3;
                }
                int i14 = (int) (n10 - j9);
                if (this.Q == 0) {
                    j12 = n10;
                } else {
                    j12 = j10;
                }
                long max = Math.max(this.X, n10 - Math.min(this.T, i14));
                if (i11 == 0 && max < j15) {
                    Object[] objArr2 = this.W;
                    s8.j.c(objArr2);
                    if (s8.j.b(objArr2[((int) max) & (objArr2.length - 1)], tVar)) {
                        n10 += j11;
                        max += j11;
                    }
                }
                t(max, j12, n10, j15);
                h();
                if (cVarArr.length == 0) {
                    return cVarArr;
                }
                return m(cVarArr);
            }
        }
        return cVarArr3;
    }
}
