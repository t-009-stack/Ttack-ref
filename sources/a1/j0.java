package a1;

import b1.s1;
import b1.x1;
import b1.z1;
import java.util.ListIterator;
import k2.r2;
import k2.t1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class j0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v24, types: [s2.d] */
    /* JADX WARN: Type inference failed for: r39v0, types: [k2.r, java.lang.Object] */
    public static final void a(s1 s1Var, r8.c cVar, y2.r rVar, e1 e1Var, f1 f1Var, r8.e eVar, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        int i12;
        boolean z3;
        s2.d dVar2;
        boolean z10;
        boolean z11;
        int i13;
        int i14;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        r1 r1Var;
        z1 z1Var;
        r1 r1Var2;
        k2.f fVar;
        s1 s1Var2;
        boolean z17;
        b1.l1 l1Var;
        b1.l1 l1Var2;
        b1.l1 l1Var3;
        boolean z18;
        boolean z19;
        boolean z20;
        b1.l1 l1Var4;
        boolean z21;
        b1.l1 l1Var5;
        b1.l1 l1Var6;
        b1.l1 l1Var7;
        b1.l1 l1Var8;
        f1 f1Var2;
        e1 e1Var2;
        s2.d dVar3;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        k2.j1 j1Var = s1Var.f668d;
        rVar2.d0(1912839215);
        if (rVar2.g(s1Var)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i20 = i11 | i10;
        if ((i10 & 48) == 0) {
            if (rVar2.i(cVar)) {
                i19 = 32;
            } else {
                i19 = 16;
            }
            i20 |= i19;
        }
        if (rVar2.g(rVar)) {
            i12 = 256;
        } else {
            i12 = 128;
        }
        int i21 = i20 | i12;
        if ((i10 & 3072) == 0) {
            if (rVar2.g(e1Var)) {
                i18 = 2048;
            } else {
                i18 = 1024;
            }
            i21 |= i18;
        }
        if ((i10 & 24576) == 0) {
            if (rVar2.g(f1Var)) {
                i17 = 16384;
            } else {
                i17 = 8192;
            }
            i21 |= i17;
        }
        if ((196608 & i10) == 0) {
            if (rVar2.i(eVar)) {
                i16 = 131072;
            } else {
                i16 = 65536;
            }
            i21 |= i16;
        }
        int i22 = i21 | 1572864;
        if ((12582912 & i10) == 0) {
            if (rVar2.i(dVar)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i22 |= i15;
        }
        int i23 = i22;
        if ((4793491 & i23) != 4793490) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i23 & 1, z3)) {
            if (!((Boolean) cVar.g(j1Var.getValue())).booleanValue() && !((Boolean) cVar.g(s1Var.c())).booleanValue() && !s1Var.g() && !s1Var.d()) {
                rVar2.c0(-272333293);
                rVar2.q(false);
                dVar2 = dVar;
            } else {
                rVar2.c0(-232413539);
                int i24 = i23 & 14;
                int i25 = i24 | 48;
                int i26 = i25 & 14;
                if (((i26 ^ 6) > 4 && rVar2.g(s1Var)) || (i25 & 6) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                Object Q = rVar2.Q();
                boolean z22 = z10;
                k2.f fVar2 = k2.m.f5607a;
                if (z22 || Q == fVar2) {
                    Q = s1Var.c();
                    rVar2.m0(Q);
                }
                if (s1Var.g()) {
                    Q = s1Var.c();
                }
                rVar2.c0(1844425648);
                s0 f10 = f(s1Var, cVar, Q, rVar2);
                rVar2.q(false);
                Object value = j1Var.getValue();
                rVar2.c0(1844425648);
                s0 f11 = f(s1Var, cVar, value, rVar2);
                rVar2.q(false);
                int i27 = i26 | 3072;
                int i28 = x1.f707a;
                int i29 = (i27 & 14) ^ 6;
                if ((i29 > 4 && rVar2.g(s1Var)) || (i27 & 6) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                Object Q2 = rVar2.Q();
                if (!z11 && Q2 != fVar2) {
                    i13 = i27;
                    i14 = i23;
                } else {
                    i13 = i27;
                    i14 = i23;
                    Q2 = new s1(new b1.p0(f10), s1Var, a.p(new StringBuilder(), s1Var.f667c, " > EnterExitTransition"));
                    rVar2.m0(Q2);
                }
                s1 s1Var3 = (s1) Q2;
                if ((i29 > 4 && rVar2.g(s1Var)) || (i13 & 6) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean g5 = z12 | rVar2.g(s1Var3);
                Object Q3 = rVar2.Q();
                if (g5 || Q3 == fVar2) {
                    Q3 = new b1.k0(3, s1Var, s1Var3);
                    rVar2.m0(Q3);
                }
                k2.s.d(s1Var3, (r8.c) Q3, rVar2);
                if (s1Var.g()) {
                    s1Var3.j(f10, f11);
                } else {
                    s1Var3.k(f11);
                    s1Var3.f674k.setValue(Boolean.FALSE);
                }
                k2.z0 B = k2.s.B(eVar, rVar2);
                Object c10 = s1Var3.c();
                k2.j1 j1Var2 = s1Var3.f668d;
                Object e = eVar.e(c10, j1Var2.getValue());
                boolean g10 = rVar2.g(s1Var3) | rVar2.g(B);
                Object Q4 = rVar2.Q();
                h8.c cVar2 = null;
                if (g10 || Q4 == fVar2) {
                    Q4 = new e0(s1Var3, B, cVar2, 0);
                    rVar2.m0(Q4);
                }
                r8.e eVar2 = (r8.e) Q4;
                Object Q5 = rVar2.Q();
                if (Q5 == fVar2) {
                    Q5 = k2.s.x(e);
                    rVar2.m0(Q5);
                }
                k2.z0 z0Var = (k2.z0) Q5;
                boolean i30 = rVar2.i(eVar2);
                Object Q6 = rVar2.Q();
                if (i30 || Q6 == fVar2) {
                    Q6 = new r2(eVar2, z0Var, null, 0);
                    rVar2.m0(Q6);
                }
                k2.s.h(c8.a0.f1343a, rVar2, (r8.e) Q6);
                Object c11 = s1Var3.c();
                s0 s0Var = s0.R;
                if (c11 == s0Var && j1Var2.getValue() == s0Var && ((Boolean) z0Var.getValue()).booleanValue()) {
                    rVar2.c0(-272333293);
                    rVar2.q(false);
                    dVar3 = dVar;
                    z17 = false;
                } else {
                    rVar2.c0(-231383533);
                    if (i24 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    Object Q7 = rVar2.Q();
                    if (z13 || Q7 == fVar2) {
                        Q7 = new l0();
                        rVar2.m0(Q7);
                    }
                    l0 l0Var = (l0) Q7;
                    z1 z1Var2 = z0.f102a;
                    z1 z1Var3 = b1.e.f591p;
                    Object Q8 = rVar2.Q();
                    if (Q8 == fVar2) {
                        Q8 = w0.Q;
                        rVar2.m0(Q8);
                    }
                    r8.a aVar = (r8.a) Q8;
                    boolean g11 = rVar2.g(s1Var3);
                    Object Q9 = rVar2.Q();
                    if (g11 || Q9 == fVar2) {
                        Q9 = k2.s.x(e1Var);
                        rVar2.m0(Q9);
                    }
                    k2.z0 z0Var2 = (k2.z0) Q9;
                    if (s1Var3.c() == j1Var2.getValue() && s1Var3.c() == s0.Q) {
                        if (s1Var3.g()) {
                            z0Var2.setValue(e1Var);
                        } else {
                            z0Var2.setValue(e1.f39b);
                        }
                    } else if (j1Var2.getValue() == s0.Q) {
                        z0Var2.setValue(((e1) z0Var2.getValue()).a(e1Var));
                    }
                    e1 e1Var3 = (e1) z0Var2.getValue();
                    boolean g12 = rVar2.g(s1Var3);
                    Object Q10 = rVar2.Q();
                    if (g12 || Q10 == fVar2) {
                        Q10 = k2.s.x(f1Var);
                        rVar2.m0(Q10);
                    }
                    k2.z0 z0Var3 = (k2.z0) Q10;
                    if (s1Var3.c() == j1Var2.getValue() && s1Var3.c() == s0.Q) {
                        if (s1Var3.g()) {
                            z0Var3.setValue(f1Var);
                        } else {
                            z0Var3.setValue(f1.f41b);
                        }
                    } else if (j1Var2.getValue() != s0.Q) {
                        z0Var3.setValue(((f1) z0Var3.getValue()).a(f1Var));
                    }
                    f1 f1Var3 = (f1) z0Var3.getValue();
                    r1 r1Var3 = e1Var3.f40a;
                    r1 r1Var4 = f1Var3.f43a;
                    o1 o1Var = r1Var3.f75b;
                    n0 n0Var = r1Var3.f76c;
                    if (o1Var == null && r1Var4.f75b == null) {
                        z14 = false;
                    } else {
                        z14 = true;
                    }
                    if (n0Var == null && r1Var4.f76c == null) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    if (z14) {
                        rVar2.c0(133792645);
                        Object Q11 = rVar2.Q();
                        if (Q11 == fVar2) {
                            Q11 = "Built-in slide";
                            rVar2.m0("Built-in slide");
                        }
                        fVar = fVar2;
                        r1Var2 = r1Var4;
                        z16 = z15;
                        r1Var = r1Var3;
                        s1Var2 = s1Var3;
                        z17 = false;
                        b1.l1 b10 = x1.b(s1Var2, z1Var3, (String) Q11, rVar2, 384, 0);
                        z1Var = z1Var3;
                        rVar2.q(false);
                        l1Var = b10;
                    } else {
                        z16 = z15;
                        r1Var = r1Var3;
                        z1Var = z1Var3;
                        r1Var2 = r1Var4;
                        fVar = fVar2;
                        s1Var2 = s1Var3;
                        z17 = false;
                        rVar2.c0(133898448);
                        rVar2.q(false);
                        l1Var = null;
                    }
                    if (z16) {
                        rVar2.c0(133990239);
                        z1 z1Var4 = b1.e.f592q;
                        Object Q12 = rVar2.Q();
                        if (Q12 == fVar) {
                            Q12 = "Built-in shrink/expand";
                            rVar2.m0("Built-in shrink/expand");
                        }
                        b1.l1 b11 = x1.b(s1Var2, z1Var4, (String) Q12, rVar2, 384, 0);
                        rVar2.q(z17);
                        l1Var2 = b11;
                    } else {
                        rVar2.c0(134101063);
                        rVar2.q(z17);
                        l1Var2 = null;
                    }
                    if (z16) {
                        rVar2.c0(134174689);
                        Object Q13 = rVar2.Q();
                        if (Q13 == fVar) {
                            Q13 = "Built-in InterruptionHandlingOffset";
                            rVar2.m0("Built-in InterruptionHandlingOffset");
                        }
                        b1.l1 b12 = x1.b(s1Var2, z1Var, (String) Q13, rVar2, 384, 0);
                        rVar2.q(z17);
                        l1Var3 = b12;
                    } else {
                        rVar2.c0(134345095);
                        rVar2.q(z17);
                        l1Var3 = null;
                    }
                    boolean z23 = !z16;
                    float[] fArr = g3.d.f3814a;
                    rVar2.c0(135150476);
                    rVar2.q(z17);
                    z1 z1Var5 = b1.e.f585j;
                    if (r1Var.f74a == null && r1Var2.f74a == null) {
                        z18 = z17;
                    } else {
                        z18 = true;
                    }
                    if (r1Var.f77d == null && r1Var2.f77d == null) {
                        z19 = z17;
                    } else {
                        z19 = true;
                    }
                    if (z18) {
                        rVar2.c0(-703879421);
                        Object Q14 = rVar2.Q();
                        if (Q14 == fVar) {
                            Q14 = "Built-in alpha";
                            rVar2.m0("Built-in alpha");
                        }
                        String str = (String) Q14;
                        z20 = z23;
                        b1.l1 b13 = x1.b(s1Var2, z1Var5, str, rVar2, 384, 0);
                        rVar2.q(z17);
                        l1Var4 = b13;
                    } else {
                        z20 = z23;
                        rVar2.c0(-703709976);
                        rVar2.q(z17);
                        l1Var4 = null;
                    }
                    if (z19) {
                        rVar2.c0(-703642333);
                        Object Q15 = rVar2.Q();
                        if (Q15 == fVar) {
                            Q15 = "Built-in scale";
                            rVar2.m0("Built-in scale");
                        }
                        z21 = z19;
                        l1Var5 = l1Var4;
                        b1.l1 b14 = x1.b(s1Var2, z1Var5, (String) Q15, rVar2, 384, 0);
                        rVar2.q(z17);
                        l1Var6 = b14;
                    } else {
                        z21 = z19;
                        l1Var5 = l1Var4;
                        rVar2.c0(-703472888);
                        rVar2.q(z17);
                        l1Var6 = null;
                    }
                    if (z21) {
                        rVar2.c0(-703395232);
                        l1Var7 = l1Var6;
                        l1Var8 = x1.b(s1Var2, z0.f102a, "TransformOriginInterruptionHandling", rVar2, 384, 0);
                        rVar2.q(z17);
                    } else {
                        l1Var7 = l1Var6;
                        rVar2.c0(-703222904);
                        rVar2.q(z17);
                        l1Var8 = null;
                    }
                    boolean i31 = rVar2.i(l1Var5) | rVar2.g(e1Var3) | rVar2.g(f1Var3) | rVar2.i(l1Var7) | rVar2.g(s1Var2) | rVar2.i(l1Var8);
                    Object Q16 = rVar2.Q();
                    if (!i31 && Q16 != fVar) {
                        f1Var2 = f1Var3;
                        e1Var2 = e1Var3;
                    } else {
                        f1Var2 = f1Var3;
                        e1Var2 = e1Var3;
                        Q16 = new u0(l1Var5, l1Var7, s1Var2, e1Var2, f1Var2, l1Var8);
                        rVar2.m0(Q16);
                    }
                    u0 u0Var = (u0) Q16;
                    boolean h6 = rVar2.h(z20) | rVar2.g(aVar);
                    Object Q17 = rVar2.Q();
                    if (h6 || Q17 == fVar) {
                        Q17 = new x0(z20, aVar);
                        rVar2.m0(Q17);
                    }
                    y2.o oVar = y2.o.f9663a;
                    y2.r e10 = f3.y.n(oVar, (r8.c) Q17).e(new t0(s1Var2, l1Var2, l1Var3, l1Var, e1Var2, f1Var2, aVar, u0Var)).e(oVar);
                    rVar2.c0(-7432681);
                    rVar2.q(z17);
                    y2.r e11 = rVar.e(e10.e(oVar));
                    Object Q18 = rVar2.Q();
                    if (Q18 == fVar) {
                        Q18 = new a0(l0Var);
                        rVar2.m0(Q18);
                    }
                    a0 a0Var = (a0) Q18;
                    int hashCode = Long.hashCode(rVar2.T);
                    k2.o1 m10 = rVar2.m();
                    y2.r c12 = y2.a.c(rVar2, e11);
                    x3.h.O.getClass();
                    x3.f fVar3 = x3.g.f9317b;
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar3);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(a0Var, rVar2, x3.g.f9320f);
                    k2.s.D(m10, rVar2, x3.g.e);
                    k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
                    k2.s.z(rVar2, x3.g.f9322h);
                    k2.s.D(c12, rVar2, x3.g.f9319d);
                    ?? r12 = dVar;
                    r12.c(l0Var, rVar2, Integer.valueOf((i14 >> 18) & 112));
                    rVar2.q(true);
                    rVar2.q(z17);
                    dVar3 = r12;
                }
                rVar2.q(z17);
                dVar2 = dVar3;
            }
        } else {
            dVar2 = dVar;
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new b0(s1Var, cVar, rVar, e1Var, f1Var, eVar, dVar2, i10);
        }
    }

    public static final void b(boolean z3, y2.r rVar, e1 e1Var, f1 f1Var, String str, s2.d dVar, k2.r rVar2, int i10, int i11) {
        int i12;
        int i13;
        boolean z10;
        y2.r rVar3;
        String str2;
        int i14;
        int i15;
        rVar2.d0(-1448730565);
        if (rVar2.h(z3)) {
            i12 = 4;
        } else {
            i12 = 2;
        }
        int i16 = i12 | i10;
        int i17 = i11 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i10 & 48) == 0) {
            if (rVar2.g(rVar)) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i16 |= i13;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.g(e1Var)) {
                i15 = 256;
            } else {
                i15 = 128;
            }
            i16 |= i15;
        }
        if ((i10 & 3072) == 0) {
            if (rVar2.g(f1Var)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i16 |= i14;
        }
        int i18 = i16 | 24576;
        if ((74899 & i18) != 74898) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar2.T(i18 & 1, z10)) {
            if (i17 != 0) {
                rVar = y2.o.f9663a;
            }
            rVar3 = rVar;
            s1 e = x1.e(Boolean.valueOf(z3), "AnimatedVisibility", rVar2, (i18 & 14) | 48);
            Object Q = rVar2.Q();
            if (Q == k2.m.f5607a) {
                Q = d.S;
                rVar2.m0(Q);
            }
            r8.c cVar = (r8.c) Q;
            int i19 = i18 << 3;
            c(e, cVar, rVar3, e1Var, f1Var, dVar, rVar2, (i19 & 57344) | (i19 & 896) | 48 | (i19 & 7168) | 196608);
            str2 = "AnimatedVisibility";
        } else {
            rVar2.W();
            rVar3 = rVar;
            str2 = str;
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new f0(z3, rVar3, e1Var, f1Var, str2, dVar, i10, i11);
        }
    }

    public static final void c(s1 s1Var, r8.c cVar, y2.r rVar, e1 e1Var, f1 f1Var, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        int i14;
        int i15;
        rVar2.d0(1706321816);
        if (rVar2.g(s1Var)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i16 = i11 | i10;
        if ((i10 & 384) == 0) {
            if (rVar2.g(rVar)) {
                i15 = 256;
            } else {
                i15 = 128;
            }
            i16 |= i15;
        }
        if ((i10 & 3072) == 0) {
            if (rVar2.g(e1Var)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i16 |= i14;
        }
        if ((i10 & 24576) == 0) {
            if (rVar2.g(f1Var)) {
                i13 = 16384;
            } else {
                i13 = 8192;
            }
            i16 |= i13;
        }
        if ((196608 & i10) == 0) {
            if (rVar2.i(dVar)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i16 |= i12;
        }
        boolean z10 = false;
        if ((74899 & i16) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i16 & 1, z3)) {
            int i17 = i16 & 14;
            if (i17 == 4) {
                z10 = true;
            }
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (z10 || Q == fVar) {
                Q = new h0(cVar, s1Var);
                rVar2.m0(Q);
            }
            y2.r k10 = v3.x.k(rVar, (r8.f) Q);
            Object Q2 = rVar2.Q();
            if (Q2 == fVar) {
                Q2 = o.S;
                rVar2.m0(Q2);
            }
            a(s1Var, cVar, k10, e1Var, f1Var, (r8.e) Q2, dVar, rVar2, i17 | 196656 | (i16 & 7168) | (57344 & i16) | ((i16 << 6) & 29360128));
        } else {
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new i0(s1Var, cVar, rVar, e1Var, f1Var, dVar, i10);
        }
    }

    public static final void d(s1 s1Var, y2.r rVar, b1.b0 b0Var, r8.c cVar, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        r8.c cVar2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i12;
        int v10;
        int i13;
        int i14;
        int i15;
        rVar2.d0(-1877370462);
        if (rVar2.g(s1Var)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i16 = i11 | i10;
        if ((i10 & 48) == 0) {
            if (rVar2.g(rVar)) {
                i15 = 32;
            } else {
                i15 = 16;
            }
            i16 |= i15;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.i(b0Var)) {
                i14 = 256;
            } else {
                i14 = 128;
            }
            i16 |= i14;
        }
        int i17 = i16 | 3072;
        if ((i10 & 24576) == 0) {
            if (rVar2.i(dVar)) {
                i13 = 16384;
            } else {
                i13 = 8192;
            }
            i17 |= i13;
        }
        if ((i17 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i17 & 1, z3)) {
            Object Q = rVar2.Q();
            Object obj = k2.m.f5607a;
            if (Q == obj) {
                Q = d.U;
                rVar2.m0(Q);
            }
            r8.c cVar3 = (r8.c) Q;
            Object Q2 = rVar2.Q();
            Object obj2 = Q2;
            if (Q2 == obj) {
                w2.p pVar = new w2.p();
                pVar.add(s1Var.c());
                rVar2.m0(pVar);
                obj2 = pVar;
            }
            w2.p pVar2 = (w2.p) obj2;
            Object Q3 = rVar2.Q();
            if (Q3 == obj) {
                long[] jArr = y0.o0.f9596a;
                Q3 = new y0.h0();
                rVar2.m0(Q3);
            }
            y0.h0 h0Var = (y0.h0) Q3;
            Object c10 = s1Var.c();
            k2.j1 j1Var = s1Var.f668d;
            if (s8.j.b(c10, j1Var.getValue())) {
                rVar2.c0(321145192);
                if (pVar2.size() == 1 && s8.j.b(pVar2.get(0), j1Var.getValue())) {
                    rVar2.c0(316295552);
                    rVar2.q(false);
                    z10 = false;
                } else {
                    rVar2.c0(321279546);
                    if ((i17 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    Object Q4 = rVar2.Q();
                    if (z13 || Q4 == obj) {
                        Q4 = new h(2, s1Var);
                        rVar2.m0(Q4);
                    }
                    r8.c cVar4 = (r8.c) Q4;
                    s8.j.f("predicate", cVar4);
                    int v11 = z.c.v(pVar2);
                    if (v11 >= 0) {
                        int i18 = 0;
                        i12 = 0;
                        while (true) {
                            Object obj3 = pVar2.get(i18);
                            if (!((Boolean) cVar4.g(obj3)).booleanValue()) {
                                if (i12 != i18) {
                                    pVar2.set(i12, obj3);
                                }
                                i12++;
                            }
                            if (i18 == v11) {
                                break;
                            } else {
                                i18++;
                            }
                        }
                    } else {
                        i12 = 0;
                    }
                    if (i12 < pVar2.size() && i12 <= (v10 = z.c.v(pVar2))) {
                        while (true) {
                            pVar2.remove(v10);
                            if (v10 == i12) {
                                break;
                            } else {
                                v10--;
                            }
                        }
                    }
                    h0Var.a();
                    z10 = false;
                    rVar2.q(false);
                }
            } else {
                z10 = false;
                rVar2.c0(316295552);
            }
            rVar2.q(z10);
            if (!h0Var.b(j1Var.getValue())) {
                rVar2.c0(321536443);
                ListIterator listIterator = pVar2.listIterator();
                int i19 = 0;
                while (true) {
                    e8.a aVar = (e8.a) listIterator;
                    if (aVar.hasNext()) {
                        if (s8.j.b(cVar3.g(aVar.next()), cVar3.g(j1Var.getValue()))) {
                            break;
                        } else {
                            i19++;
                        }
                    } else {
                        i19 = -1;
                        break;
                    }
                }
                if (i19 == -1) {
                    pVar2.add(j1Var.getValue());
                } else {
                    pVar2.set(i19, j1Var.getValue());
                }
                h0Var.a();
                int size = pVar2.size();
                for (int i20 = 0; i20 < size; i20++) {
                    Object obj4 = pVar2.get(i20);
                    h0Var.m(obj4, s2.i.c(-934471669, new r0(s1Var, b0Var, obj4, dVar), rVar2));
                }
                z11 = false;
            } else {
                z11 = false;
                rVar2.c0(316295552);
            }
            rVar2.q(z11);
            v3.n0 d10 = j1.q.d(y2.c.P, z11);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c11 = y2.a.c(rVar2, rVar);
            x3.h.O.getClass();
            r8.a aVar2 = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(aVar2);
            } else {
                rVar2.p0();
            }
            k2.s.D(d10, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar2, x3.g.f9322h);
            k2.s.D(c11, rVar2, x3.g.f9319d);
            rVar2.c0(-1312707512);
            int size2 = pVar2.size();
            for (int i21 = 0; i21 < size2; i21++) {
                Object obj5 = pVar2.get(i21);
                rVar2.a0(1171574969, cVar3.g(obj5));
                r8.e eVar = (r8.e) h0Var.g(obj5);
                if (eVar == null) {
                    rVar2.c0(1959122128);
                    z12 = false;
                } else {
                    z12 = false;
                    rVar2.c0(1171576145);
                    eVar.e(rVar2, 0);
                }
                rVar2.q(z12);
                rVar2.q(z12);
            }
            rVar2.q(false);
            rVar2.q(true);
            cVar2 = cVar3;
        } else {
            rVar2.W();
            cVar2 = cVar;
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new n(s1Var, rVar, b0Var, cVar2, dVar, i10);
        }
    }

    public static final void e(Object obj, y2.r rVar, b1.b0 b0Var, String str, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        int i12;
        int i13;
        boolean z3;
        b1.b0 b0Var2;
        k2.r rVar3;
        y2.r rVar4;
        s2.d dVar2;
        String str2;
        rVar2.d0(-513216493);
        if (rVar2.g(obj)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i11 | i10;
        if (rVar2.g(rVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i15 = i14 | i12;
        if (rVar2.i(b0Var)) {
            i13 = 256;
        } else {
            i13 = 128;
        }
        int i16 = i15 | i13 | 3072;
        if ((i16 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i16 & 1, z3)) {
            b0Var2 = b0Var;
            rVar3 = rVar2;
            d(x1.e(obj, "Crossfade", rVar2, (i16 & 14) | 48), rVar, b0Var2, null, dVar, rVar3, i16 & 58352);
            rVar4 = rVar;
            dVar2 = dVar;
            str2 = "Crossfade";
        } else {
            b0Var2 = b0Var;
            rVar3 = rVar2;
            rVar4 = rVar;
            dVar2 = dVar;
            rVar3.W();
            str2 = str;
        }
        t1 u10 = rVar3.u();
        if (u10 != null) {
            u10.f5679d = new p0(obj, rVar4, b0Var2, str2, dVar2, i10);
        }
    }

    public static final s0 f(s1 s1Var, r8.c cVar, Object obj, k2.r rVar) {
        s0 s0Var;
        rVar.a0(-422486745, s1Var);
        if (s1Var.g()) {
            rVar.c0(-212166497);
            rVar.q(false);
            if (((Boolean) cVar.g(obj)).booleanValue()) {
                s0Var = s0.Q;
            } else if (((Boolean) cVar.g(s1Var.c())).booleanValue()) {
                s0Var = s0.R;
            } else {
                s0Var = s0.P;
            }
        } else {
            rVar.c0(-211892364);
            Object Q = rVar.Q();
            if (Q == k2.m.f5607a) {
                Q = k2.s.x(Boolean.FALSE);
                rVar.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            if (((Boolean) cVar.g(s1Var.c())).booleanValue()) {
                z0Var.setValue(Boolean.TRUE);
            }
            if (((Boolean) cVar.g(obj)).booleanValue()) {
                s0Var = s0.Q;
            } else if (((Boolean) z0Var.getValue()).booleanValue()) {
                s0Var = s0.R;
            } else {
                s0Var = s0.P;
            }
            rVar.q(false);
        }
        rVar.q(false);
        return s0Var;
    }
}
