package d3;

import x3.c1;
import x3.f0;
import x3.z0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d {
    public static final boolean A(int i10, a1.k kVar, c0 c0Var, e3.c cVar) {
        c0 g5;
        m2.e eVar = new m2.e(new c0[16]);
        if (!c0Var.P.f9666c0) {
            u3.a.b("visitChildren called on an unattached node");
        }
        m2.e eVar2 = new m2.e(new y2.q[16]);
        y2.q qVar = c0Var.P;
        y2.q qVar2 = qVar.U;
        if (qVar2 == null) {
            x3.l.b(eVar2, qVar);
        } else {
            eVar2.b(qVar2);
        }
        while (true) {
            int i11 = eVar2.R;
            if (i11 == 0) {
                break;
            }
            y2.q qVar3 = (y2.q) eVar2.k(i11 - 1);
            if ((qVar3.S & 1024) == 0) {
                x3.l.b(eVar2, qVar3);
            } else {
                while (true) {
                    if (qVar3 == null) {
                        break;
                    }
                    if ((qVar3.R & 1024) != 0) {
                        m2.e eVar3 = null;
                        while (qVar3 != null) {
                            if (qVar3 instanceof c0) {
                                c0 c0Var2 = (c0) qVar3;
                                if (c0Var2.f9666c0) {
                                    eVar.b(c0Var2);
                                }
                            } else if ((qVar3.R & 1024) != 0 && (qVar3 instanceof x3.k)) {
                                int i12 = 0;
                                for (y2.q qVar4 = ((x3.k) qVar3).f9352e0; qVar4 != null; qVar4 = qVar4.U) {
                                    if ((qVar4.R & 1024) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            qVar3 = qVar4;
                                        } else {
                                            if (eVar3 == null) {
                                                eVar3 = new m2.e(new y2.q[16]);
                                            }
                                            if (qVar3 != null) {
                                                eVar3.b(qVar3);
                                                qVar3 = null;
                                            }
                                            eVar3.b(qVar4);
                                        }
                                    }
                                }
                                if (i12 == 1) {
                                }
                            }
                            qVar3 = x3.l.e(eVar3);
                        }
                    } else {
                        qVar3 = qVar3.U;
                    }
                }
            }
        }
        while (eVar.R != 0 && (g5 = g(eVar, cVar, i10)) != null) {
            if (g5.Q0().f2836a) {
                return ((Boolean) kVar.g(g5)).booleanValue();
            }
            if (l(i10, kVar, g5, cVar)) {
                return true;
            }
            eVar.j(g5);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0197 A[EDGE_INSN: B:151:0x0197->B:132:0x0197 BREAK  A[LOOP:5: B:91:0x012c->B:146:0x012c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012e  */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object[], java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean B(d3.c0 r12, d3.c0 r13, int r14, a1.k r15) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d3.d.B(d3.c0, d3.c0, int, a1.k):boolean");
    }

    public static final Boolean C(int i10, a1.k kVar, c0 c0Var, e3.c cVar) {
        int ordinal = c0Var.T0().ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        if (c0Var.Q0().f2836a) {
                            return (Boolean) kVar.g(c0Var);
                        }
                        if (cVar == null) {
                            return Boolean.valueOf(h(c0Var, i10, kVar));
                        }
                        return Boolean.valueOf(A(i10, kVar, c0Var, cVar));
                    }
                    throw new RuntimeException();
                }
            } else {
                c0 n9 = n(c0Var);
                if (n9 != null) {
                    int ordinal2 = n9.T0().ordinal();
                    if (ordinal2 != 0) {
                        if (ordinal2 != 1) {
                            if (ordinal2 != 2) {
                                if (ordinal2 != 3) {
                                    throw new RuntimeException();
                                }
                                throw new IllegalStateException("ActiveParent must have a focusedChild");
                            }
                        } else {
                            Boolean C = C(i10, kVar, n9, cVar);
                            if (!s8.j.b(C, Boolean.FALSE)) {
                                return C;
                            }
                            if (cVar == null) {
                                if (n9.T0() == a0.Q) {
                                    c0 f10 = f(n9);
                                    if (f10 != null) {
                                        cVar = i(f10);
                                    } else {
                                        throw new IllegalStateException("ActiveParent must have a focusedChild");
                                    }
                                } else {
                                    throw new IllegalStateException("Searching for active node in inactive hierarchy");
                                }
                            }
                            return Boolean.valueOf(l(i10, kVar, c0Var, cVar));
                        }
                    }
                    if (cVar == null) {
                        cVar = i(n9);
                    }
                    return Boolean.valueOf(l(i10, kVar, c0Var, cVar));
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
        }
        return Boolean.valueOf(h(c0Var, i10, kVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean a(d3.c0 r7, a1.k r8) {
        /*
            d3.a0 r0 = r7.T0()
            int r0 = r0.ordinal()
            if (r0 == 0) goto L89
            r1 = 3
            r2 = 0
            r3 = 2
            r4 = 1
            if (r0 == r4) goto L37
            if (r0 == r3) goto L89
            if (r0 != r1) goto L31
            boolean r0 = x(r7, r8)
            if (r0 != 0) goto L7d
            d3.t r0 = r7.Q0()
            boolean r0 = r0.f2836a
            if (r0 == 0) goto L2d
            java.lang.Object r7 = r8.g(r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            goto L2e
        L2d:
            r7 = r2
        L2e:
            if (r7 == 0) goto L7c
            goto L7d
        L31:
            c8.f r7 = new c8.f
            r7.<init>()
            throw r7
        L37:
            d3.c0 r0 = n(r7)
            java.lang.String r5 = "ActiveParent must have a focusedChild"
            if (r0 == 0) goto L83
            d3.a0 r6 = r0.T0()
            int r6 = r6.ordinal()
            if (r6 == 0) goto L7e
            if (r6 == r4) goto L5b
            if (r6 == r3) goto L7e
            if (r6 == r1) goto L55
            c8.f r7 = new c8.f
            r7.<init>()
            throw r7
        L55:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r5)
            throw r7
        L5b:
            boolean r1 = a(r0, r8)
            if (r1 != 0) goto L7d
            boolean r7 = m(r7, r0, r3, r8)
            if (r7 != 0) goto L7d
            d3.t r7 = r0.Q0()
            boolean r7 = r7.f2836a
            if (r7 == 0) goto L7c
            java.lang.Object r7 = r8.g(r0)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L7c
            goto L7d
        L7c:
            return r2
        L7d:
            return r4
        L7e:
            boolean r7 = m(r7, r0, r3, r8)
            return r7
        L83:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r5)
            throw r7
        L89:
            boolean r7 = x(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: d3.d.a(d3.c0, a1.k):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004a, code lost:
    
        if (r21 != 3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004d, code lost:
    
        if (r21 != 4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0050, code lost:
    
        if (r21 != 3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        r1 = r11 - r19.f3044c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006d, code lost:
    
        if (r1 >= 0.0f) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006f, code lost:
    
        r1 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
    
        if (r21 != 3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0073, code lost:
    
        r11 = r11 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0087, code lost:
    
        if (r11 >= 1.0f) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0089, code lost:
    
        r11 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008c, code lost:
    
        if (r1 >= r11) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        if (r21 != 4) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        r11 = r2 - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
    
        if (r21 != 5) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007c, code lost:
    
        r11 = r9 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        if (r21 != 6) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0081, code lost:
    
        r11 = r6 - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
    
        throw new java.lang.IllegalStateException("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0057, code lost:
    
        if (r21 != 4) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0059, code lost:
    
        r1 = r19.f3042a - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x005d, code lost:
    
        if (r21 != 5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005f, code lost:
    
        r1 = r9 - r19.f3045d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
    
        if (r21 != 6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0066, code lost:
    
        r1 = r19.f3043b - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009b, code lost:
    
        throw new java.lang.IllegalStateException("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x004f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x003a, code lost:
    
        if (r10 <= r7) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0041, code lost:
    
        if (r9 >= r6) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0048, code lost:
    
        if (r8 <= r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0033, code lost:
    
        if (r11 >= r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x009c, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean b(e3.c r18, e3.c r19, e3.c r20, int r21) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            boolean r4 = c(r3, r2, r0)
            float r5 = r2.f3043b
            float r6 = r2.f3045d
            float r7 = r2.f3042a
            float r2 = r2.f3044c
            float r8 = r0.f3045d
            float r9 = r0.f3043b
            float r10 = r0.f3044c
            float r11 = r0.f3042a
            r12 = 0
            if (r4 != 0) goto La3
            boolean r0 = c(r3, r1, r0)
            if (r0 != 0) goto L27
            goto La3
        L27:
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            r13 = 6
            r14 = 5
            r15 = 4
            r18 = 1
            r0 = 3
            if (r3 != r0) goto L36
            int r16 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r16 < 0) goto L9c
            goto L4a
        L36:
            if (r3 != r15) goto L3d
            int r16 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r16 > 0) goto L9c
            goto L4a
        L3d:
            if (r3 != r14) goto L44
            int r16 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r16 < 0) goto L9c
            goto L4a
        L44:
            if (r3 != r13) goto L9d
            int r16 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r16 > 0) goto L9c
        L4a:
            if (r3 != r0) goto L4d
            goto L4f
        L4d:
            if (r3 != r15) goto L50
        L4f:
            return r18
        L50:
            if (r3 != r0) goto L57
            float r1 = r1.f3044c
            float r1 = r11 - r1
            goto L69
        L57:
            if (r3 != r15) goto L5d
            float r1 = r1.f3042a
            float r1 = r1 - r10
            goto L69
        L5d:
            if (r3 != r14) goto L64
            float r1 = r1.f3045d
            float r1 = r9 - r1
            goto L69
        L64:
            if (r3 != r13) goto L96
            float r1 = r1.f3043b
            float r1 = r1 - r8
        L69:
            r16 = 0
            int r17 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r17 >= 0) goto L71
            r1 = r16
        L71:
            if (r3 != r0) goto L75
            float r11 = r11 - r7
            goto L83
        L75:
            if (r3 != r15) goto L7a
            float r11 = r2 - r10
            goto L83
        L7a:
            if (r3 != r14) goto L7f
            float r11 = r9 - r5
            goto L83
        L7f:
            if (r3 != r13) goto L90
            float r11 = r6 - r8
        L83:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r2 >= 0) goto L8a
            r11 = r0
        L8a:
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 >= 0) goto L8f
            return r18
        L8f:
            return r12
        L90:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        L96:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        L9c:
            return r18
        L9d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        La3:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: d3.d.b(e3.c, e3.c, e3.c, int):boolean");
    }

    public static final boolean c(int i10, e3.c cVar, e3.c cVar2) {
        if (i10 == 3 || i10 == 4) {
            if (cVar.f3045d <= cVar2.f3043b || cVar.f3043b >= cVar2.f3045d) {
                return false;
            }
            return true;
        }
        if (i10 == 5 || i10 == 6) {
            if (cVar.f3044c <= cVar2.f3042a || cVar.f3042a >= cVar2.f3044c) {
                return false;
            }
            return true;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    public static final boolean d(c0 c0Var, boolean z3) {
        boolean z10;
        int ordinal = c0Var.T0().ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        throw new RuntimeException();
                    }
                } else {
                    return z3;
                }
            } else {
                c0 n9 = n(c0Var);
                if (n9 != null) {
                    z10 = d(n9, z3);
                } else {
                    z10 = true;
                }
                if (z10) {
                    c0Var.P0(a0.Q, a0.R);
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public static final void e(c0 c0Var, m2.e eVar) {
        if (!c0Var.P.f9666c0) {
            u3.a.b("visitChildren called on an unattached node");
        }
        m2.e eVar2 = new m2.e(new y2.q[16]);
        y2.q qVar = c0Var.P;
        y2.q qVar2 = qVar.U;
        if (qVar2 == null) {
            x3.l.b(eVar2, qVar);
        } else {
            eVar2.b(qVar2);
        }
        while (true) {
            int i10 = eVar2.R;
            if (i10 != 0) {
                y2.q qVar3 = (y2.q) eVar2.k(i10 - 1);
                if ((qVar3.S & 1024) == 0) {
                    x3.l.b(eVar2, qVar3);
                } else {
                    while (true) {
                        if (qVar3 == null) {
                            break;
                        }
                        if ((qVar3.R & 1024) != 0) {
                            m2.e eVar3 = null;
                            while (qVar3 != null) {
                                if (qVar3 instanceof c0) {
                                    c0 c0Var2 = (c0) qVar3;
                                    if (c0Var2.f9666c0 && !x3.l.v(c0Var2).G0) {
                                        if (c0Var2.Q0().f2836a) {
                                            eVar.b(c0Var2);
                                        } else {
                                            e(c0Var2, eVar);
                                        }
                                    }
                                } else if ((qVar3.R & 1024) != 0 && (qVar3 instanceof x3.k)) {
                                    int i11 = 0;
                                    for (y2.q qVar4 = ((x3.k) qVar3).f9352e0; qVar4 != null; qVar4 = qVar4.U) {
                                        if ((qVar4.R & 1024) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                qVar3 = qVar4;
                                            } else {
                                                if (eVar3 == null) {
                                                    eVar3 = new m2.e(new y2.q[16]);
                                                }
                                                if (qVar3 != null) {
                                                    eVar3.b(qVar3);
                                                    qVar3 = null;
                                                }
                                                eVar3.b(qVar4);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                qVar3 = x3.l.e(eVar3);
                            }
                        } else {
                            qVar3 = qVar3.U;
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    public static final c0 f(c0 c0Var) {
        c0 g5 = ((p) ((y3.t) x3.l.w(c0Var)).getFocusOwner()).g();
        if (g5 != null && g5.f9666c0) {
            return g5;
        }
        return null;
    }

    public static final c0 g(m2.e eVar, e3.c cVar, int i10) {
        e3.c i11;
        if (i10 == 3) {
            i11 = cVar.i((cVar.f3044c - cVar.f3042a) + 1, 0.0f);
        } else if (i10 == 4) {
            i11 = cVar.i(-((cVar.f3044c - cVar.f3042a) + 1), 0.0f);
        } else if (i10 == 5) {
            i11 = cVar.i(0.0f, (cVar.f3045d - cVar.f3043b) + 1);
        } else if (i10 == 6) {
            i11 = cVar.i(0.0f, -((cVar.f3045d - cVar.f3043b) + 1));
        } else {
            throw new IllegalStateException("This function should only be used for 2-D focus search");
        }
        Object[] objArr = eVar.P;
        int i12 = eVar.R;
        c0 c0Var = null;
        for (int i13 = 0; i13 < i12; i13++) {
            c0 c0Var2 = (c0) objArr[i13];
            if (r(c0Var2)) {
                e3.c i14 = i(c0Var2);
                if (o(i14, i11, cVar, i10)) {
                    c0Var = c0Var2;
                    i11 = i14;
                }
            }
        }
        return c0Var;
    }

    public static final boolean h(c0 c0Var, int i10, r8.c cVar) {
        e3.c cVar2;
        Object obj;
        m2.e eVar = new m2.e(new c0[16]);
        e(c0Var, eVar);
        int i11 = eVar.R;
        if (i11 <= 1) {
            if (i11 == 0) {
                obj = null;
            } else {
                obj = eVar.P[0];
            }
            c0 c0Var2 = (c0) obj;
            if (c0Var2 != null) {
                return ((Boolean) cVar.g(c0Var2)).booleanValue();
            }
        } else {
            if (i10 == 7) {
                i10 = 4;
            }
            if (i10 == 4 || i10 == 6) {
                e3.c i12 = i(c0Var);
                float f10 = i12.f3042a;
                float f11 = i12.f3043b;
                cVar2 = new e3.c(f10, f11, f10, f11);
            } else if (i10 == 3 || i10 == 5) {
                e3.c i13 = i(c0Var);
                float f12 = i13.f3044c;
                float f13 = i13.f3045d;
                cVar2 = new e3.c(f12, f13, f12, f13);
            } else {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            c0 g5 = g(eVar, cVar2, i10);
            if (g5 != null) {
                return ((Boolean) cVar.g(g5)).booleanValue();
            }
        }
        return false;
    }

    public static final e3.c i(c0 c0Var) {
        c1 c1Var;
        if (c0Var.f9666c0 && (c1Var = c0Var.W) != null) {
            v3.u h6 = v3.x.h(c1Var);
            if (!h6.F()) {
                h6 = null;
            }
            if (h6 != null) {
                return c0Var.R0(h6);
            }
        }
        return e3.c.e;
    }

    public static final y2.r j(y2.r rVar, v vVar) {
        return rVar.e(new w(vVar));
    }

    public static final boolean k(c0 c0Var, a1.k kVar) {
        int ordinal = c0Var.T0().ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        if (c0Var.Q0().f2836a) {
                            return ((Boolean) kVar.g(c0Var)).booleanValue();
                        }
                        return y(c0Var, kVar);
                    }
                    throw new RuntimeException();
                }
            } else {
                c0 n9 = n(c0Var);
                if (n9 != null) {
                    if (k(n9, kVar) || m(c0Var, n9, 1, kVar)) {
                        return true;
                    }
                    return false;
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
        }
        return y(c0Var, kVar);
    }

    public static final boolean l(int i10, a1.k kVar, c0 c0Var, e3.c cVar) {
        if (A(i10, kVar, c0Var, cVar)) {
            return true;
        }
        Boolean bool = (Boolean) z(c0Var, i10, new e0(((p) ((y3.t) x3.l.w(c0Var)).getFocusOwner()).g(), c0Var, cVar, i10, kVar, 1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean m(c0 c0Var, c0 c0Var2, int i10, a1.k kVar) {
        if (B(c0Var, c0Var2, i10, kVar)) {
            return true;
        }
        Boolean bool = (Boolean) z(c0Var, i10, new e0(((p) ((y3.t) x3.l.w(c0Var)).getFocusOwner()).g(), c0Var, c0Var2, i10, kVar, 0));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0026, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final d3.c0 n(d3.c0 r8) {
        /*
            y2.q r0 = r8.P
            boolean r0 = r0.f9666c0
            r1 = 0
            if (r0 != 0) goto L9
            goto Lac
        L9:
            if (r0 != 0) goto L10
            java.lang.String r0 = "visitChildren called on an unattached node"
            u3.a.b(r0)
        L10:
            m2.e r0 = new m2.e
            r2 = 16
            y2.q[] r3 = new y2.q[r2]
            r0.<init>(r3)
            y2.q r8 = r8.P
            y2.q r3 = r8.U
            if (r3 != 0) goto L23
            x3.l.b(r0, r8)
            goto L26
        L23:
            r0.b(r3)
        L26:
            int r8 = r0.R
            if (r8 == 0) goto Lac
            int r8 = r8 + (-1)
            java.lang.Object r8 = r0.k(r8)
            y2.q r8 = (y2.q) r8
            int r3 = r8.S
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L3c
            x3.l.b(r0, r8)
            goto L26
        L3c:
            if (r8 == 0) goto L26
            int r3 = r8.R
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto La9
            r3 = r1
        L45:
            if (r8 == 0) goto L26
            boolean r4 = r8 instanceof d3.c0
            r5 = 1
            if (r4 == 0) goto L6e
            d3.c0 r8 = (d3.c0) r8
            y2.q r4 = r8.P
            boolean r4 = r4.f9666c0
            if (r4 == 0) goto La4
            d3.a0 r4 = r8.T0()
            int r4 = r4.ordinal()
            if (r4 == 0) goto L6d
            if (r4 == r5) goto L6d
            r5 = 2
            if (r4 == r5) goto L6d
            r8 = 3
            if (r4 != r8) goto L67
            goto La4
        L67:
            c8.f r8 = new c8.f
            r8.<init>()
            throw r8
        L6d:
            return r8
        L6e:
            int r4 = r8.R
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto La4
            boolean r4 = r8 instanceof x3.k
            if (r4 == 0) goto La4
            r4 = r8
            x3.k r4 = (x3.k) r4
            y2.q r4 = r4.f9352e0
            r6 = 0
        L7e:
            if (r4 == 0) goto La1
            int r7 = r4.R
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L9e
            int r6 = r6 + 1
            if (r6 != r5) goto L8c
            r8 = r4
            goto L9e
        L8c:
            if (r3 != 0) goto L95
            m2.e r3 = new m2.e
            y2.q[] r7 = new y2.q[r2]
            r3.<init>(r7)
        L95:
            if (r8 == 0) goto L9b
            r3.b(r8)
            r8 = r1
        L9b:
            r3.b(r4)
        L9e:
            y2.q r4 = r4.U
            goto L7e
        La1:
            if (r6 != r5) goto La4
            goto L45
        La4:
            y2.q r8 = x3.l.e(r3)
            goto L45
        La9:
            y2.q r8 = r8.U
            goto L3c
        Lac:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d3.d.n(d3.c0):d3.c0");
    }

    public static final boolean o(e3.c cVar, e3.c cVar2, e3.c cVar3, int i10) {
        if (p(i10, cVar, cVar3)) {
            if (p(i10, cVar2, cVar3) && !b(cVar3, cVar, cVar2, i10)) {
                if (!b(cVar3, cVar2, cVar, i10) && q(i10, cVar3, cVar) < q(i10, cVar3, cVar2)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static final boolean p(int i10, e3.c cVar, e3.c cVar2) {
        if (i10 == 3) {
            float f10 = cVar2.f3044c;
            float f11 = cVar2.f3042a;
            float f12 = cVar.f3044c;
            if ((f10 <= f12 && f11 < f12) || f11 <= cVar.f3042a) {
                return false;
            }
            return true;
        }
        if (i10 == 4) {
            float f13 = cVar2.f3042a;
            float f14 = cVar2.f3044c;
            float f15 = cVar.f3042a;
            if ((f13 >= f15 && f14 > f15) || f14 >= cVar.f3044c) {
                return false;
            }
            return true;
        }
        if (i10 == 5) {
            float f16 = cVar2.f3045d;
            float f17 = cVar2.f3043b;
            float f18 = cVar.f3045d;
            if ((f16 <= f18 && f17 < f18) || f17 <= cVar.f3043b) {
                return false;
            }
            return true;
        }
        if (i10 == 6) {
            float f19 = cVar2.f3043b;
            float f20 = cVar2.f3045d;
            float f21 = cVar.f3043b;
            if ((f19 >= f21 && f20 > f21) || f20 >= cVar.f3045d) {
                return false;
            }
            return true;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    public static final long q(int i10, e3.c cVar, e3.c cVar2) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        if (i10 == 3) {
            f10 = cVar.f3042a;
            f11 = cVar2.f3044c;
        } else if (i10 == 4) {
            f10 = cVar2.f3042a;
            f11 = cVar.f3044c;
        } else if (i10 == 5) {
            f10 = cVar.f3043b;
            f11 = cVar2.f3045d;
        } else if (i10 == 6) {
            f10 = cVar2.f3043b;
            f11 = cVar.f3045d;
        } else {
            throw new IllegalStateException("This function should only be used for 2-D focus search");
        }
        float f16 = f10 - f11;
        if (f16 < 0.0f) {
            f16 = 0.0f;
        }
        long j7 = f16;
        if (i10 == 3 || i10 == 4) {
            float f17 = cVar.f3043b;
            f12 = 2;
            f13 = ((cVar.f3045d - f17) / f12) + f17;
            f14 = cVar2.f3043b;
            f15 = cVar2.f3045d;
        } else if (i10 == 5 || i10 == 6) {
            float f18 = cVar.f3042a;
            f12 = 2;
            f13 = ((cVar.f3044c - f18) / f12) + f18;
            f14 = cVar2.f3042a;
            f15 = cVar2.f3044c;
        } else {
            throw new IllegalStateException("This function should only be used for 2-D focus search");
        }
        long j9 = f13 - (((f15 - f14) / f12) + f14);
        return (j9 * j9) + (13 * j7 * j7);
    }

    public static final boolean r(c0 c0Var) {
        f0 f0Var;
        c1 c1Var;
        f0 f0Var2;
        c1 c1Var2 = c0Var.W;
        if (c1Var2 != null && (f0Var = c1Var2.f9264d0) != null && f0Var.I() && (c1Var = c0Var.W) != null && (f0Var2 = c1Var.f9264d0) != null && f0Var2.H()) {
            return true;
        }
        return false;
    }

    public static final y2.r s(y2.r rVar, r8.c cVar) {
        return rVar.e(new c(cVar));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [s8.k, r8.c] */
    public static final b t(c0 c0Var, int i10) {
        int ordinal = c0Var.T0().ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        throw new RuntimeException();
                    }
                } else {
                    return b.Q;
                }
            } else {
                c0 n9 = n(c0Var);
                if (n9 != null) {
                    b t3 = t(n9, i10);
                    b bVar = b.P;
                    if (t3 == bVar) {
                        t3 = null;
                    }
                    if (t3 == null) {
                        if (!c0Var.f2815f0) {
                            c0Var.f2815f0 = true;
                            try {
                                t Q0 = c0Var.Q0();
                                a aVar = new a(i10);
                                p pVar = (p) ((y3.t) x3.l.w(c0Var)).getFocusOwner();
                                c0 g5 = pVar.g();
                                Q0.f2845k.g(aVar);
                                c0 g10 = pVar.g();
                                if (aVar.f2810b) {
                                    v vVar = v.f2847b;
                                    return b.Q;
                                }
                                if (g5 != g10 && g10 != null) {
                                    if (v.f2849d == v.f2848c) {
                                        return b.Q;
                                    }
                                    return b.R;
                                }
                                return bVar;
                            } finally {
                                c0Var.f2815f0 = false;
                            }
                        }
                        return bVar;
                    }
                    return t3;
                }
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
        }
        return b.P;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [s8.k, r8.c] */
    public static final b u(c0 c0Var, int i10) {
        if (!c0Var.f2816g0) {
            c0Var.f2816g0 = true;
            try {
                t Q0 = c0Var.Q0();
                a aVar = new a(i10);
                p pVar = (p) ((y3.t) x3.l.w(c0Var)).getFocusOwner();
                c0 g5 = pVar.g();
                Q0.f2844j.g(aVar);
                c0 g10 = pVar.g();
                if (aVar.f2810b) {
                    v vVar = v.f2847b;
                    return b.Q;
                }
                if (g5 != g10 && g10 != null) {
                    if (v.f2849d == v.f2848c) {
                        return b.Q;
                    }
                    return b.R;
                }
            } finally {
                c0Var.f2816g0 = false;
            }
        }
        return b.P;
    }

    public static final b v(c0 c0Var, int i10) {
        b bVar;
        y2.q qVar;
        z0 z0Var;
        int ordinal = c0Var.T0().ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        if (!c0Var.P.f9666c0) {
                            u3.a.b("visitAncestors called on an unattached node");
                        }
                        y2.q qVar2 = c0Var.P.T;
                        f0 v10 = x3.l.v(c0Var);
                        loop0: while (true) {
                            bVar = null;
                            if (v10 != null) {
                                if ((v10.v0.f9446f.S & 1024) != 0) {
                                    while (qVar2 != null) {
                                        if ((qVar2.R & 1024) != 0) {
                                            qVar = qVar2;
                                            m2.e eVar = null;
                                            while (qVar != null) {
                                                if (qVar instanceof c0) {
                                                    break loop0;
                                                }
                                                if ((qVar.R & 1024) != 0 && (qVar instanceof x3.k)) {
                                                    int i11 = 0;
                                                    for (y2.q qVar3 = ((x3.k) qVar).f9352e0; qVar3 != null; qVar3 = qVar3.U) {
                                                        if ((qVar3.R & 1024) != 0) {
                                                            i11++;
                                                            if (i11 == 1) {
                                                                qVar = qVar3;
                                                            } else {
                                                                if (eVar == null) {
                                                                    eVar = new m2.e(new y2.q[16]);
                                                                }
                                                                if (qVar != null) {
                                                                    eVar.b(qVar);
                                                                    qVar = null;
                                                                }
                                                                eVar.b(qVar3);
                                                            }
                                                        }
                                                    }
                                                    if (i11 == 1) {
                                                    }
                                                }
                                                qVar = x3.l.e(eVar);
                                            }
                                        }
                                        qVar2 = qVar2.T;
                                    }
                                }
                                v10 = v10.u();
                                if (v10 != null && (z0Var = v10.v0) != null) {
                                    qVar2 = z0Var.e;
                                } else {
                                    qVar2 = null;
                                }
                            } else {
                                qVar = null;
                                break;
                            }
                        }
                        c0 c0Var2 = (c0) qVar;
                        if (c0Var2 == null) {
                            return b.P;
                        }
                        int ordinal2 = c0Var2.T0().ordinal();
                        if (ordinal2 != 0) {
                            if (ordinal2 != 1) {
                                if (ordinal2 != 2) {
                                    if (ordinal2 == 3) {
                                        b v11 = v(c0Var2, i10);
                                        if (v11 != b.P) {
                                            bVar = v11;
                                        }
                                        if (bVar == null) {
                                            return u(c0Var2, i10);
                                        }
                                        return bVar;
                                    }
                                    throw new RuntimeException();
                                }
                                return b.Q;
                            }
                            return v(c0Var2, i10);
                        }
                        return u(c0Var2, i10);
                    }
                    throw new RuntimeException();
                }
            } else {
                c0 n9 = n(c0Var);
                if (n9 != null) {
                    return t(n9, i10);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
        }
        return b.P;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v33, types: [java.lang.Object[], java.lang.Object] */
    public static final boolean w(c0 c0Var) {
        m2.e eVar;
        a0 a0Var;
        z0 z0Var;
        char c10;
        Boolean bool;
        z0 z0Var2;
        p pVar = (p) ((y3.t) x3.l.w(c0Var)).getFocusOwner();
        c0 g5 = pVar.g();
        a0 T0 = c0Var.T0();
        if (g5 == c0Var) {
            c0Var.P0(T0, T0);
            return true;
        }
        int i10 = 0;
        if ((g5 == null || g5.f2813d0) && !c0Var.f2813d0 && !((p) ((y3.t) x3.l.w(c0Var)).getFocusOwner()).f2828a.B()) {
            return false;
        }
        char c11 = 16;
        if (g5 != null) {
            eVar = new m2.e(new c0[16]);
            if (!g5.P.f9666c0) {
                u3.a.b("visitAncestors called on an unattached node");
            }
            y2.q qVar = g5.P.T;
            f0 v10 = x3.l.v(g5);
            while (v10 != null) {
                if ((v10.v0.f9446f.S & 1024) != 0) {
                    while (qVar != null) {
                        if ((qVar.R & 1024) != 0) {
                            y2.q qVar2 = qVar;
                            m2.e eVar2 = null;
                            while (qVar2 != null) {
                                if (qVar2 instanceof c0) {
                                    eVar.b((c0) qVar2);
                                } else if ((qVar2.R & 1024) != 0 && (qVar2 instanceof x3.k)) {
                                    int i11 = 0;
                                    for (y2.q qVar3 = ((x3.k) qVar2).f9352e0; qVar3 != null; qVar3 = qVar3.U) {
                                        if ((qVar3.R & 1024) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                qVar2 = qVar3;
                                            } else {
                                                if (eVar2 == null) {
                                                    eVar2 = new m2.e(new y2.q[16]);
                                                }
                                                if (qVar2 != null) {
                                                    eVar2.b(qVar2);
                                                    qVar2 = null;
                                                }
                                                eVar2.b(qVar3);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                qVar2 = x3.l.e(eVar2);
                            }
                        }
                        qVar = qVar.T;
                    }
                }
                v10 = v10.u();
                if (v10 != null && (z0Var2 = v10.v0) != null) {
                    qVar = z0Var2.e;
                } else {
                    qVar = null;
                }
            }
        } else {
            eVar = null;
        }
        c0[] c0VarArr = new c0[16];
        if (!c0Var.P.f9666c0) {
            u3.a.b("visitAncestors called on an unattached node");
        }
        y2.q qVar4 = c0Var.P.T;
        f0 v11 = x3.l.v(c0Var);
        int i12 = 1;
        int i13 = 0;
        while (v11 != null) {
            if ((v11.v0.f9446f.S & 1024) != 0) {
                while (qVar4 != null) {
                    if ((qVar4.R & 1024) != 0) {
                        y2.q qVar5 = qVar4;
                        m2.e eVar3 = null;
                        while (qVar5 != null) {
                            if (qVar5 instanceof c0) {
                                c0 c0Var2 = (c0) qVar5;
                                if (eVar != null) {
                                    bool = Boolean.valueOf(eVar.j(c0Var2));
                                } else {
                                    bool = null;
                                }
                                if (bool == null || !bool.booleanValue()) {
                                    int i14 = i13 + 1;
                                    if (c0VarArr.length < i14) {
                                        int length = c0VarArr.length;
                                        ?? r4 = new Object[Math.max(i14, length * 2)];
                                        System.arraycopy(c0VarArr, i10, r4, i10, length);
                                        c0VarArr = r4;
                                    }
                                    c0VarArr[i13] = c0Var2;
                                    i13 = i14;
                                }
                                if (c0Var2 == g5) {
                                    i12 = i10;
                                }
                            } else if ((qVar5.R & 1024) != 0 && (qVar5 instanceof x3.k)) {
                                int i15 = i10;
                                for (y2.q qVar6 = ((x3.k) qVar5).f9352e0; qVar6 != null; qVar6 = qVar6.U) {
                                    if ((qVar6.R & 1024) != 0) {
                                        i15++;
                                        if (i15 == 1) {
                                            qVar5 = qVar6;
                                        } else {
                                            if (eVar3 == null) {
                                                eVar3 = new m2.e(new y2.q[16]);
                                            }
                                            if (qVar5 != null) {
                                                eVar3.b(qVar5);
                                                qVar5 = null;
                                            }
                                            eVar3.b(qVar6);
                                        }
                                    }
                                }
                                c10 = 16;
                                if (i15 == 1) {
                                    c11 = 16;
                                    i10 = 0;
                                }
                                qVar5 = x3.l.e(eVar3);
                                c11 = c10;
                                i10 = 0;
                            }
                            c10 = 16;
                            qVar5 = x3.l.e(eVar3);
                            c11 = c10;
                            i10 = 0;
                        }
                    }
                    qVar4 = qVar4.T;
                    c11 = c11;
                    i10 = 0;
                }
            }
            char c12 = c11;
            v11 = v11.u();
            if (v11 != null && (z0Var = v11.v0) != null) {
                qVar4 = z0Var.e;
            } else {
                qVar4 = null;
            }
            c11 = c12;
            i10 = 0;
        }
        if (i12 == 0 || g5 == null || d(g5, false)) {
            x3.l.r(c0Var, new a1.c0(1, c0Var));
            int ordinal = c0Var.T0().ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal != 3) {
                            throw new RuntimeException();
                        }
                    }
                }
                ((p) ((y3.t) x3.l.w(c0Var)).getFocusOwner()).j(c0Var);
            }
            if (i12 != 0 && g5 != null) {
                g5.P0(a0.P, a0.R);
            }
            if (eVar != null) {
                int i16 = eVar.R - 1;
                Object[] objArr = eVar.P;
                if (i16 < objArr.length) {
                    while (i16 >= 0) {
                        c0 c0Var3 = (c0) objArr[i16];
                        if (pVar.g() != c0Var) {
                            break;
                        }
                        c0Var3.P0(a0.Q, a0.R);
                        i16--;
                    }
                }
            }
            int i17 = i13 - 1;
            if (i17 < c0VarArr.length) {
                while (i17 >= 0) {
                    c0 c0Var4 = c0VarArr[i17];
                    if (pVar.g() != c0Var) {
                        break;
                    }
                    if (c0Var4 == g5) {
                        a0Var = a0.P;
                    } else {
                        a0Var = a0.R;
                    }
                    c0Var4.P0(a0Var, a0.Q);
                    i17--;
                }
            }
            if (pVar.g() == c0Var) {
                c0Var.P0(T0, a0.P);
                if (pVar.g() != c0Var) {
                    break;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object[], java.lang.Object] */
    public static final boolean x(c0 c0Var, a1.k kVar) {
        c0[] c0VarArr = new c0[16];
        if (!c0Var.P.f9666c0) {
            u3.a.b("visitChildren called on an unattached node");
        }
        m2.e eVar = new m2.e(new y2.q[16]);
        y2.q qVar = c0Var.P;
        y2.q qVar2 = qVar.U;
        if (qVar2 == null) {
            x3.l.b(eVar, qVar);
        } else {
            eVar.b(qVar2);
        }
        int i10 = 0;
        while (true) {
            int i11 = eVar.R;
            if (i11 == 0) {
                break;
            }
            y2.q qVar3 = (y2.q) eVar.k(i11 - 1);
            if ((qVar3.S & 1024) == 0) {
                x3.l.b(eVar, qVar3);
            } else {
                while (true) {
                    if (qVar3 == null) {
                        break;
                    }
                    if ((qVar3.R & 1024) != 0) {
                        m2.e eVar2 = null;
                        while (qVar3 != null) {
                            if (qVar3 instanceof c0) {
                                c0 c0Var2 = (c0) qVar3;
                                int i12 = i10 + 1;
                                if (c0VarArr.length < i12) {
                                    int length = c0VarArr.length;
                                    ?? r10 = new Object[Math.max(i12, length * 2)];
                                    System.arraycopy(c0VarArr, 0, r10, 0, length);
                                    c0VarArr = r10;
                                }
                                c0VarArr[i10] = c0Var2;
                                i10 = i12;
                            } else if ((qVar3.R & 1024) != 0 && (qVar3 instanceof x3.k)) {
                                int i13 = 0;
                                for (y2.q qVar4 = ((x3.k) qVar3).f9352e0; qVar4 != null; qVar4 = qVar4.U) {
                                    if ((qVar4.R & 1024) != 0) {
                                        i13++;
                                        if (i13 == 1) {
                                            qVar3 = qVar4;
                                        } else {
                                            if (eVar2 == null) {
                                                eVar2 = new m2.e(new y2.q[16]);
                                            }
                                            if (qVar3 != null) {
                                                eVar2.b(qVar3);
                                                qVar3 = null;
                                            }
                                            eVar2.b(qVar4);
                                        }
                                    }
                                }
                                if (i13 == 1) {
                                }
                            }
                            qVar3 = x3.l.e(eVar2);
                        }
                    } else {
                        qVar3 = qVar3.U;
                    }
                }
            }
        }
        d8.l.o0(c0VarArr, d0.P, 0, i10);
        int i14 = i10 - 1;
        if (i14 < c0VarArr.length) {
            while (i14 >= 0) {
                c0 c0Var3 = c0VarArr[i14];
                if (r(c0Var3) && a(c0Var3, kVar)) {
                    return true;
                }
                i14--;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object[], java.lang.Object] */
    public static final boolean y(c0 c0Var, a1.k kVar) {
        c0[] c0VarArr = new c0[16];
        if (!c0Var.P.f9666c0) {
            u3.a.b("visitChildren called on an unattached node");
        }
        m2.e eVar = new m2.e(new y2.q[16]);
        y2.q qVar = c0Var.P;
        y2.q qVar2 = qVar.U;
        if (qVar2 == null) {
            x3.l.b(eVar, qVar);
        } else {
            eVar.b(qVar2);
        }
        int i10 = 0;
        while (true) {
            int i11 = eVar.R;
            if (i11 == 0) {
                break;
            }
            y2.q qVar3 = (y2.q) eVar.k(i11 - 1);
            if ((qVar3.S & 1024) == 0) {
                x3.l.b(eVar, qVar3);
            } else {
                while (true) {
                    if (qVar3 == null) {
                        break;
                    }
                    if ((qVar3.R & 1024) != 0) {
                        m2.e eVar2 = null;
                        while (qVar3 != null) {
                            if (qVar3 instanceof c0) {
                                c0 c0Var2 = (c0) qVar3;
                                int i12 = i10 + 1;
                                if (c0VarArr.length < i12) {
                                    int length = c0VarArr.length;
                                    ?? r10 = new Object[Math.max(i12, length * 2)];
                                    System.arraycopy(c0VarArr, 0, r10, 0, length);
                                    c0VarArr = r10;
                                }
                                c0VarArr[i10] = c0Var2;
                                i10 = i12;
                            } else if ((qVar3.R & 1024) != 0 && (qVar3 instanceof x3.k)) {
                                int i13 = 0;
                                for (y2.q qVar4 = ((x3.k) qVar3).f9352e0; qVar4 != null; qVar4 = qVar4.U) {
                                    if ((qVar4.R & 1024) != 0) {
                                        i13++;
                                        if (i13 == 1) {
                                            qVar3 = qVar4;
                                        } else {
                                            if (eVar2 == null) {
                                                eVar2 = new m2.e(new y2.q[16]);
                                            }
                                            if (qVar3 != null) {
                                                eVar2.b(qVar3);
                                                qVar3 = null;
                                            }
                                            eVar2.b(qVar4);
                                        }
                                    }
                                }
                                if (i13 == 1) {
                                }
                            }
                            qVar3 = x3.l.e(eVar2);
                        }
                    } else {
                        qVar3 = qVar3.U;
                    }
                }
            }
        }
        d8.l.o0(c0VarArr, d0.P, 0, i10);
        for (int i14 = 0; i14 < i10; i14++) {
            c0 c0Var3 = c0VarArr[i14];
            if (r(c0Var3) && k(c0Var3, kVar)) {
                return true;
            }
        }
        return false;
    }

    public static final Object z(c0 c0Var, int i10, r8.c cVar) {
        int i11;
        int i12;
        Object obj;
        y2.q qVar;
        n1.p S0;
        int e;
        z0 z0Var;
        if (!c0Var.P.f9666c0) {
            u3.a.b("visitAncestors called on an unattached node");
        }
        y2.q qVar2 = c0Var.P.T;
        f0 v10 = x3.l.v(c0Var);
        loop0: while (true) {
            i11 = 0;
            i12 = 1;
            obj = null;
            if (v10 != null) {
                if ((v10.v0.f9446f.S & 1024) != 0) {
                    while (qVar2 != null) {
                        if ((qVar2.R & 1024) != 0) {
                            qVar = qVar2;
                            m2.e eVar = null;
                            while (qVar != null) {
                                if (qVar instanceof c0) {
                                    break loop0;
                                }
                                if ((qVar.R & 1024) != 0 && (qVar instanceof x3.k)) {
                                    int i13 = 0;
                                    for (y2.q qVar3 = ((x3.k) qVar).f9352e0; qVar3 != null; qVar3 = qVar3.U) {
                                        if ((qVar3.R & 1024) != 0) {
                                            i13++;
                                            if (i13 == 1) {
                                                qVar = qVar3;
                                            } else {
                                                if (eVar == null) {
                                                    eVar = new m2.e(new y2.q[16]);
                                                }
                                                if (qVar != null) {
                                                    eVar.b(qVar);
                                                    qVar = null;
                                                }
                                                eVar.b(qVar3);
                                            }
                                        }
                                    }
                                    if (i13 == 1) {
                                    }
                                }
                                qVar = x3.l.e(eVar);
                            }
                        }
                        qVar2 = qVar2.T;
                    }
                }
                v10 = v10.u();
                if (v10 != null && (z0Var = v10.v0) != null) {
                    qVar2 = z0Var.e;
                } else {
                    qVar2 = null;
                }
            } else {
                qVar = null;
                break;
            }
        }
        c0 c0Var2 = (c0) qVar;
        if ((c0Var2 != null && s8.j.b(c0Var2.S0(), c0Var.S0())) || (S0 = c0Var.S0()) == null) {
            return null;
        }
        int i14 = 5;
        if (i10 != 5) {
            i14 = 6;
            if (i10 != 6) {
                i14 = 3;
                if (i10 != 3) {
                    i14 = 4;
                    if (i10 != 4) {
                        if (i10 == 1) {
                            i12 = 2;
                        } else if (i10 != 2) {
                            throw new IllegalStateException("Unsupported direction for beyond bounds layout");
                        }
                        if (S0.f6774d0.a() <= 0 && S0.f6774d0.c() && S0.f9666c0) {
                            if (S0.P0(i12)) {
                                e = S0.f6774d0.b();
                            } else {
                                e = S0.f6774d0.e();
                            }
                            a9.l lVar = new a9.l();
                            f1.a aVar = S0.f6775e0;
                            aVar.getClass();
                            n1.k kVar = new n1.k(e, e);
                            aVar.f3319a.b(kVar);
                            lVar.Q = kVar;
                            int d10 = S0.f6774d0.d() * 2;
                            int a10 = S0.f6774d0.a();
                            if (d10 > a10) {
                                d10 = a10;
                            }
                            while (obj == null && S0.O0((n1.k) lVar.Q, i12) && i11 < d10) {
                                n1.k kVar2 = (n1.k) lVar.Q;
                                int i15 = kVar2.f6749a;
                                int i16 = kVar2.f6750b;
                                if (S0.P0(i12)) {
                                    i16++;
                                } else {
                                    i15--;
                                }
                                f1.a aVar2 = S0.f6775e0;
                                aVar2.getClass();
                                n1.k kVar3 = new n1.k(i15, i16);
                                aVar2.f3319a.b(kVar3);
                                S0.f6775e0.f3319a.j((n1.k) lVar.Q);
                                lVar.Q = kVar3;
                                i11++;
                                x3.l.v(S0).k();
                                obj = cVar.g(new n1.o(S0, lVar, i12));
                            }
                            S0.f6775e0.f3319a.j((n1.k) lVar.Q);
                            x3.l.v(S0).k();
                            return obj;
                        }
                        return cVar.g(n1.p.f6773h0);
                    }
                }
            }
        }
        i12 = i14;
        if (S0.f6774d0.a() <= 0) {
        }
        return cVar.g(n1.p.f6773h0);
    }
}
