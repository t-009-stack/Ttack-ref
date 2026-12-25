package com.oxprobabillity.hardtack;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.v2 f2025a = new k2.r1(new b1.v1(9));

    public static final void a(r8.e eVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        boolean z10;
        boolean z11;
        h2.k0 d10;
        s8.j.f("look", eVar);
        rVar.d0(-709006480);
        if (rVar.i(eVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        boolean z12 = true;
        int i13 = 0;
        if ((i12 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            if ((((Configuration) rVar.k(y3.k0.f9745a)).uiMode & 48) == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            Boolean valueOf = Boolean.valueOf(z10);
            boolean h6 = rVar.h(z10);
            Object Q = rVar.Q();
            h8.c cVar = null;
            Object obj = k2.m.f5607a;
            if (h6 || Q == obj) {
                Q = new n(z10, cVar, i13);
                rVar.m0(Q);
            }
            k2.s.h(valueOf, rVar, (r8.e) Q);
            mh b10 = pn.b();
            if (qn.a() == q.T) {
                z11 = true;
            } else {
                z11 = false;
            }
            Boolean valueOf2 = Boolean.valueOf(b10.f1938q);
            Boolean valueOf3 = Boolean.valueOf(z11);
            if ((i12 & 14) != 4) {
                z12 = false;
            }
            boolean g5 = rVar.g(b10) | z12 | rVar.h(z11);
            Object Q2 = rVar.Q();
            if (g5 || Q2 == obj) {
                Q2 = new o(eVar, b10, z11, null);
                rVar.m0(Q2);
            }
            k2.s.g(valueOf2, valueOf3, (r8.e) Q2, rVar);
            if (b10.f1938q) {
                k2.v2 v2Var = h2.l0.f4279a;
                long j7 = j2.d.f5231z;
                d10 = new h2.k0(j7, j2.d.f5215j, j2.d.A, j2.d.f5216k, j2.d.e, j2.d.E, j2.d.f5219n, j2.d.F, j2.d.f5220o, j2.d.R, j2.d.f5225t, j2.d.S, j2.d.f5226u, j2.d.f5207a, j2.d.f5212g, j2.d.I, j2.d.f5223r, j2.d.Q, j2.d.f5224s, j7, j2.d.f5211f, j2.d.f5210d, j2.d.f5208b, j2.d.f5213h, j2.d.f5209c, j2.d.f5214i, j2.d.f5229x, j2.d.f5230y, j2.d.D, j2.d.J, j2.d.P, j2.d.K, j2.d.L, j2.d.M, j2.d.N, j2.d.O, j2.d.B, j2.d.C, j2.d.f5217l, j2.d.f5218m, j2.d.G, j2.d.H, j2.d.f5221p, j2.d.f5222q, j2.d.T, j2.d.U, j2.d.f5227v, j2.d.f5228w);
            } else {
                d10 = h2.l0.d();
            }
            long j9 = b10.f1928g;
            long j10 = b10.f1929h;
            long j11 = b10.f1930i;
            h2.k0 k0Var = d10;
            long j12 = b10.f1925c;
            long j13 = b10.e;
            long j14 = b10.f1923a;
            long j15 = b10.f1927f;
            long j16 = b10.f1924b;
            h2.k0 k0Var2 = new h2.k0(j9, j10, j9, j10, k0Var.e, j11, k0Var.f4210g, j12, j13, j11, k0Var.f4214k, k0Var.f4215l, k0Var.f4216m, j14, j13, j14, j13, j12, j15, j14, k0Var.f4224u, k0Var.f4225v, b10.f1931j, b10.f1932k, k0Var.f4228y, k0Var.f4229z, j15, b10.f1926d, k0Var.C, k0Var.D, k0Var.E, j12, j16, j12, j16, k0Var.J, k0Var.K, k0Var.L, k0Var.M, k0Var.N, k0Var.O, k0Var.P, k0Var.Q, k0Var.R, k0Var.S, k0Var.T, k0Var.U, k0Var.V);
            List list = jb.f1817a;
            rVar.a0(1544608525, jb.f().f1657a);
            h2.i3.b(k0Var2, null, null, s2.i.c(304197903, new l(b10, 0), rVar), rVar, 3072);
            rVar.q(false);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new m(i10, eVar);
        }
    }

    public static final void b(lh lhVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(775617094);
        int i12 = 4;
        if (rVar.g(lhVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if ((i13 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i13 & 1, z3)) {
            if (lhVar instanceof ug) {
                rVar.c0(-515151897);
                ArrayList arrayList = z9.f2436a;
                r9 a10 = z9.a(((ug) lhVar).f2237a);
                if (a10 == null) {
                    rVar.c0(-515129082);
                } else {
                    rVar.c0(-515129081);
                    e9.F(a10, rVar, 0);
                }
                rVar.q(false);
                rVar.q(false);
            } else {
                Object obj = null;
                if (lhVar instanceof og) {
                    rVar.c0(-515073374);
                    ArrayList arrayList2 = z9.f2438c;
                    int size = arrayList2.size();
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size) {
                            break;
                        }
                        Object obj2 = arrayList2.get(i14);
                        i14++;
                        if (s8.j.b(((u9) obj2).f2232a, ((og) lhVar).f2008a)) {
                            obj = obj2;
                            break;
                        }
                    }
                    u9 u9Var = (u9) obj;
                    if (u9Var == null) {
                        rVar.c0(-515022690);
                    } else {
                        rVar.c0(-515022689);
                        e9.D(u9Var, rVar, 0);
                    }
                    rVar.q(false);
                    rVar.q(false);
                } else {
                    if (lhVar instanceof bh) {
                        rVar.c0(-1956274432);
                        bh bhVar = (bh) lhVar;
                        e9.j(bhVar.f1490a, bhVar.f1491b, rVar, 0);
                    } else if (lhVar instanceof ch) {
                        rVar.c0(-1956273036);
                        lk.f(((ch) lhVar).f1533a, rVar, 0);
                    } else if (lhVar instanceof tg) {
                        rVar.c0(-1956271938);
                        tg tgVar = (tg) lhVar;
                        lk.c(tgVar.f2219a, tgVar.f2220b, rVar, 0);
                    } else if (lhVar instanceof rg) {
                        rVar.c0(-1956270456);
                        rg rgVar = (rg) lhVar;
                        lk.a(rgVar.f2137a, rgVar.f2138b, rgVar.f2139c, rVar, 0);
                    } else if (lhVar instanceof jh) {
                        rVar.c0(-1956268596);
                        ((jh) lhVar).f1834a.a(0, rVar);
                    } else {
                        if (lhVar instanceof pg) {
                            rVar.c0(-1956267722);
                            x5.h(((pg) lhVar).f2043a, rVar, 0);
                        } else if (s8.j.b(lhVar, qg.f2067a)) {
                            rVar.c0(-1956266604);
                            x5.g(0, rVar);
                        } else if (lhVar instanceof eh) {
                            rVar.c0(-1956265514);
                            x5.r(((eh) lhVar).f1594a, rVar, 0);
                        } else if (lhVar instanceof hh) {
                            rVar.c0(-514645388);
                            Iterator it = wk.f2347a.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (((vk) next).f2310a.equals(((hh) lhVar).f1737a)) {
                                    obj = next;
                                    break;
                                }
                            }
                            vk vkVar = (vk) obj;
                            if (vkVar == null) {
                                rVar.c0(-514604314);
                            } else {
                                rVar.c0(-514604313);
                                e9.N0(vkVar, rVar, 0);
                            }
                            rVar.q(false);
                            rVar.q(false);
                        } else {
                            if (lhVar instanceof mg) {
                                rVar.c0(-1956261188);
                                e9.h(((mg) lhVar).f1919a, rVar, 0);
                            } else if (s8.j.b(lhVar, zg.f2442a)) {
                                rVar.c0(-1956259950);
                                e9.e0(0, rVar);
                            } else if (s8.j.b(lhVar, dh.f1564a)) {
                                rVar.c0(-1956259055);
                                e9.D0(0, rVar);
                            } else if (s8.j.b(lhVar, ng.f1953a)) {
                                rVar.c0(-1956258125);
                                e9.q(0, rVar);
                            } else if (s8.j.b(lhVar, gh.f1673a)) {
                                rVar.c0(-1956257100);
                                e9.M0(0, rVar);
                            } else if (s8.j.b(lhVar, wg.f2345a)) {
                                rVar.c0(-1956256044);
                                e9.R(0, rVar);
                            } else if (s8.j.b(lhVar, ah.f1451a)) {
                                rVar.c0(-1956255054);
                                e9.x0(0, rVar);
                            } else if (s8.j.b(lhVar, ih.f1787a)) {
                                rVar.c0(-1956254159);
                                nn.s(0, rVar);
                            } else if (s8.j.b(lhVar, kh.f1878a)) {
                                rVar.c0(-1956253295);
                                x5.u(0, rVar);
                            } else {
                                if (s8.j.b(lhVar, vg.f2307a)) {
                                    rVar.c0(-1956252203);
                                    e9.N(0, rVar);
                                } else if (s8.j.b(lhVar, yg.f2405a)) {
                                    rVar.c0(-1956251244);
                                    e9.Z(null, rVar, 0, 1);
                                } else if (lhVar instanceof sg) {
                                    rVar.c0(-1956250088);
                                    e9.v(((sg) lhVar).f2178a, rVar, 0);
                                } else if (s8.j.b(lhVar, fh.f1647a)) {
                                    rVar.c0(-1956248974);
                                    e9.K0(0, rVar);
                                } else if (s8.j.b(lhVar, xg.f2378a)) {
                                    rVar.c0(-1956247980);
                                    e9.V(0, rVar);
                                } else {
                                    rVar.c0(-1956280466);
                                    rVar.q(false);
                                    throw new RuntimeException();
                                }
                                rVar.q(false);
                            }
                            rVar.q(false);
                        }
                        rVar.q(false);
                    }
                    rVar.q(false);
                }
            }
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a9.v(lhVar, i10, i12);
        }
    }

    public static final void c(om omVar, s2.d dVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        boolean z10;
        s8.j.f("stack", omVar);
        w2.p pVar = omVar.f2024c;
        rVar.d0(-1866194508);
        if (rVar.i(omVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        boolean z11 = true;
        if ((i12 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            v2.e f10 = v2.m.f(rVar);
            m8 m8Var = (m8) d8.o.o0(pVar);
            int size = pVar.size();
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = new k2.g1(size);
                rVar.m0(Q);
            }
            k2.g1 g1Var = (k2.g1) Q;
            if (size >= g1Var.h()) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean e = rVar.e(size);
            Object Q2 = rVar.Q();
            if (e || Q2 == fVar) {
                Q2 = new i(size, g1Var, 0);
                rVar.m0(Q2);
            }
            k2.s.i((r8.a) Q2, rVar);
            if (size <= 1) {
                z11 = false;
            }
            boolean i13 = rVar.i(omVar);
            Object Q3 = rVar.Q();
            if (i13 || Q3 == fVar) {
                Q3 = new a0.a(10, omVar);
                rVar.m0(Q3);
            }
            a.a.a(z11, (r8.a) Q3, rVar, 0, 0);
            boolean h6 = rVar.h(z10);
            Object Q4 = rVar.Q();
            if (h6 || Q4 == fVar) {
                Q4 = new h(1, z10);
                rVar.m0(Q4);
            }
            r8.c cVar = (r8.c) Q4;
            Object Q5 = rVar.Q();
            if (Q5 == fVar) {
                Q5 = new b9.f(5);
                rVar.m0(Q5);
            }
            a1.p.b(m8Var, null, cVar, null, "page", (r8.c) Q5, s2.i.c(1986905799, new j(f10, omVar, dVar, 0), rVar), rVar, 1794048, 10);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a8.t(omVar, dVar, i10, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(jn jnVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        boolean z10;
        long j7;
        boolean z11;
        boolean z12;
        m4.z zVar;
        k2.r rVar2 = rVar;
        rVar2.d0(-1596920775);
        int i12 = 4;
        if (rVar2.e(jnVar.ordinal())) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if ((i13 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i13 & 1, z3)) {
            long j9 = pn.b().f1923a;
            f3.k0 k0Var = f3.y.f3602b;
            y2.o oVar = y2.o.f9663a;
            y2.r f10 = d1.n.f(oVar, j9, k0Var);
            j1.x a10 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar2, 0);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, f10);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a10, rVar2, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar2, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar2, valueOf, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar2, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar2, eVar4);
            w5.r(0.0f, rVar2, 0, 1);
            y2.r B = j1.d.B(j1.u1.f(j1.d.w(j1.u1.f5062a), 62), 4, 0.0f, 2);
            j1.p1 a11 = j1.n1.a(j1.j.f5011a, y2.c.Y, rVar2, 0);
            int hashCode2 = Long.hashCode(rVar2.T);
            k2.o1 m11 = rVar2.m();
            y2.r c11 = y2.a.c(rVar2, B);
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(a11, rVar2, eVar);
            k2.s.D(m11, rVar2, eVar2);
            a1.a.q(hashCode2, rVar2, eVar3, rVar2, dVar);
            k2.s.D(c11, rVar2, eVar4);
            rVar2.c0(-1923802280);
            k8.b bVar = jn.W;
            bVar.getClass();
            c8.r rVar3 = new c8.r(i12, bVar);
            while (rVar3.hasNext()) {
                jn jnVar2 = (jn) rVar3.next();
                if (jnVar2 == jnVar) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                mh b10 = pn.b();
                if (z10) {
                    j7 = b10.f1930i;
                } else {
                    j7 = b10.f1927f;
                }
                long j10 = j7;
                if (1.0f <= 0.0d) {
                    k1.a.a("invalid weight; must be greater than zero");
                }
                y2.r c12 = j1.u1.c(new j1.b1(1.0f, true), 1.0f);
                f4.j jVar = new f4.j(i12);
                boolean h6 = rVar2.h(z10) | rVar2.e(jnVar2.ordinal());
                Object Q = rVar2.Q();
                k2.f fVar2 = k2.m.f5607a;
                if (!h6 && Q != fVar2) {
                    z11 = true;
                } else {
                    z11 = true;
                    Q = new a8.v(z10, jnVar2, 1 == true ? 1 : 0);
                    rVar2.m0(Q);
                }
                boolean z13 = z11;
                y2.r V = w5.V(w5.X(c12, false, null, jVar, null, (r8.a) Q, rVar2, 11), "tab-" + jnVar2.name());
                boolean h10 = rVar2.h(z10);
                Object Q2 = rVar2.Q();
                if (!h10 && Q2 != fVar2) {
                    z12 = false;
                } else {
                    z12 = false;
                    Q2 = new h(0 == true ? 1 : 0, z10);
                    rVar2.m0(Q2);
                }
                y2.r b11 = f4.p.b(V, z12, (r8.c) Q2);
                j1.x a12 = j1.w.a(j1.j.e, y2.c.f9651c0, rVar2, 54);
                int hashCode3 = Long.hashCode(rVar2.T);
                k2.o1 m12 = rVar2.m();
                y2.r c13 = y2.a.c(rVar2, b11);
                x3.h.O.getClass();
                x3.f fVar3 = x3.g.f9317b;
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar3);
                } else {
                    rVar2.p0();
                }
                k2.s.D(a12, rVar2, x3.g.f9320f);
                k2.s.D(m12, rVar2, x3.g.e);
                k2.s.u(rVar2, Integer.valueOf(hashCode3), x3.g.f9321g);
                k2.s.z(rVar2, x3.g.f9322h);
                k2.s.D(c13, rVar2, x3.g.f9319d);
                w5.J(jnVar2.Q, j10, 24, null, null, rVar2, 384, 24);
                j1.d.g(rVar2, j1.u1.f(oVar, 2));
                String F1 = e9.F1(jnVar2.P, new Object[0], null, null, 28);
                m4.z zVar2 = q8.f2058a;
                if (z10) {
                    zVar = q8.f2059b;
                } else {
                    zVar = q8.f2058a;
                }
                w5.Q(F1, q8.j(15, zVar), j10, null, 0, null, true, 0.0f, rVar, 1572864, 184);
                rVar2 = rVar;
                rVar2.q(z13);
                oVar = oVar;
                i12 = 4;
            }
            a1.a.y(rVar2, false, true, true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new f(jnVar, i10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x01db, code lost:
    
        if (s8.j.b(((com.oxprobabillity.hardtack.m8) d8.o.o0(((com.oxprobabillity.hardtack.om) r2).f2024c)).f1914a, new com.oxprobabillity.hardtack.jh(com.oxprobabillity.hardtack.sn.f2181a0)) == false) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(int r20, k2.r r21) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.p.e(int, k2.r):void");
    }

    public static final void f(String str) {
        s8.j.f("t", str);
        ((ClipboardManager) h7.g().getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText("Hardtack", str));
        ka.a(2);
    }

    public static final void g(String str) {
        s8.j.f("n", str);
        h(new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(str))));
    }

    public static final void h(Intent intent) {
        Object d10;
        try {
            ContextWrapper contextWrapper = MainActivity.f1420k0;
            if (contextWrapper == null) {
                contextWrapper = h7.g();
            }
            if (MainActivity.f1420k0 == null) {
                intent = intent.addFlags(268435456);
            }
            contextWrapper.startActivity(intent);
            d10 = c8.a0.f1343a;
        } catch (Throwable th) {
            d10 = za.b.d(th);
        }
        if (c8.m.a(d10) != null) {
            k2.j1 j1Var = rk.f2143a;
            rk.c(e9.F1("No app on this phone can open that.", new Object[0], null, null, 28));
        }
    }

    public static final Object i(String str, r8.a aVar, k2.r rVar, int i10) {
        s8.j.f("make", aVar);
        HashMap hashMap = (HashMap) rVar.k(f2025a);
        boolean g5 = rVar.g(hashMap);
        Object Q = rVar.Q();
        if (!g5 && Q != k2.m.f5607a) {
            return Q;
        }
        Object obj = hashMap.get(str);
        if (obj == null) {
            obj = aVar.a();
            hashMap.put(str, obj);
        }
        s8.j.d("null cannot be cast to non-null type T of com.oxprobabillity.hardtack.AppKt.held", obj);
        rVar.m0(obj);
        return obj;
    }

    public static final void j(String str) {
        s8.j.f("u", str);
        h(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    public static final void k(File file, String str) {
        Uri d10 = FileProvider.d(h7.g(), h7.g().getPackageName() + ".files", file);
        Intent addFlags = new Intent("android.intent.action.SEND").setType(str).putExtra("android.intent.extra.STREAM", d10).addFlags(1);
        addFlags.setClipData(ClipData.newRawUri(null, d10));
        Intent createChooser = Intent.createChooser(addFlags, null);
        s8.j.e("createChooser(...)", createChooser);
        h(createChooser);
    }

    public static final void l(String str) {
        s8.j.f("t", str);
        Intent createChooser = Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", str), null);
        s8.j.e("createChooser(...)", createChooser);
        h(createChooser);
    }
}
