package b2;

import a8.c1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import b1.k0;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.b9;
import com.oxprobabillity.hardtack.bg;
import com.oxprobabillity.hardtack.cn;
import com.oxprobabillity.hardtack.e9;
import com.oxprobabillity.hardtack.fo;
import com.oxprobabillity.hardtack.h7;
import com.oxprobabillity.hardtack.hf;
import com.oxprobabillity.hardtack.id;
import com.oxprobabillity.hardtack.jb;
import com.oxprobabillity.hardtack.k6;
import com.oxprobabillity.hardtack.l6;
import com.oxprobabillity.hardtack.lf;
import com.oxprobabillity.hardtack.nb;
import com.oxprobabillity.hardtack.nn;
import com.oxprobabillity.hardtack.pn;
import com.oxprobabillity.hardtack.q8;
import com.oxprobabillity.hardtack.r9;
import com.oxprobabillity.hardtack.rd;
import com.oxprobabillity.hardtack.s4;
import com.oxprobabillity.hardtack.sn;
import com.oxprobabillity.hardtack.uj;
import com.oxprobabillity.hardtack.uo;
import com.oxprobabillity.hardtack.w5;
import com.oxprobabillity.hardtack.wc;
import com.oxprobabillity.hardtack.x5;
import com.oxprobabillity.hardtack.xo;
import com.oxprobabillity.hardtack.z9;
import com.oxprobabillity.hardtack.zl;
import com.oxprobabillity.hardtack.zo;
import d2.d1;
import d2.v1;
import d2.x0;
import d8.c0;
import h2.k1;
import h2.m6;
import h2.r2;
import i4.f0;
import i4.g0;
import i4.o0;
import i4.p0;
import j1.b1;
import j1.d0;
import j1.n1;
import j1.p1;
import j1.q1;
import j1.u1;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import k2.j1;
import k2.o1;
import k2.u2;
import k2.z0;
import org.maplibre.android.log.Logger;
import r3.h0;
import s1.g1;
import s1.y0;
import v3.m0;
import v3.n0;
import y3.e1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class k implements r8.f {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ k(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [s1.g1, java.lang.Object] */
    private final Object d(Object obj, Object obj2, Object obj3) {
        int i10;
        int i11;
        p0 p0Var = (p0) this.Q;
        k2.r rVar = (k2.r) obj2;
        ((Integer) obj3).getClass();
        rVar.c0(1582736677);
        u4.c cVar = (u4.c) rVar.k(e1.f9699h);
        m4.o oVar = (m4.o) rVar.k(e1.f9702k);
        u4.m mVar = (u4.m) rVar.k(e1.f9705n);
        boolean g5 = rVar.g(p0Var) | rVar.e(mVar.ordinal());
        Object Q = rVar.Q();
        Object obj4 = k2.m.f5607a;
        if (g5 || Q == obj4) {
            Q = f0.h(p0Var, mVar);
            rVar.m0(Q);
        }
        p0 p0Var2 = (p0) Q;
        boolean g10 = rVar.g(oVar) | rVar.g(p0Var2);
        Object Q2 = rVar.Q();
        if (g10 || Q2 == obj4) {
            g0 g0Var = p0Var2.f4787a;
            m4.p pVar = g0Var.f4729f;
            m4.z zVar = g0Var.f4727c;
            if (zVar == null) {
                zVar = m4.z.T;
            }
            m4.v vVar = g0Var.f4728d;
            if (vVar != null) {
                i10 = vVar.f6596a;
            } else {
                i10 = 0;
            }
            m4.w wVar = g0Var.e;
            if (wVar != null) {
                i11 = wVar.f6597a;
            } else {
                i11 = 65535;
            }
            Q2 = ((m4.q) oVar).b(pVar, zVar, i10, i11);
            rVar.m0(Q2);
        }
        u2 u2Var = (u2) Q2;
        Object Q3 = rVar.Q();
        Object obj5 = Q3;
        if (Q3 == obj4) {
            Object value = u2Var.getValue();
            ?? obj6 = new Object();
            obj6.f8314a = mVar;
            obj6.f8315b = cVar;
            obj6.f8316c = oVar;
            obj6.f8317d = p0Var;
            obj6.e = value;
            obj6.f8318f = y0.b(p0Var, cVar, oVar);
            rVar.m0(obj6);
            obj5 = obj6;
        }
        g1 g1Var = (g1) obj5;
        Object value2 = u2Var.getValue();
        if (mVar != g1Var.f8314a || !s8.j.b(cVar, g1Var.f8315b) || !s8.j.b(oVar, g1Var.f8316c) || !s8.j.b(p0Var2, g1Var.f8317d) || !s8.j.b(value2, g1Var.e)) {
            g1Var.f8314a = mVar;
            g1Var.f8315b = cVar;
            g1Var.f8316c = oVar;
            g1Var.f8317d = p0Var2;
            g1Var.e = value2;
            g1Var.f8318f = y0.b(p0Var2, cVar, oVar);
        }
        boolean i12 = rVar.i(g1Var);
        Object Q4 = rVar.Q();
        if (i12 || Q4 == obj4) {
            Q4 = new k(18, g1Var);
            rVar.m0(Q4);
        }
        y2.r k10 = v3.x.k(y2.o.f9663a, (r8.f) Q4);
        rVar.q(false);
        return k10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v130 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        boolean z10;
        int i10;
        String F1;
        long j7;
        ?? r72;
        boolean z11;
        uo uoVar;
        boolean z12;
        int i11;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        String F12;
        boolean z19;
        String F13;
        int P;
        int i12 = 7;
        int i13 = 23;
        int i14 = 12;
        int i15 = 3;
        int i16 = 2;
        int i17 = 28;
        int i18 = 16;
        boolean z20 = false;
        boolean z21 = false;
        switch (this.P) {
            case 0:
                l lVar = (l) this.Q;
                int intValue = ((Integer) obj).intValue();
                int intValue2 = ((Integer) obj2).intValue();
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                if (!booleanValue) {
                    intValue = lVar.f743j0.v(intValue);
                }
                if (!booleanValue) {
                    intValue2 = lVar.f743j0.v(intValue2);
                }
                if (lVar.f742i0) {
                    long j9 = lVar.f740g0.f6872b;
                    int i19 = o0.f4777c;
                    if (intValue != ((int) (j9 >> 32)) || intValue2 != ((int) (j9 & 4294967295L))) {
                        if (Math.min(intValue, intValue2) >= 0 && Math.max(intValue, intValue2) <= lVar.f740g0.f6871a.Q.length()) {
                            if (booleanValue || intValue == intValue2) {
                                z3 = true;
                                v1 v1Var = lVar.f744k0;
                                v1Var.t(false);
                                v1Var.q(s1.f0.P);
                            } else {
                                z3 = true;
                                lVar.f744k0.h(true);
                            }
                            lVar.f741h0.f8414v.g(new n4.v(lVar.f740g0.f6871a, f0.b(intValue, intValue2), (o0) null));
                        } else {
                            v1 v1Var2 = lVar.f744k0;
                            v1Var2.t(false);
                            v1Var2.q(s1.f0.P);
                            z3 = false;
                        }
                        return Boolean.valueOf(z3);
                    }
                }
                z3 = false;
                return Boolean.valueOf(z3);
            case BuildConfig.VERSION_CODE /* 1 */:
                com.oxprobabillity.hardtack.a aVar = (com.oxprobabillity.hardtack.a) this.Q;
                int i20 = aVar.f1434k;
                k2.r rVar = (k2.r) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                s8.j.f("$this$FlowRow", (j1.o0) obj);
                if ((intValue3 & 17) != 16) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar.T(intValue3 & 1, z10)) {
                    String str = aVar.f1425a;
                    List list = com.oxprobabillity.hardtack.a.f1423n;
                    if (str.equals(x5.F().f1425a)) {
                        rVar.c0(-1194473539);
                        i10 = 0;
                        e9.Q0(e9.F1("Best for this phone", new Object[0], null, null, 28), pn.b().f1933l, rVar, 0);
                    } else {
                        i10 = 0;
                        rVar.c0(1626061514);
                    }
                    rVar.q(i10);
                    if (x5.E() >= i20) {
                        rVar.c0(-1194471444);
                        F1 = e9.F1(aVar.f1436m, new Object[i10], null, null, 28);
                        j7 = pn.b().f1927f;
                        r72 = i10;
                    } else {
                        rVar.c0(-1194470537);
                        F1 = e9.F1("Needs {0} GB of memory, this phone has {1}", new Object[]{Integer.valueOf(i20), Integer.valueOf(x5.E())}, null, null, 28);
                        j7 = pn.b().f1931j;
                        r72 = 0;
                    }
                    e9.Q0(F1, j7, rVar, r72);
                    rVar.q(r72);
                    e9.Q0(aVar.f1433j, pn.b().f1927f, rVar, r72);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                fo foVar = (fo) this.Q;
                j1.v vVar = (j1.v) obj;
                k2.r rVar2 = (k2.r) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                k2.f fVar = k2.m.f5607a;
                s8.j.f("$this$BoxWithConstraints", vVar);
                if ((intValue4 & 6) == 0) {
                    if (rVar2.g(vVar)) {
                        i11 = 4;
                    } else {
                        i11 = 2;
                    }
                    intValue4 |= i11;
                }
                if ((intValue4 & 19) != 18) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar2.T(intValue4 & 1, z11)) {
                    int g5 = u4.a.g(vVar.f5071b);
                    int ordinal = foVar.ordinal();
                    if (ordinal != 2) {
                        if (ordinal != 3) {
                            if (ordinal != 4) {
                                if (ordinal != 5) {
                                    if (ordinal != 6) {
                                        uoVar = new uo(e9.F1("Without internet", new Object[0], null, null, 28), "wifi.slash", e9.F1("The net goes down. This stays on.", new Object[0], null, null, 28), e9.F1("Everything in Hardtack lives on this phone. Try it: switch the city off.", new Object[0], null, null, 28));
                                    } else {
                                        uoVar = new uo(e9.F1("Tools", new Object[0], null, null, 28), "wrench.and.screwdriver.fill", e9.F1("{0} tools in your pocket", new Object[]{Integer.valueOf(sn.f2198r0.a())}, null, null, 28), e9.F1("A compass, an SOS light, a night sky, a phrasebook. Most need nothing but this phone. Tap one to see what it does.", new Object[0], null, null, 28));
                                    }
                                } else {
                                    uoVar = new uo(e9.F1("Nearby chat", new Object[0], null, null, 28), "bubble.left.and.bubble.right.fill", e9.F1("Messages without a network", new Object[0], null, null, 28), e9.F1("They hop from phone to phone over Bluetooth and Wi-Fi, iPhone or Android. Drag Maya and watch the way change.", new Object[0], null, null, 28));
                                }
                            } else {
                                uoVar = new uo(e9.F1("Ask", new Object[0], null, null, 28), "text.bubble.fill", e9.F1("Ask, and see the source", new Object[0], null, null, 28), e9.F1("Answers come from your own books and guides, with the page they came from. The AI that writes them is an extra download. Without it, Ask still finds the right page.", new Object[0], null, null, 28));
                            }
                        } else {
                            uoVar = new uo(e9.F1("Map", new Object[0], null, null, 28), "map.fill", e9.F1("A map that finds the way", new Object[0], null, null, 28), e9.F1("Save your area once: streets, paths, hospitals, water, even photos from space. Routes and search then work offline.", new Object[0], null, null, 28));
                        }
                    } else {
                        String F14 = e9.F1("Library", new Object[0], null, null, 28);
                        String F15 = e9.F1("Help you can read right now", new Object[0], null, null, 28);
                        ArrayList arrayList = z9.f2436a;
                        uoVar = new uo(F14, "books.vertical.fill", F15, e9.F1("{0} checked guides are already inside. Wikipedia, medicine and repair books are a tap away in the Library.", new Object[]{Integer.valueOf(((ArrayList) z9.f2437b.f1401b).size())}, null, null, 28));
                    }
                    y2.o oVar = y2.o.f9663a;
                    y2.r r4 = d1.n.r(u1.f5064c, d1.n.q(rVar2), true);
                    j1.e eVar = j1.j.f5013c;
                    y2.h hVar = y2.c.f9650b0;
                    j1.x a10 = j1.w.a(eVar, hVar, rVar2, 0);
                    int hashCode = Long.hashCode(rVar2.T);
                    o1 m10 = rVar2.m();
                    y2.r c10 = y2.a.c(rVar2, r4);
                    x3.h.O.getClass();
                    x3.f fVar2 = x3.g.f9317b;
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar2);
                    } else {
                        rVar2.p0();
                    }
                    x3.e eVar2 = x3.g.f9320f;
                    k2.s.D(a10, rVar2, eVar2);
                    x3.e eVar3 = x3.g.e;
                    k2.s.D(m10, rVar2, eVar3);
                    Integer valueOf = Integer.valueOf(hashCode);
                    x3.e eVar4 = x3.g.f9321g;
                    k2.s.u(rVar2, valueOf, eVar4);
                    x3.d dVar = x3.g.f9322h;
                    k2.s.z(rVar2, dVar);
                    x3.e eVar5 = x3.g.f9319d;
                    k2.s.D(c10, rVar2, eVar5);
                    float f10 = 20;
                    uo uoVar2 = uoVar;
                    y2.r D = j1.d.D(j1.d.B(oVar, f10, 0.0f, 2), 0.0f, 6, 0.0f, 16, 5);
                    boolean e = rVar2.e(foVar.ordinal()) | rVar2.e(g5);
                    Object Q = rVar2.Q();
                    if (e || Q == fVar) {
                        Q = new l6(foVar, g5);
                        rVar2.m0(Q);
                    }
                    n0 n0Var = (n0) Q;
                    int hashCode2 = Long.hashCode(rVar2.T);
                    o1 m11 = rVar2.m();
                    y2.r c11 = y2.a.c(rVar2, D);
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar2);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(n0Var, rVar2, eVar2);
                    k2.s.D(m11, rVar2, eVar3);
                    a1.a.q(hashCode2, rVar2, eVar4, rVar2, dVar);
                    k2.s.D(c11, rVar2, eVar5);
                    n0 d10 = j1.q.d(y2.c.P, true);
                    int hashCode3 = Long.hashCode(rVar2.T);
                    o1 m12 = rVar2.m();
                    y2.r c12 = y2.a.c(rVar2, oVar);
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar2);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(d10, rVar2, eVar2);
                    k2.s.D(m12, rVar2, eVar3);
                    a1.a.q(hashCode3, rVar2, eVar4, rVar2, dVar);
                    k2.s.D(c12, rVar2, eVar5);
                    int ordinal2 = foVar.ordinal();
                    if (ordinal2 != 2) {
                        if (ordinal2 != 3) {
                            if (ordinal2 != 4) {
                                if (ordinal2 != 5) {
                                    if (ordinal2 != 6) {
                                        rVar2.c0(2081558101);
                                        z12 = false;
                                        nn.b(0, rVar2);
                                    } else {
                                        z12 = false;
                                        rVar2.c0(2081557394);
                                        nn.u(0, rVar2);
                                    }
                                } else {
                                    z12 = false;
                                    rVar2.c0(2081556338);
                                    nn.k(0, rVar2);
                                }
                            } else {
                                z12 = false;
                                rVar2.c0(2081555344);
                                nn.a(0, rVar2);
                            }
                        } else {
                            z12 = false;
                            rVar2.c0(2081554416);
                            nn.z(0, rVar2);
                        }
                    } else {
                        z12 = false;
                        rVar2.c0(2081553395);
                        nn.g(0, rVar2);
                    }
                    rVar2.q(z12);
                    rVar2.q(true);
                    d0 d0Var = u1.f5062a;
                    Object Q2 = rVar2.Q();
                    if (Q2 == fVar) {
                        Q2 = k6.f1862b;
                        rVar2.m0(Q2);
                    }
                    y2.r D2 = j1.d.D(h0.b(d0Var, foVar, (PointerInputEventHandler) Q2), 0.0f, 18, 0.0f, 0.0f, 13);
                    float f11 = 8;
                    j1.x a11 = j1.w.a(j1.j.g(f11), hVar, rVar2, 6);
                    int hashCode4 = Long.hashCode(rVar2.T);
                    o1 m13 = rVar2.m();
                    y2.r c13 = y2.a.c(rVar2, D2);
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar2);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(a11, rVar2, eVar2);
                    k2.s.D(m13, rVar2, eVar3);
                    a1.a.q(hashCode4, rVar2, eVar4, rVar2, dVar);
                    k2.s.D(c13, rVar2, eVar5);
                    p1 a12 = n1.a(j1.j.g(f11), y2.c.Z, rVar2, 54);
                    int hashCode5 = Long.hashCode(rVar2.T);
                    o1 m14 = rVar2.m();
                    y2.r c14 = y2.a.c(rVar2, oVar);
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar2);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(a12, rVar2, eVar2);
                    k2.s.D(m14, rVar2, eVar3);
                    a1.a.q(hashCode5, rVar2, eVar4, rVar2, dVar);
                    k2.s.D(c14, rVar2, eVar5);
                    w5.J(uoVar2.f2283b, pn.b().f1930i, f10, null, null, rVar2, 384, 24);
                    String str2 = uoVar2.f2282a;
                    m4.z zVar = q8.f2058a;
                    w5.Q(str2, q8.j(18, q8.f2059b), pn.b().f1930i, null, 0, null, false, 0.0f, rVar2, 0, 248);
                    rVar2.q(true);
                    String str3 = uoVar2.f2284c;
                    p0 j10 = q8.j(36, q8.f2060c);
                    Object Q3 = rVar2.Q();
                    if (Q3 == fVar) {
                        Q3 = new s4(7);
                        rVar2.m0(Q3);
                    }
                    w5.Q(str3, j10, 0L, f4.p.b(oVar, false, (r8.c) Q3), 0, null, false, 0.0f, rVar2, 0, 244);
                    w5.i(uoVar2.f2285d, null, q8.c(), 0, null, rVar2, 0, 26);
                    a1.a.y(rVar2, true, true, true);
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                r9 r9Var = (r9) this.Q;
                r8.a aVar2 = (r8.a) obj;
                k2.r rVar3 = (k2.r) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                s8.j.f("it", aVar2);
                if ((intValue5 & 6) == 0) {
                    if (rVar3.i(aVar2)) {
                        i16 = 4;
                    }
                    intValue5 |= i16;
                }
                if ((intValue5 & 19) != 18) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (rVar3.T(intValue5 & 1, z13)) {
                    e9.O0(r9Var, aVar2, rVar3, (intValue5 << 3) & 112);
                } else {
                    rVar3.W();
                }
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                lf lfVar = (lf) this.Q;
                k2.r rVar4 = (k2.r) obj2;
                int intValue6 = ((Integer) obj3).intValue();
                s8.j.f("$this$item", (l1.d) obj);
                if ((intValue6 & 17) != 16) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (rVar4.T(intValue6 & 1, z14)) {
                    y2.r D3 = j1.d.D(u1.f5062a, 0.0f, 14, 0.0f, 2, 5);
                    p1 a13 = n1.a(j1.j.f5016g, y2.c.Y, rVar4, 6);
                    int hashCode6 = Long.hashCode(rVar4.T);
                    o1 m15 = rVar4.m();
                    y2.r c15 = y2.a.c(rVar4, D3);
                    x3.h.O.getClass();
                    x3.f fVar3 = x3.g.f9317b;
                    rVar4.f0();
                    if (rVar4.S) {
                        rVar4.l(fVar3);
                    } else {
                        rVar4.p0();
                    }
                    k2.s.D(a13, rVar4, x3.g.f9320f);
                    k2.s.D(m15, rVar4, x3.g.e);
                    k2.s.u(rVar4, Integer.valueOf(hashCode6), x3.g.f9321g);
                    k2.s.z(rVar4, x3.g.f9322h);
                    k2.s.D(c15, rVar4, x3.g.f9319d);
                    w5.i(e9.F1(lfVar.P, new Object[0], null, null, 28), null, null, 0, null, rVar4, 0, 30);
                    nb nbVar = nb.f1948a;
                    w5.i(h7.h(nb.b(lfVar)), null, q8.b(13, false), 0, null, rVar4, 0, 26);
                    rVar4.q(true);
                } else {
                    rVar4.W();
                }
                return c8.a0.f1343a;
            case 5:
                bg bgVar = (bg) this.Q;
                k2.r rVar5 = (k2.r) obj2;
                int intValue7 = ((Integer) obj3).intValue();
                k2.f fVar4 = k2.m.f5607a;
                s8.j.f("$this$Panel", (j1.y) obj);
                if ((intValue7 & 17) != 16) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (rVar5.T(intValue7 & 1, z15)) {
                    rd rdVar = rd.f2111a;
                    wc wcVar = wc.f2330a;
                    y7.u i21 = wc.i();
                    if (i21 == null) {
                        id idVar = rd.f2112b;
                        if (idVar != null) {
                            i21 = idVar.d();
                        } else {
                            i21 = null;
                        }
                    }
                    y2.i iVar = y2.c.Z;
                    y2.o oVar2 = y2.o.f9663a;
                    p1 a14 = n1.a(j1.j.f5011a, iVar, rVar5, 48);
                    int hashCode7 = Long.hashCode(rVar5.T);
                    o1 m16 = rVar5.m();
                    y2.r c16 = y2.a.c(rVar5, oVar2);
                    x3.h.O.getClass();
                    x3.f fVar5 = x3.g.f9317b;
                    rVar5.f0();
                    if (rVar5.S) {
                        rVar5.l(fVar5);
                    } else {
                        rVar5.p0();
                    }
                    x3.e eVar6 = x3.g.f9320f;
                    k2.s.D(a14, rVar5, eVar6);
                    x3.e eVar7 = x3.g.e;
                    k2.s.D(m16, rVar5, eVar7);
                    Integer valueOf2 = Integer.valueOf(hashCode7);
                    x3.e eVar8 = x3.g.f9321g;
                    k2.s.u(rVar5, valueOf2, eVar8);
                    x3.d dVar2 = x3.g.f9322h;
                    k2.s.z(rVar5, dVar2);
                    x3.e eVar9 = x3.g.f9319d;
                    k2.s.D(c16, rVar5, eVar9);
                    List list2 = jb.f1817a;
                    String F16 = e9.F1("Nearest: {0}", new Object[]{jb.k(bgVar.a())}, null, null, 28);
                    p0 j11 = q8.j(24, q8.f2059b);
                    if (1.0f <= 0.0d) {
                        k1.a.a("invalid weight; must be greater than zero");
                    }
                    y7.u uVar = i21;
                    w5.Q(F16, j11, 0L, new b1(1.0f, true), 1, null, false, 0.0f, rVar5, 24576, 228);
                    boolean i22 = rVar5.i(rdVar);
                    Object Q4 = rVar5.Q();
                    if (i22 || Q4 == fVar4) {
                        Q4 = new c1(0, rdVar, rd.class, "endNear", "endNear()V", 0, 0, 5);
                        rVar5.m0(Q4);
                    }
                    e9.r((r8.a) ((s8.h) Q4), rVar5, 0);
                    rVar5.q(true);
                    String str4 = (String) rd.f2119j.getValue();
                    if (str4 != null) {
                        rVar5.c0(658909508);
                        w5.i(str4, null, null, 0, null, rVar5, 0, 30);
                        String F17 = e9.F1("Save an area", new Object[0], null, null, 28);
                        boolean i23 = rVar5.i(rdVar) | rVar5.i(uVar);
                        Object Q5 = rVar5.Q();
                        Object obj4 = Q5;
                        if (i23 || Q5 == fVar4) {
                            a0.a aVar3 = new a0.a(uVar);
                            rVar5.m0(aVar3);
                            obj4 = aVar3;
                        }
                        w5.y(F17, null, false, false, null, (r8.a) obj4, rVar5, 0, 30);
                        rVar5.q(false);
                    } else if (((List) rd.f2118i.getValue()).isEmpty()) {
                        rVar5.c0(713994981);
                        y2.r z22 = j1.d.z(u1.f5062a, 16);
                        n0 d11 = j1.q.d(y2.c.T, false);
                        int hashCode8 = Long.hashCode(rVar5.T);
                        o1 m17 = rVar5.m();
                        y2.r c17 = y2.a.c(rVar5, z22);
                        rVar5.f0();
                        if (rVar5.S) {
                            rVar5.l(fVar5);
                        } else {
                            rVar5.p0();
                        }
                        k2.s.D(d11, rVar5, eVar6);
                        k2.s.D(m17, rVar5, eVar7);
                        a1.a.q(hashCode8, rVar5, eVar8, rVar5, dVar2);
                        k2.s.D(c17, rVar5, eVar9);
                        w5.F(0.0f, 0L, null, rVar5, 0, 7);
                        rVar5.q(true);
                        rVar5.q(false);
                    } else {
                        rVar5.c0(713997683);
                        y2.r h6 = u1.h(oVar2, 0.0f, 230, 1);
                        boolean i24 = rVar5.i(rdVar) | rVar5.e(bgVar.ordinal()) | rVar5.i(uVar);
                        Object Q6 = rVar5.Q();
                        Object obj5 = Q6;
                        if (i24 || Q6 == fVar4) {
                            k0 k0Var = new k0(bgVar, uVar);
                            rVar5.m0(k0Var);
                            obj5 = k0Var;
                        }
                        f2.f.c(h6, null, null, false, null, null, null, false, null, (r8.c) obj5, rVar5, 6, 510);
                        rVar5.q(false);
                    }
                } else {
                    rVar5.W();
                }
                return c8.a0.f1343a;
            case 6:
                y2.o oVar3 = y2.o.f9663a;
                hf hfVar = (hf) this.Q;
                k2.r rVar6 = (k2.r) obj2;
                int intValue8 = ((Integer) obj3).intValue();
                s8.j.f("$this$Sheet", (j1.y) obj);
                if ((intValue8 & 17) != 16) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (rVar6.T(intValue8 & 1, z16)) {
                    y2.r w10 = j1.d.w(j1.d.z(d1.n.r(oVar3, d1.n.q(rVar6), true).e(u1.f5062a), 26));
                    j1.x a15 = j1.w.a(j1.j.g(20), y2.c.f9651c0, rVar6, 54);
                    int hashCode9 = Long.hashCode(rVar6.T);
                    o1 m18 = rVar6.m();
                    y2.r c18 = y2.a.c(rVar6, w10);
                    x3.h.O.getClass();
                    x3.f fVar6 = x3.g.f9317b;
                    rVar6.f0();
                    if (rVar6.S) {
                        rVar6.l(fVar6);
                    } else {
                        rVar6.p0();
                    }
                    k2.s.D(a15, rVar6, x3.g.f9320f);
                    k2.s.D(m18, rVar6, x3.g.e);
                    k2.s.u(rVar6, Integer.valueOf(hashCode9), x3.g.f9321g);
                    k2.s.z(rVar6, x3.g.f9322h);
                    k2.s.D(c18, rVar6, x3.g.f9319d);
                    String str5 = hfVar.f1729b;
                    m4.z zVar2 = q8.f2058a;
                    w5.Q(str5, q8.j(40, q8.f2060c), 0L, null, 0, null, false, 0.0f, rVar6, 0, 252);
                    List J = z.c.J(hfVar.f1729b);
                    ArrayList b10 = hfVar.b();
                    ArrayList arrayList2 = new ArrayList(d8.p.T(b10, 10));
                    int size = b10.size();
                    int i25 = 0;
                    while (i25 < size) {
                        Object obj6 = b10.get(i25);
                        i25++;
                        c8.j jVar = (c8.j) obj6;
                        arrayList2.add(jVar.P + ": " + jVar.Q);
                    }
                    ArrayList v0 = d8.o.v0(J, arrayList2);
                    ArrayList arrayList3 = new ArrayList();
                    int size2 = v0.size();
                    int i26 = 0;
                    while (i26 < size2) {
                        Object obj7 = v0.get(i26);
                        i26++;
                        if (((String) obj7).length() > 0) {
                            arrayList3.add(obj7);
                        }
                    }
                    e9.z0(d8.o.n0(arrayList3, "\n", null, null, null, 62), u1.m(oVar3, 270), rVar6, 48);
                    String F18 = e9.F1("Any phone camera can read this, with no internet.", new Object[0], null, null, 28);
                    m4.z zVar3 = q8.f2058a;
                    w5.i(F18, null, q8.c(), 0, new t4.k(3), rVar6, 0, 10);
                    rVar6.q(true);
                } else {
                    rVar6.W();
                }
                return c8.a0.f1343a;
            case 7:
                File file = (File) this.Q;
                k2.r rVar7 = (k2.r) obj2;
                int intValue9 = ((Integer) obj3).intValue();
                s8.j.f("$this$PdfView", (q1) obj);
                if ((intValue9 & 17) != 16) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                if (rVar7.T(intValue9 & 1, z17)) {
                    String F19 = e9.F1("Share", new Object[0], null, null, 28);
                    boolean i27 = rVar7.i(file);
                    Object Q7 = rVar7.Q();
                    if (i27 || Q7 == k2.m.f5607a) {
                        Q7 = new a0.a(i17, file);
                        rVar7.m0(Q7);
                    }
                    w5.n("square.and.arrow.up", F19, 0L, 0.0f, 0L, false, 0.0f, null, (r8.a) Q7, rVar7, 6, 252);
                } else {
                    rVar7.W();
                }
                return c8.a0.f1343a;
            case 8:
                b9 b9Var = (b9) this.Q;
                k2.r rVar8 = (k2.r) obj2;
                int intValue10 = ((Integer) obj3).intValue();
                s8.j.f("$this$item", (l1.d) obj);
                if ((intValue10 & 17) != 16) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (rVar8.T(intValue10 & 1, z18)) {
                    String F110 = e9.F1("No matches", new Object[0], null, null, 28);
                    if (b9Var.a()) {
                        F12 = e9.F1("No line in this folder contains that.", new Object[0], null, null, 28);
                    } else {
                        F12 = e9.F1("Try searching inside files.", new Object[0], null, null, 28);
                    }
                    w5.j("magnifyingglass", F110, F12, null, null, rVar8, 6, 56);
                } else {
                    rVar8.W();
                }
                return c8.a0.f1343a;
            case j1.d.f4947d /* 9 */:
                r2 r2Var = (r2) this.Q;
                k2.r rVar9 = (k2.r) obj2;
                int intValue11 = ((Integer) obj3).intValue();
                s8.j.f("$this$DatePickerDialog", (j1.y) obj);
                if ((intValue11 & 17) != 16) {
                    z20 = true;
                }
                if (rVar9.T(intValue11 & 1, z20)) {
                    w5.G(s2.i.c(807082056, new a9.v(i18, r2Var), rVar9), rVar9, 6);
                } else {
                    rVar9.W();
                }
                return c8.a0.f1343a;
            case j1.d.f4948f /* 10 */:
                uj ujVar = (uj) this.Q;
                String str6 = ujVar.f2244b;
                k2.r rVar10 = (k2.r) obj2;
                int intValue12 = ((Integer) obj3).intValue();
                s8.j.f("$this$Card", (j1.y) obj);
                if ((intValue12 & 17) != 16) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                if (rVar10.T(1 & intValue12, z19)) {
                    if (zo.d()) {
                        F13 = e9.F1("Please update Hardtack", new Object[0], null, null, 28);
                    } else {
                        F13 = e9.F1("Hardtack {0} is out", new Object[]{str6}, null, null, 28);
                    }
                    w5.Q(F13, q8.j(25, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar10, 0, 252);
                    if (zo.d()) {
                        rVar10.c0(-564905325);
                        String str7 = ujVar.f2247f;
                        if (a9.n.h0(str7)) {
                            str7 = e9.F1("This version has a problem that version {0} fixes.", new Object[]{str6}, null, null, 28);
                        }
                        w5.R(str7, null, 0L, null, rVar10, 0, 14);
                    } else {
                        rVar10.c0(-564902304);
                        nn.h(ujVar, rVar10, 0);
                    }
                    rVar10.q(false);
                    String str8 = (String) zo.f2451d.getValue();
                    if (str8 == null) {
                        rVar10.c0(-332068263);
                    } else {
                        rVar10.c0(-332068262);
                        w5.R(str8, null, 0L, null, rVar10, 0, 14);
                    }
                    rVar10.q(false);
                    nn.x(0, rVar10);
                    if (((xo) zo.f2449b.getValue()) == xo.P) {
                        rVar10.c0(-564898361);
                        String F111 = e9.F1("Later", new Object[0], null, null, 28);
                        y2.r V = w5.V(y2.o.f9663a, "update-later");
                        Object Q8 = rVar10.Q();
                        if (Q8 == k2.m.f5607a) {
                            Q8 = new cn(i14);
                            rVar10.m0(Q8);
                        }
                        w5.y(F111, null, false, false, V, (r8.a) Q8, rVar10, 196608, 14);
                    } else {
                        rVar10.c0(-331904086);
                    }
                    rVar10.q(false);
                } else {
                    rVar10.W();
                }
                return c8.a0.f1343a;
            case 11:
                d1 d1Var = (d1) this.Q;
                y2.r rVar11 = (y2.r) obj;
                k2.r rVar12 = (k2.r) obj2;
                ((Integer) obj3).getClass();
                rVar12.c0(-1914520728);
                u4.c cVar = (u4.c) rVar12.k(e1.f9699h);
                Object Q9 = rVar12.Q();
                k2.f fVar7 = k2.m.f5607a;
                Object obj8 = Q9;
                if (Q9 == fVar7) {
                    j1 x10 = k2.s.x(new u4.l(0L));
                    rVar12.m0(x10);
                    obj8 = x10;
                }
                z0 z0Var = (z0) obj8;
                boolean i28 = rVar12.i(d1Var);
                Object Q10 = rVar12.Q();
                Object obj9 = Q10;
                if (i28 || Q10 == fVar7) {
                    zl zlVar = new zl(i12, d1Var, z0Var);
                    rVar12.m0(zlVar);
                    obj9 = zlVar;
                }
                r8.a aVar4 = (r8.a) obj9;
                boolean g10 = rVar12.g(cVar);
                Object Q11 = rVar12.Q();
                Object obj10 = Q11;
                if (g10 || Q11 == fVar7) {
                    d2.g1 g1Var = new d2.g1(cVar, z0Var, z21 ? 1 : 0);
                    rVar12.m0(g1Var);
                    obj10 = g1Var;
                }
                b1.p pVar = x0.f2796a;
                y2.r a16 = y2.a.a(rVar11, new com.oxprobabillity.hardtack.e(i13, aVar4, (r8.c) obj10));
                rVar12.q(false);
                return a16;
            case 12:
                v1 v1Var3 = (v1) this.Q;
                y2.r rVar13 = (y2.r) obj;
                k2.r rVar14 = (k2.r) obj2;
                ((Integer) obj3).getClass();
                rVar14.c0(1980580247);
                u4.c cVar2 = (u4.c) rVar14.k(e1.f9699h);
                Object Q12 = rVar14.Q();
                k2.f fVar8 = k2.m.f5607a;
                Object obj11 = Q12;
                if (Q12 == fVar8) {
                    j1 x11 = k2.s.x(new u4.l(0L));
                    rVar14.m0(x11);
                    obj11 = x11;
                }
                z0 z0Var2 = (z0) obj11;
                boolean i29 = rVar14.i(v1Var3);
                Object Q13 = rVar14.Q();
                Object obj12 = Q13;
                if (i29 || Q13 == fVar8) {
                    zl zlVar2 = new zl(9, v1Var3, z0Var2);
                    rVar14.m0(zlVar2);
                    obj12 = zlVar2;
                }
                r8.a aVar5 = (r8.a) obj12;
                boolean g11 = rVar14.g(cVar2);
                Object Q14 = rVar14.Q();
                Object obj13 = Q14;
                if (g11 || Q14 == fVar8) {
                    d2.g1 g1Var2 = new d2.g1(cVar2, z0Var2, i16);
                    rVar14.m0(g1Var2);
                    obj13 = g1Var2;
                }
                b1.p pVar2 = x0.f2796a;
                y2.r a17 = y2.a.a(rVar13, new com.oxprobabillity.hardtack.e(i13, aVar5, (r8.c) obj13));
                rVar14.q(false);
                return a17;
            case 13:
                ((k1) this.Q).g((Throwable) obj);
                return c8.a0.f1343a;
            case 14:
                m6 m6Var = (m6) this.Q;
                v3.p0 p0Var = (v3.p0) obj;
                v3.c1 e10 = ((m0) obj2).e(((u4.a) obj3).f8670a);
                if (u4.f.b(Float.NaN, Float.NaN)) {
                    if (m6Var.f4299a0 == f1.n1.P) {
                        P = e10.P / 2;
                    } else {
                        P = e10.Q / 2;
                    }
                } else {
                    P = p0Var.P(Float.NaN);
                }
                return p0Var.x0(e10.P, e10.Q, c0.H(new c8.j(h2.k6.f4247f, Integer.valueOf(P))), new c2.q(e10, i15));
            case j1.d.f4950h /* 15 */:
                l9.c cVar3 = (l9.c) this.Q;
                l9.c.f6252h.set(cVar3, null);
                cVar3.f(null);
                return c8.a0.f1343a;
            case 16:
                ((l9.h) this.Q).b();
                return c8.a0.f1343a;
            case 17:
                return d(obj, obj2, obj3);
            default:
                u4.a aVar6 = (u4.a) obj3;
                long j12 = ((g1) this.Q).f8318f;
                long j13 = aVar6.f8670a;
                int j14 = u4.a.j(j13);
                long j15 = aVar6.f8670a;
                v3.c1 e11 = ((m0) obj2).e(u4.a.a(j13, f2.e.l((int) (j12 >> 32), j14, u4.a.h(j15)), 0, f2.e.l((int) (j12 & 4294967295L), u4.a.i(j15), u4.a.g(j15)), 0, 10));
                return ((v3.p0) obj).x0(e11.P, e11.Q, d8.w.P, new c2.q(e11, i14));
        }
    }

    public /* synthetic */ k(l9.c cVar, l9.b bVar) {
        this.P = 15;
        this.Q = cVar;
    }
}
