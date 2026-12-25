package f1;

import android.view.ViewTreeObserver;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q2 {

    /* renamed from: a, reason: collision with root package name */
    public k2 f3434a;

    /* renamed from: b, reason: collision with root package name */
    public d1.i f3435b;

    /* renamed from: c, reason: collision with root package name */
    public t0 f3436c;

    /* renamed from: d, reason: collision with root package name */
    public n1 f3437d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public q3.d f3438f;

    /* renamed from: g, reason: collision with root package name */
    public final j2 f3439g;

    /* renamed from: h, reason: collision with root package name */
    public final f2 f3440h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f3441i;

    /* renamed from: j, reason: collision with root package name */
    public int f3442j = 1;

    /* renamed from: k, reason: collision with root package name */
    public v1 f3443k = c2.f3340b;

    /* renamed from: l, reason: collision with root package name */
    public final o2 f3444l = new o2(this);

    /* renamed from: m, reason: collision with root package name */
    public final a8.m f3445m = new a8.m(27, this);

    public q2(k2 k2Var, d1.i iVar, t0 t0Var, n1 n1Var, boolean z3, q3.d dVar, j2 j2Var, f2 f2Var) {
        this.f3434a = k2Var;
        this.f3435b = iVar;
        this.f3436c = t0Var;
        this.f3437d = n1Var;
        this.e = z3;
        this.f3438f = dVar;
        this.f3439g = j2Var;
        this.f3440h = f2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, s8.t] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r12, j8.c r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof f1.l2
            if (r0 == 0) goto L13
            r0 = r14
            f1.l2 r0 = (f1.l2) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            f1.l2 r0 = new f1.l2
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.T
            i8.a r1 = i8.a.P
            int r2 = r0.V
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            s8.t r12 = r0.S
            za.b.H(r14)     // Catch: java.lang.Throwable -> L2b
            r6 = r11
            goto L59
        L2b:
            r0 = move-exception
            r12 = r0
            r6 = r11
            goto L69
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            za.b.H(r14)
            s8.t r7 = new s8.t
            r7.<init>()
            r7.P = r12
            r11.f3441i = r4
            d1.g1 r14 = d1.g1.P     // Catch: java.lang.Throwable -> L66
            f1.n2 r5 = new f1.n2     // Catch: java.lang.Throwable -> L66
            r10 = 0
            r6 = r11
            r8 = r12
            r5.<init>(r6, r7, r8, r10)     // Catch: java.lang.Throwable -> L63
            r0.S = r7     // Catch: java.lang.Throwable -> L63
            r0.V = r4     // Catch: java.lang.Throwable -> L63
            java.lang.Object r11 = r6.f(r14, r5, r0)     // Catch: java.lang.Throwable -> L63
            if (r11 != r1) goto L58
            return r1
        L58:
            r12 = r7
        L59:
            r6.f3441i = r3
            long r11 = r12.P
            u4.q r13 = new u4.q
            r13.<init>(r11)
            return r13
        L63:
            r0 = move-exception
        L64:
            r12 = r0
            goto L69
        L66:
            r0 = move-exception
            r6 = r11
            goto L64
        L69:
            r6.f3441i = r3
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.q2.a(long, j8.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if ((r6 instanceof f1.k) != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r4, boolean r6, j8.i r7) {
        /*
            r3 = this;
            c8.a0 r0 = c8.a0.f1343a
            if (r6 == 0) goto Ld
            f1.t0 r6 = r3.f3436c
            com.oxprobabillity.hardtack.cm r1 = f1.c2.f3339a
            boolean r6 = r6 instanceof f1.k
            if (r6 == 0) goto Ld
            goto L51
        Ld:
            f1.n1 r6 = r3.f3437d
            f1.n1 r1 = f1.n1.Q
            r2 = 0
            if (r6 != r1) goto L1a
            r6 = 1
        L15:
            long r4 = u4.q.a(r4, r2, r2, r6)
            goto L1c
        L1a:
            r6 = 2
            goto L15
        L1c:
            f1.p2 r6 = new f1.p2
            r1 = 0
            r6.<init>(r3, r1)
            d1.i r1 = r3.f3435b
            if (r1 == 0) goto L3f
            f1.k2 r2 = r3.f3434a
            boolean r2 = r2.c()
            if (r2 != 0) goto L36
            f1.k2 r3 = r3.f3434a
            boolean r3 = r3.a()
            if (r3 == 0) goto L3f
        L36:
            java.lang.Object r3 = r1.b(r4, r6, r7)
            i8.a r4 = i8.a.P
            if (r3 != r4) goto L51
            return r3
        L3f:
            f1.p2 r3 = new f1.p2
            f1.q2 r6 = r6.W
            r3.<init>(r6, r7)
            r3.V = r4
            java.lang.Object r3 = r3.o(r0)
            i8.a r4 = i8.a.P
            if (r3 != r4) goto L51
            return r3
        L51:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.q2.b(long, boolean, j8.i):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r6v16, types: [x3.a2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [m2.e] */
    public final long c(v1 v1Var, long j7, int i10) {
        int i11;
        q3.i iVar;
        long j9;
        long a10;
        q3.i iVar2;
        long j10;
        long j11;
        q3.i iVar3;
        x3.z0 z0Var;
        y2.q qVar;
        x3.a2 a2Var;
        x3.z0 z0Var2;
        y2.q qVar2;
        q3.i iVar4 = this.f3438f.f7647a;
        int i12 = 262144;
        Object obj = null;
        if (iVar4 != null && iVar4.f9666c0) {
            if (!iVar4.P.f9666c0) {
                u3.a.b("visitAncestors called on an unattached node");
            }
            y2.q qVar3 = iVar4.P.T;
            x3.f0 v10 = x3.l.v(iVar4);
            loop0: while (true) {
                if (v10 != null) {
                    if ((v10.v0.f9446f.S & i12) != 0) {
                        while (qVar3 != null) {
                            if ((qVar3.R & i12) != 0) {
                                m2.e eVar = null;
                                x3.k kVar = qVar3;
                                while (kVar != 0) {
                                    if (kVar instanceof x3.a2) {
                                        a2Var = (x3.a2) kVar;
                                        i11 = i12;
                                        if (s8.j.b(iVar4.l(), a2Var.l()) && q3.i.class == a2Var.getClass()) {
                                            break loop0;
                                        }
                                    } else {
                                        i11 = i12;
                                        if ((kVar.R & i11) != 0 && (kVar instanceof x3.k)) {
                                            y2.q qVar4 = kVar.f9352e0;
                                            int i13 = 0;
                                            qVar2 = kVar;
                                            eVar = eVar;
                                            while (qVar4 != null) {
                                                if ((qVar4.R & i11) != 0) {
                                                    i13++;
                                                    eVar = eVar;
                                                    if (i13 == 1) {
                                                        qVar2 = qVar4;
                                                    } else {
                                                        if (eVar == null) {
                                                            eVar = new m2.e(new y2.q[16]);
                                                        }
                                                        if (qVar2 != null) {
                                                            eVar.b(qVar2);
                                                            qVar2 = null;
                                                        }
                                                        eVar.b(qVar4);
                                                    }
                                                }
                                                qVar4 = qVar4.U;
                                                qVar2 = qVar2;
                                                eVar = eVar;
                                            }
                                            if (i13 == 1) {
                                                i12 = i11;
                                                kVar = qVar2;
                                                eVar = eVar;
                                            }
                                        }
                                    }
                                    qVar2 = x3.l.e(eVar);
                                    i12 = i11;
                                    kVar = qVar2;
                                    eVar = eVar;
                                }
                            }
                            qVar3 = qVar3.T;
                            i12 = i12;
                        }
                    }
                    int i14 = i12;
                    v10 = v10.u();
                    if (v10 != null && (z0Var2 = v10.v0) != null) {
                        qVar3 = z0Var2.e;
                    } else {
                        qVar3 = null;
                    }
                    i12 = i14;
                } else {
                    i11 = i12;
                    a2Var = null;
                    break;
                }
            }
            iVar = (q3.i) a2Var;
        } else {
            i11 = 262144;
            iVar = null;
        }
        if (iVar != null) {
            j9 = iVar.i(j7, i10);
        } else {
            j9 = 0;
        }
        long e = e3.b.e(j7, j9);
        if (this.f3437d == n1.Q) {
            a10 = e3.b.a(0.0f, 1, e);
        } else {
            a10 = e3.b.a(0.0f, 2, e);
        }
        long e10 = e(h(v1Var.a(g(e(a10)))));
        j2 j2Var = this.f3439g;
        if (j2Var.f9666c0) {
            ViewTreeObserver viewTreeObserver = ((y3.t) x3.l.w(j2Var)).getViewTreeObserver();
            try {
                if (y3.t.E1 == null) {
                    Method declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    declaredMethod.setAccessible(true);
                    y3.t.E1 = declaredMethod;
                }
                Method method = y3.t.E1;
                if (method != null) {
                    method.invoke(viewTreeObserver, null);
                }
            } catch (Exception unused) {
            }
        }
        long e11 = e3.b.e(e, e10);
        q3.i iVar5 = this.f3438f.f7647a;
        if (iVar5 != null && iVar5.f9666c0) {
            if (!iVar5.P.f9666c0) {
                u3.a.b("visitAncestors called on an unattached node");
            }
            y2.q qVar5 = iVar5.P.T;
            x3.f0 v11 = x3.l.v(iVar5);
            loop3: while (true) {
                if (v11 != null) {
                    if ((v11.v0.f9446f.S & i11) != 0) {
                        while (qVar5 != null) {
                            if ((qVar5.R & i11) != 0) {
                                x3.k kVar2 = qVar5;
                                ?? r72 = obj;
                                while (kVar2 != 0) {
                                    if (kVar2 instanceof x3.a2) {
                                        ?? r62 = (x3.a2) kVar2;
                                        if (s8.j.b(iVar5.l(), r62.l()) && q3.i.class == r62.getClass()) {
                                            iVar3 = r62;
                                            break loop3;
                                        }
                                    } else if ((kVar2.R & i11) != 0 && (kVar2 instanceof x3.k)) {
                                        y2.q qVar6 = kVar2.f9352e0;
                                        int i15 = 0;
                                        qVar = kVar2;
                                        r72 = r72;
                                        while (qVar6 != null) {
                                            if ((qVar6.R & i11) != 0) {
                                                i15++;
                                                r72 = r72;
                                                if (i15 == 1) {
                                                    qVar = qVar6;
                                                } else {
                                                    if (r72 == 0) {
                                                        r72 = new m2.e(new y2.q[16]);
                                                    }
                                                    if (qVar != null) {
                                                        r72.b(qVar);
                                                        qVar = null;
                                                    }
                                                    r72.b(qVar6);
                                                }
                                            }
                                            qVar6 = qVar6.U;
                                            qVar = qVar;
                                            r72 = r72;
                                        }
                                        if (i15 == 1) {
                                            kVar2 = qVar;
                                            r72 = r72;
                                        }
                                    }
                                    qVar = x3.l.e(r72);
                                    kVar2 = qVar;
                                    r72 = r72;
                                }
                            }
                            qVar5 = qVar5.T;
                            obj = null;
                        }
                    }
                    v11 = v11.u();
                    if (v11 != null && (z0Var = v11.v0) != null) {
                        qVar5 = z0Var.e;
                    } else {
                        qVar5 = null;
                    }
                    obj = null;
                } else {
                    iVar3 = null;
                    break;
                }
            }
            iVar2 = iVar3;
        } else {
            iVar2 = null;
        }
        if (iVar2 != null) {
            j11 = iVar2.M(e10, i10, e11);
            j10 = e10;
        } else {
            j10 = e10;
            j11 = 0;
        }
        return e3.b.f(e3.b.f(j9, j10), j11);
    }

    public final float d(float f10) {
        if (this.e) {
            return f10 * (-1);
        }
        return f10;
    }

    public final long e(long j7) {
        if (this.e) {
            return e3.b.g(-1.0f, j7);
        }
        return j7;
    }

    public final Object f(d1.g1 g1Var, r8.e eVar, j8.c cVar) {
        Object d10 = this.f3434a.d(g1Var, new a1.e0(this, eVar, (h8.c) null, 17), cVar);
        if (d10 == i8.a.P) {
            return d10;
        }
        return c8.a0.f1343a;
    }

    public final float g(long j7) {
        long j9;
        if (this.f3437d == n1.Q) {
            j9 = j7 >> 32;
        } else {
            j9 = j7 & 4294967295L;
        }
        return Float.intBitsToFloat((int) j9);
    }

    public final long h(float f10) {
        if (f10 == 0.0f) {
            return 0L;
        }
        if (this.f3437d == n1.Q) {
            return (Float.floatToRawIntBits(f10) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
        }
        return (Float.floatToRawIntBits(f10) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    public final float i(long j7) {
        int i10 = (int) (4294967295L & j7);
        int i11 = (int) (j7 >> 32);
        if (((float) Math.atan2(Math.abs(Float.intBitsToFloat(i10)), Math.abs(Float.intBitsToFloat(i11)))) >= 0.7853981633974483d) {
            if (this.f3437d != n1.P) {
                return 0.0f;
            }
            return Float.intBitsToFloat(i10);
        }
        if (this.f3437d != n1.Q) {
            return 0.0f;
        }
        return Float.intBitsToFloat(i11);
    }
}
