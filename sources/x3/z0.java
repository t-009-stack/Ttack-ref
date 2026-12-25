package x3;

import java.util.HashSet;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public final f0 f9442a;

    /* renamed from: b, reason: collision with root package name */
    public final y0 f9443b;

    /* renamed from: c, reason: collision with root package name */
    public final s f9444c;

    /* renamed from: d, reason: collision with root package name */
    public c1 f9445d;
    public final x1 e;

    /* renamed from: f, reason: collision with root package name */
    public y2.q f9446f;

    /* renamed from: g, reason: collision with root package name */
    public m2.e f9447g;

    /* renamed from: h, reason: collision with root package name */
    public m2.e f9448h;

    /* renamed from: i, reason: collision with root package name */
    public final m2.e f9449i;

    /* renamed from: j, reason: collision with root package name */
    public f0.p1 f9450j;

    /* JADX WARN: Type inference failed for: r0v0, types: [x3.y0, y2.q] */
    public z0(f0 f0Var) {
        this.f9442a = f0Var;
        ?? qVar = new y2.q();
        qVar.S = -1;
        this.f9443b = qVar;
        s sVar = new s(f0Var);
        this.f9444c = sVar;
        this.f9445d = sVar;
        x1 x1Var = sVar.G0;
        this.e = x1Var;
        this.f9446f = x1Var;
        this.f9449i = new m2.e(new y2.r[16]);
    }

    public static final void a(z0 z0Var, y2.q qVar, c1 c1Var) {
        s sVar;
        for (y2.q qVar2 = qVar.T; qVar2 != null; qVar2 = qVar2.T) {
            if (qVar2 == z0Var.f9443b) {
                f0 u10 = z0Var.f9442a.u();
                if (u10 != null) {
                    sVar = u10.v0.f9444c;
                } else {
                    sVar = null;
                }
                c1Var.f9266f0 = sVar;
                z0Var.f9445d = c1Var;
                return;
            }
            if ((qVar2.R & 2) == 0) {
                qVar2.N0(c1Var);
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [x3.b, y2.q] */
    public static y2.q b(y2.p pVar, y2.q qVar) {
        y2.q qVar2;
        if (pVar instanceof w0) {
            qVar2 = ((w0) pVar).g();
            qVar2.R = d1.f(qVar2);
        } else {
            ?? qVar3 = new y2.q();
            qVar3.R = d1.d(pVar);
            qVar3.f9260d0 = pVar;
            new HashSet();
            qVar2 = qVar3;
        }
        if (qVar2.f9666c0) {
            u3.a.b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        qVar2.X = true;
        y2.q qVar4 = qVar.U;
        if (qVar4 != null) {
            qVar4.T = qVar2;
            qVar2.U = qVar4;
        }
        qVar.U = qVar2;
        qVar2.T = qVar;
        return qVar2;
    }

    public static y2.q c(y2.q qVar) {
        boolean z3 = qVar.f9666c0;
        if (z3) {
            y0.c0 c0Var = d1.f9289a;
            if (!z3) {
                u3.a.b("autoInvalidateRemovedNode called on unattached node");
            }
            d1.a(qVar, -1, 2);
            qVar.L0();
            qVar.F0();
        }
        y2.q qVar2 = qVar.U;
        y2.q qVar3 = qVar.T;
        if (qVar2 != null) {
            qVar2.T = qVar3;
            qVar.U = null;
        }
        if (qVar3 != null) {
            qVar3.U = qVar2;
            qVar.T = null;
        }
        s8.j.c(qVar3);
        return qVar3;
    }

    public static void h(y2.p pVar, y2.p pVar2, y2.q qVar) {
        if ((pVar instanceof w0) && (pVar2 instanceof w0)) {
            s8.j.d("null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe", qVar);
            ((w0) pVar2).h(qVar);
            if (qVar.f9666c0) {
                d1.c(qVar);
                return;
            } else {
                qVar.Y = true;
                return;
            }
        }
        if (qVar instanceof b) {
            b bVar = (b) qVar;
            boolean z3 = bVar.f9666c0;
            if (z3) {
                if (!z3) {
                    u3.a.b("unInitializeModifier called on unattached node");
                }
                if ((bVar.R & 8) != 0) {
                    ((y3.t) l.w(bVar)).y();
                }
            }
            bVar.f9260d0 = pVar2;
            bVar.R = d1.d(pVar2);
            if (bVar.f9666c0) {
                bVar.O0(false);
            }
            if (qVar.f9666c0) {
                d1.c(qVar);
                return;
            } else {
                qVar.Y = true;
                return;
            }
        }
        u3.a.b("Unknown Modifier.Node type");
    }

    public final boolean d(int i10) {
        if ((this.f9446f.S & i10) != 0) {
            return true;
        }
        return false;
    }

    public final void e() {
        for (y2.q qVar = this.f9446f; qVar != null; qVar = qVar.U) {
            qVar.K0();
            if (qVar.X) {
                y0.c0 c0Var = d1.f9289a;
                if (!qVar.f9666c0) {
                    u3.a.b("autoInvalidateInsertedNode called on unattached node");
                }
                d1.a(qVar, -1, 1);
            }
            if (qVar.Y) {
                d1.c(qVar);
            }
            qVar.X = false;
            qVar.Y = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0191, code lost:
    
        r27 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0196, code lost:
    
        r25 = r22 + (r25 & r27);
        r22 = r11;
        r11 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01a0, code lost:
    
        if (r14 <= r7) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01a2, code lost:
    
        if (r11 <= r15) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01a4, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01b0, code lost:
    
        if (r0.b(r14 - 1, r27 - 1) == false) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01b2, code lost:
    
        r14 = r14 - 1;
        r11 = r27 - 1;
        r13 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01bd, code lost:
    
        r20[r17 + r28] = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01c1, code lost:
    
        if (r24 == 0) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01c3, code lost:
    
        r11 = r19 - r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c5, code lost:
    
        if (r11 < r12) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01c7, code lost:
    
        if (r11 > r3) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01cd, code lost:
    
        if (r16[r17 + r11] < r14) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01cf, code lost:
    
        r26[r33] = r14;
        r11 = 1;
        r26[1] = r27;
        r26[r32] = r22;
        r26[3] = r25;
        r26[4] = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0264, code lost:
    
        r13 = r28 + 2;
        r11 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01b9, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0194, code lost:
    
        r27 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x018d, code lost:
    
        r25 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x017b, code lost:
    
        r11 = r20[(r13 + 1) + r17];
        r14 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x016e, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0179, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x026a, code lost:
    
        r3 = r3 + 1;
        r12 = r20;
        r11 = r21;
        r13 = r26;
        r14 = r29;
        r35 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0154, code lost:
    
        r11 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00d0, code lost:
    
        if (r16[(r11 + 1) + r17] > r16[(r25 - 1) + r17]) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x014a, code lost:
    
        r26 = r13;
        r29 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0150, code lost:
    
        if ((r19 & 1) != 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0152, code lost:
    
        r11 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0156, code lost:
    
        r13 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0157, code lost:
    
        if (r13 > r3) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0159, code lost:
    
        if (r13 == r12) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x015b, code lost:
    
        if (r13 == r3) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x015d, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x016b, code lost:
    
        if (r20[(r13 + 1) + r17] >= r20[(r13 - 1) + r17]) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0170, code lost:
    
        r11 = r20[(r13 - 1) + r17];
        r14 = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0182, code lost:
    
        r22 = r10 - ((r6 - r14) - r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0188, code lost:
    
        if (r3 == 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x018a, code lost:
    
        r25 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x018f, code lost:
    
        if (r14 != r11) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(int r32, m2.e r33, m2.e r34, y2.q r35, boolean r36) {
        /*
            Method dump skipped, instructions count: 953
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.z0.f(int, m2.e, m2.e, y2.q, boolean):void");
    }

    public final void g() {
        f0 f0Var;
        s sVar;
        y yVar;
        y2.q qVar = this.e.T;
        c1 c1Var = this.f9444c;
        y2.q qVar2 = qVar;
        while (true) {
            f0Var = this.f9442a;
            if (qVar2 == null) {
                break;
            }
            w f10 = l.f(qVar2);
            if (f10 != null) {
                c1 c1Var2 = qVar2.W;
                if (c1Var2 != null) {
                    y yVar2 = (y) c1Var2;
                    w wVar = yVar2.G0;
                    yVar2.y1(f10);
                    yVar = yVar2;
                    if (wVar != qVar2) {
                        l1 l1Var = yVar2.A0;
                        yVar = yVar2;
                        if (l1Var != null) {
                            ((y3.l1) l1Var).invalidate();
                            yVar = yVar2;
                        }
                    }
                } else {
                    y yVar3 = new y(f0Var, f10);
                    qVar2.N0(yVar3);
                    yVar = yVar3;
                }
                c1Var.f9266f0 = yVar;
                yVar.f9265e0 = c1Var;
                c1Var = yVar;
            } else {
                qVar2.N0(c1Var);
            }
            qVar2 = qVar2.T;
        }
        f0 u10 = f0Var.u();
        if (u10 != null) {
            sVar = u10.v0.f9444c;
        } else {
            sVar = null;
        }
        c1Var.f9266f0 = sVar;
        this.f9445d = c1Var;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        y2.q qVar = this.f9446f;
        x1 x1Var = this.e;
        if (qVar != x1Var) {
            while (true) {
                if (qVar == null || qVar == x1Var) {
                    break;
                }
                sb2.append(String.valueOf(qVar));
                if (qVar.U == x1Var) {
                    sb2.append("]");
                    break;
                }
                sb2.append(",");
                qVar = qVar.U;
            }
        } else {
            sb2.append("]");
        }
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return sb3;
    }
}
