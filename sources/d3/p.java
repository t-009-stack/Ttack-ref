package d3;

import android.view.View;
import x3.f0;
import x3.z0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p implements l {

    /* renamed from: a, reason: collision with root package name */
    public final y3.t f2828a;

    /* renamed from: b, reason: collision with root package name */
    public final y3.t f2829b;

    /* renamed from: d, reason: collision with root package name */
    public final i f2831d;

    /* renamed from: f, reason: collision with root package name */
    public y0.b0 f2832f;

    /* renamed from: h, reason: collision with root package name */
    public c0 f2834h;

    /* renamed from: c, reason: collision with root package name */
    public final c0 f2830c = new c0(2, 14, null);
    public final m e = new m(this);

    /* renamed from: g, reason: collision with root package name */
    public final y0.d0 f2833g = new y0.d0(1);

    public p(y3.t tVar, y3.t tVar2) {
        this.f2828a = tVar;
        this.f2829b = tVar2;
        this.f2831d = new i(this, tVar2);
    }

    public final boolean b(boolean z3) {
        z0 z0Var;
        if (g() != null) {
            c0 g5 = g();
            j(null);
            if (g5 != null) {
                g5.P0(a0.P, a0.R);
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
                                m2.e eVar = null;
                                while (qVar2 != null) {
                                    if (qVar2 instanceof c0) {
                                        ((c0) qVar2).P0(a0.Q, a0.R);
                                    } else if ((qVar2.R & 1024) != 0 && (qVar2 instanceof x3.k)) {
                                        int i10 = 0;
                                        for (y2.q qVar3 = ((x3.k) qVar2).f9352e0; qVar3 != null; qVar3 = qVar3.U) {
                                            if ((qVar3.R & 1024) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    qVar2 = qVar3;
                                                } else {
                                                    if (eVar == null) {
                                                        eVar = new m2.e(new y2.q[16]);
                                                    }
                                                    if (qVar2 != null) {
                                                        eVar.b(qVar2);
                                                        qVar2 = null;
                                                    }
                                                    eVar.b(qVar3);
                                                }
                                            }
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                    qVar2 = x3.l.e(eVar);
                                }
                            }
                            qVar = qVar.T;
                        }
                    }
                    v10 = v10.u();
                    if (v10 != null && (z0Var = v10.v0) != null) {
                        qVar = z0Var.e;
                    } else {
                        qVar = null;
                    }
                }
            }
        }
        return true;
    }

    public final boolean c(int i10, boolean z3, boolean z10) {
        boolean z11 = true;
        if (!z3) {
            int ordinal = d.t(this.f2830c, i10).ordinal();
            if (ordinal != 0) {
                if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                    throw new RuntimeException();
                }
                z11 = false;
            } else {
                b(z3);
            }
        } else {
            b(z3);
        }
        if (z11 && z10) {
            d();
        }
        return z11;
    }

    public final void d() {
        y3.t tVar = this.f2828a;
        if (!tVar.isFocused() && !tVar.hasFocus()) {
            if (tVar.hasFocus()) {
                View findFocus = tVar.findFocus();
                if (findFocus != null) {
                    findFocus.clearFocus();
                }
                tVar.clearFocus();
                return;
            }
            return;
        }
        tVar.clearFocus();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0057, code lost:
    
        if (r7 == null) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0167 A[Catch: all -> 0x02de, TryCatch #0 {all -> 0x02de, blocks: (B:3:0x0007, B:5:0x000e, B:9:0x0019, B:13:0x0023, B:16:0x002f, B:18:0x0035, B:19:0x003a, B:21:0x0042, B:23:0x0047, B:25:0x004d, B:29:0x0053, B:34:0x0167, B:36:0x016d, B:37:0x0170, B:39:0x017b, B:42:0x0187, B:46:0x0191, B:81:0x0197, B:82:0x019c, B:75:0x01d6, B:48:0x01a0, B:50:0x01a6, B:52:0x01aa, B:54:0x01b2, B:56:0x01b8, B:62:0x01c0, B:64:0x01c9, B:65:0x01cd, B:60:0x01d0, B:84:0x01db, B:87:0x01de, B:89:0x01e4, B:96:0x01e8, B:101:0x01ef, B:103:0x01f7, B:111:0x020e, B:113:0x0213, B:147:0x0217, B:142:0x0259, B:115:0x0223, B:117:0x0229, B:119:0x022d, B:121:0x0235, B:123:0x023b, B:129:0x0243, B:131:0x024c, B:132:0x0250, B:127:0x0253, B:153:0x025e, B:157:0x026e, B:159:0x0273, B:193:0x0277, B:188:0x02b9, B:161:0x0283, B:163:0x0289, B:165:0x028d, B:167:0x0295, B:169:0x029b, B:175:0x02a3, B:177:0x02ac, B:178:0x02b0, B:173:0x02b3, B:200:0x02c0, B:202:0x02c7, B:215:0x005b, B:217:0x0061, B:218:0x0064, B:220:0x006c, B:223:0x0078, B:227:0x0082, B:262:0x00d5, B:264:0x00d9, B:229:0x0087, B:231:0x008d, B:233:0x0091, B:235:0x0099, B:237:0x009f, B:243:0x00a7, B:245:0x00b0, B:246:0x00b4, B:241:0x00b7, B:252:0x00bd, B:266:0x00c2, B:269:0x00c5, B:271:0x00cb, B:278:0x00cf, B:283:0x00df, B:285:0x00e5, B:286:0x00e8, B:288:0x00f2, B:291:0x00fe, B:295:0x0108, B:330:0x015b, B:332:0x015f, B:297:0x010d, B:299:0x0113, B:301:0x0117, B:303:0x011f, B:305:0x0125, B:311:0x012d, B:313:0x0136, B:314:0x013a, B:309:0x013d, B:320:0x0143, B:335:0x0148, B:338:0x014b, B:340:0x0151, B:347:0x0155), top: B:2:0x0007 }] */
    /* JADX WARN: Type inference failed for: r0v20, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r12v23, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r12v24, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r12v28, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r12v29, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r12v33, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v42, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v62 */
    /* JADX WARN: Type inference failed for: r12v63 */
    /* JADX WARN: Type inference failed for: r12v64 */
    /* JADX WARN: Type inference failed for: r12v65 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v6, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e(android.view.KeyEvent r13, r8.a r14) {
        /*
            Method dump skipped, instructions count: 739
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d3.p.e(android.view.KeyEvent, r8.a):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x0120, code lost:
    
        continue;
     */
    /* JADX WARN: Type inference failed for: r6v14, types: [s8.k, r8.c] */
    /* JADX WARN: Type inference failed for: r6v8, types: [s8.k, r8.c] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean f(int r20, e3.c r21, r8.c r22) {
        /*
            Method dump skipped, instructions count: 753
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d3.p.f(int, e3.c, r8.c):java.lang.Boolean");
    }

    public final c0 g() {
        c0 c0Var = this.f2834h;
        if (c0Var != null && c0Var.f9666c0) {
            return c0Var;
        }
        return null;
    }

    public final boolean h(int i10, boolean z3) {
        boolean z10;
        c0 g5 = g();
        y3.t tVar = this.f2828a;
        if (g5 == null || !g5.f2813d0 || !tVar.s(i10)) {
            a9.l lVar = new a9.l();
            lVar.Q = Boolean.FALSE;
            c0 g10 = g();
            Boolean f10 = f(i10, tVar.getEmbeddedViewFocusRect(), new n(lVar, i10));
            if (!s8.j.b(f10, Boolean.TRUE) || g10 == g()) {
                if (f10 != null && lVar.Q != null) {
                    if (!f10.booleanValue() || !((Boolean) lVar.Q).booleanValue()) {
                        if ((i10 == 1 || i10 == 2) && z3 && c(i10, false, false)) {
                            Boolean f11 = f(i10, null, new o(i10, 1));
                            if (f11 != null) {
                                z10 = f11.booleanValue();
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final boolean i(int i10) {
        boolean z3 = false;
        if (!c(i10, false, false)) {
            return false;
        }
        Boolean f10 = f(i10, null, new o(i10, 0));
        if (f10 != null) {
            z3 = f10.booleanValue();
        }
        if (!z3) {
            d();
        }
        return z3;
    }

    public final void j(c0 c0Var) {
        c0 c0Var2 = this.f2834h;
        this.f2834h = c0Var;
        y0.d0 d0Var = this.f2833g;
        Object[] objArr = d0Var.f9559a;
        int i10 = d0Var.f9560b;
        for (int i11 = 0; i11 < i10; i11++) {
            ((j) objArr[i11]).a(c0Var2, c0Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0099, code lost:
    
        r33 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a3, code lost:
    
        if (((r8 & ((~r8) << 6)) & (-9187201950435737472L)) == r33) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a5, code lost:
    
        r0 = r4.b(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ab, code lost:
    
        if (r4.e != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00bc, code lost:
    
        if (((r4.f9550a[r0 >> 3] >> ((r0 & 7) << 3)) & 255) != 254) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c4, code lost:
    
        r0 = r4.f9552c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c6, code lost:
    
        if (r0 <= 8) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d7, code lost:
    
        if (java.lang.Long.compareUnsigned(r4.f9553d * 32, r0 * 25) > 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d9, code lost:
    
        r0 = r4.f9550a;
        r6 = r4.f9552c;
        r12 = r4.f9551b;
        r13 = (r6 + 7) >> 3;
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e5, code lost:
    
        if (r14 >= r13) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e7, code lost:
    
        r8 = r0[r14] & (-9187201950435737472L);
        r0[r14] = ((~r8) + (r8 >>> 7)) & (-72340172838076674L);
        r14 = r14 + 1;
        r5 = r5;
        r6 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0102, code lost:
    
        r15 = r5;
        r16 = r6;
        r40 = 128;
        r5 = d8.l.i0(r0);
        r6 = r5 - 1;
        r13 = 72057594037927935L;
        r0[r6] = (r0[r6] & 72057594037927935L) | (-72057594037927936L);
        r0[r5] = r0[0];
        r5 = r16;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0123, code lost:
    
        if (r6 == r5) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0125, code lost:
    
        r8 = r6 >> 3;
        r9 = (r6 & 7) << 3;
        r16 = (r0[r8] >> r9) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0133, code lost:
    
        if (r16 != 128) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x013a, code lost:
    
        if (r16 == 254) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x013d, code lost:
    
        r16 = java.lang.Long.hashCode(r12[r6]) * r28;
        r17 = r13;
        r13 = (r16 ^ (r16 << 16)) >>> 7;
        r14 = r4.b(r13);
        r13 = r13 & r5;
        r29 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0161, code lost:
    
        if ((((r14 - r13) & r5) / 8) != (((r6 - r13) & r5) / 8)) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0163, code lost:
    
        r37 = r7;
        r0[r8] = ((~(255 << r9)) & r0[r8]) | ((r16 & 127) << r9);
        r0[r0.length - 1] = (r0[0] & r17) | Long.MIN_VALUE;
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0181, code lost:
    
        r13 = r17;
        r15 = r29;
        r7 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0188, code lost:
    
        r37 = r7;
        r7 = r14 >> 3;
        r26 = r0[r7];
        r8 = (r14 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x019a, code lost:
    
        if (((r26 >> r8) & 255) != 128) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x019c, code lost:
    
        r15 = r5;
        r35 = r6;
        r0[r7] = (r26 & (~(255 << r8))) | ((r16 & 127) << r8);
        r0[r8] = (r0[r8] & (~(255 << r9))) | (128 << r9);
        r12[r14] = r12[r35];
        r12[r35] = r33;
        r6 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01df, code lost:
    
        r0[r0.length - 1] = (r0[0] & r17) | Long.MIN_VALUE;
        r6 = r6 + 1;
        r5 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01c3, code lost:
    
        r15 = r5;
        r35 = r6;
        r0[r7] = (r26 & (~(255 << r8))) | ((r16 & 127) << r8);
        r5 = r12[r14];
        r12[r14] = r12[r35];
        r12[r35] = r5;
        r6 = r35 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0135, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01ee, code lost:
    
        r37 = r7;
        r4.e = y0.o0.a(r4.f9552c) - r4.f9553d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0276, code lost:
    
        r0 = r4.b(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x027a, code lost:
    
        r14 = r0;
        r4.f9553d++;
        r0 = r4.e;
        r3 = r4.f9550a;
        r5 = r14 >> 3;
        r6 = r3[r5];
        r8 = (r14 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0293, code lost:
    
        if (((r6 >> r8) & 255) != r40) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0295, code lost:
    
        r21 = r37 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0297, code lost:
    
        r4.e = r0 - r21;
        r0 = r4.f9552c;
        r6 = (r6 & (~(255 << r8))) | (r10 << r8);
        r3[r5] = r6;
        r3[(((r14 - 7) & r0) + (r0 & 7)) >> 3] = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01fd, code lost:
    
        r37 = true;
        r40 = 128;
        r0 = y0.o0.b(r4.f9552c);
        r5 = r4.f9550a;
        r6 = r4.f9551b;
        r7 = r4.f9552c;
        r4.c(r0);
        r0 = r4.f9550a;
        r8 = r4.f9551b;
        r9 = r4.f9552c;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0218, code lost:
    
        if (r12 >= r7) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0227, code lost:
    
        if (((r5[r12 >> 3] >> ((r12 & 7) << 3)) & 255) >= 128) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0229, code lost:
    
        r13 = r6[r12];
        r15 = java.lang.Long.hashCode(r13) * r28;
        r15 = r15 ^ (r15 << 16);
        r16 = r0;
        r0 = r4.b(r15 >>> 7);
        r17 = r5;
        r18 = r6;
        r5 = r15 & 127;
        r15 = r0 >> 3;
        r19 = (r0 & 7) << 3;
        r5 = (r16[r15] & (~(255 << r19))) | (r5 << r19);
        r16[r15] = r5;
        r16[(((r0 - 7) & r9) + (r9 & 7)) >> 3] = r5;
        r8[r0] = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x026d, code lost:
    
        r12 = r12 + 1;
        r0 = r16;
        r5 = r17;
        r6 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0267, code lost:
    
        r16 = r0;
        r17 = r5;
        r18 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00be, code lost:
    
        r37 = true;
        r40 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x033e, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0340, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean k(android.view.KeyEvent r41) {
        /*
            Method dump skipped, instructions count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d3.p.k(android.view.KeyEvent):boolean");
    }
}
