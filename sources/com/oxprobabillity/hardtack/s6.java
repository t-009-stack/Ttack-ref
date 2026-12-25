package com.oxprobabillity.hardtack;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class s6 implements r8.f {
    public final /* synthetic */ int P;

    public /* synthetic */ s6(int i10) {
        this.P = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v3, types: [h8.c, java.lang.String, java.lang.Number] */
    private final Object d(Object obj, Object obj2, Object obj3) {
        boolean z3;
        Object obj4;
        Throwable th;
        boolean z10;
        y6 y6Var;
        long j7;
        String str;
        long j9;
        String str2;
        Throwable th2;
        x3.e eVar;
        String F1;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        Double valueOf = Double.valueOf(0.4d);
        Double valueOf2 = Double.valueOf(0.8d);
        Double valueOf3 = Double.valueOf(9.0d);
        Double valueOf4 = Double.valueOf(1.0d);
        s8.j.f("$this$ToolPage", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            Object Q = rVar.Q();
            Object obj5 = k2.m.f5607a;
            if (Q == obj5) {
                y6 y6Var2 = new y6(e9.F1("Distress whistle", new Object[0], null, null, 28), e9.F1("Three blasts, pause. Understood everywhere.", new Object[0], null, null, 28), 3100.0d, 90.0d, z.c.K(valueOf2, valueOf, valueOf2, valueOf, valueOf2, Double.valueOf(3.0d)));
                obj4 = obj5;
                th = 0;
                y6 y6Var3 = new y6(e9.F1("Mountain signal", new Object[0], null, null, 28), e9.F1("Six a minute, wait a minute, repeat. Used in the Alps.", new Object[0], null, null, 28), 3100.0d, 90.0d, z.c.K(valueOf4, valueOf3, valueOf4, valueOf3, valueOf4, valueOf3, valueOf4, valueOf3, valueOf4, valueOf3, valueOf4, Double.valueOf(69.0d)));
                String F12 = e9.F1("Siren", new Object[0], null, null, 28);
                String F13 = e9.F1("Constant sweep. Wakes people up.", new Object[0], null, null, 28);
                d8.v vVar = d8.v.P;
                Q = z.c.K(y6Var2, y6Var3, new y6(F12, F13, 1400.0d, 700.0d, vVar), new y6(e9.F1("Steady tone", new Object[0], null, null, 28), e9.F1("Easiest to walk towards.", new Object[0], null, null, 28), 2800.0d, 0.0d, vVar));
                rVar.m0(Q);
            } else {
                obj4 = obj5;
                th = 0;
            }
            List list = (List) Q;
            Object Q2 = rVar.Q();
            if (Q2 == obj4) {
                Q2 = new k2.g1(-1);
                rVar.m0(Q2);
            }
            k2.g1 g1Var = (k2.g1) Q2;
            Integer valueOf5 = Integer.valueOf(g1Var.h());
            boolean i10 = rVar.i(list);
            Object Q3 = rVar.Q();
            if (i10 || Q3 == obj4) {
                Q3 = new x6(list, g1Var, th);
                rVar.m0(Q3);
            }
            k2.s.h(valueOf5, rVar, (r8.e) Q3);
            String F14 = e9.F1("Turn the volume all the way up. A real whistle is louder and needs no battery, so pack one.", new Object[0], th, th, 28);
            y2.o oVar = y2.o.f9663a;
            y2.r D = j1.d.D(oVar, 0.0f, 0.0f, 0.0f, 8, 7);
            m4.z zVar = q8.f2058a;
            Object obj6 = obj4;
            int i11 = 0;
            boolean z11 = true;
            Throwable th3 = th;
            w5.i(F14, D, q8.c(), 0, null, rVar, 48, 24);
            Iterator it = list.iterator();
            int i12 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i13 = i12 + 1;
                if (i12 >= 0) {
                    y6 y6Var4 = (y6) next;
                    if (g1Var.h() == i12) {
                        z10 = z11;
                    } else {
                        z10 = i11;
                    }
                    j1.d0 d0Var = j1.u1.f5062a;
                    boolean h6 = rVar.h(z10) | rVar.e(i12);
                    Object Q4 = rVar.Q();
                    if (h6 || Q4 == obj6) {
                        Q4 = new i4(z10, i12, g1Var);
                        rVar.m0(Q4);
                    }
                    r8.a aVar = (r8.a) Q4;
                    boolean z12 = z10;
                    k2.r rVar2 = rVar;
                    Object obj7 = obj6;
                    float f10 = 16;
                    y2.r z13 = j1.d.z(w5.S(w5.X(d0Var, false, null, null, null, aVar, rVar2, 15), pn.b().f1924b, jf.f1826b), f10);
                    j1.p1 a10 = j1.n1.a(j1.j.g(f10), y2.c.Z, rVar2, 54);
                    int hashCode = Long.hashCode(rVar2.T);
                    k2.o1 m10 = rVar2.m();
                    y2.r c10 = y2.a.c(rVar2, z13);
                    x3.h.O.getClass();
                    x3.f fVar = x3.g.f9317b;
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar);
                    } else {
                        rVar2.p0();
                    }
                    x3.e eVar2 = x3.g.f9320f;
                    k2.s.D(a10, rVar2, eVar2);
                    x3.e eVar3 = x3.g.e;
                    k2.s.D(m10, rVar2, eVar3);
                    Integer valueOf6 = Integer.valueOf(hashCode);
                    x3.e eVar4 = x3.g.f9321g;
                    k2.s.u(rVar2, valueOf6, eVar4);
                    x3.d dVar = x3.g.f9322h;
                    k2.s.z(rVar2, dVar);
                    x3.e eVar5 = x3.g.f9319d;
                    k2.s.D(c10, rVar2, eVar5);
                    y2.r m11 = j1.u1.m(oVar, 56);
                    if (z12) {
                        y6Var = y6Var4;
                        j7 = pn.b().f1931j;
                    } else {
                        y6Var = y6Var4;
                        j7 = pn.b().f1928g;
                    }
                    y2.r f11 = d1.n.f(m11, j7, r1.e.f7867a);
                    v3.n0 d10 = j1.q.d(y2.c.T, i11);
                    int hashCode2 = Long.hashCode(rVar2.T);
                    k2.o1 m12 = rVar2.m();
                    y2.r c11 = y2.a.c(rVar2, f11);
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(d10, rVar2, eVar2);
                    k2.s.D(m12, rVar2, eVar3);
                    a1.a.q(hashCode2, rVar2, eVar4, rVar2, dVar);
                    k2.s.D(c11, rVar2, eVar5);
                    if (z12) {
                        str = "stop.fill";
                    } else {
                        str = "play.fill";
                    }
                    mh b10 = pn.b();
                    if (z12) {
                        j9 = b10.f1932k;
                    } else {
                        j9 = b10.f1929h;
                    }
                    float f12 = 28;
                    Iterator it2 = it;
                    if (z12) {
                        str2 = str;
                        Object[] objArr = new Object[i11];
                        th2 = null;
                        F1 = e9.F1("Stop", objArr, null, null, 28);
                        eVar = eVar3;
                    } else {
                        str2 = str;
                        th2 = null;
                        eVar = eVar3;
                        F1 = e9.F1("Play", new Object[0], null, null, 28);
                    }
                    Throwable th4 = th2;
                    String str3 = str2;
                    k2.g1 g1Var2 = g1Var;
                    long j10 = j9;
                    x3.e eVar6 = eVar;
                    w5.J(str3, j10, f12, null, F1, rVar2, 384, 8);
                    rVar2.q(true);
                    if (1.0f <= 0.0d) {
                        k1.a.a("invalid weight; must be greater than zero");
                    }
                    j1.b1 b1Var = new j1.b1(1.0f, true);
                    j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar2, 0);
                    int hashCode3 = Long.hashCode(rVar2.T);
                    k2.o1 m13 = rVar2.m();
                    y2.r c12 = y2.a.c(rVar2, b1Var);
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(a11, rVar2, eVar2);
                    k2.s.D(m13, rVar2, eVar6);
                    a1.a.q(hashCode3, rVar2, eVar4, rVar2, dVar);
                    k2.s.D(c12, rVar2, eVar5);
                    y6 y6Var5 = y6Var;
                    w5.Q(y6Var5.f2391a, q8.j(23, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar2, 0, 252);
                    rVar = rVar2;
                    w5.i(y6Var5.f2392b, null, null, 0, null, rVar, 0, 30);
                    z11 = true;
                    rVar.q(true);
                    rVar.q(true);
                    it = it2;
                    g1Var = g1Var2;
                    i12 = i13;
                    i11 = 0;
                    obj6 = obj7;
                    th3 = th4;
                } else {
                    Throwable th5 = th3;
                    z.c.P();
                    throw th5;
                }
            }
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        boolean z3;
        x3.f fVar;
        k2.z0 z0Var;
        k2.z0 z0Var2;
        boolean z10;
        k2.f1 f1Var;
        boolean z11;
        char c10;
        Object obj4;
        boolean z12;
        String F1;
        long j7;
        long j9;
        long j10;
        boolean z13;
        boolean z14;
        x3.d dVar;
        x3.f fVar2;
        char c11;
        String F12;
        k2.z0 z0Var3;
        String upperCase;
        long j11;
        k2.z0 z0Var4;
        i4.p0 U;
        long j12;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$ToolPage", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean T = rVar.T(intValue & 1, z3);
        c8.a0 a0Var = c8.a0.f1343a;
        if (T) {
            Object Q = rVar.Q();
            k2.f fVar3 = k2.m.f5607a;
            if (Q == fVar3) {
                Q = k2.s.x("SOS");
                rVar.m0(Q);
            }
            k2.z0 z0Var5 = (k2.z0) Q;
            Object Q2 = rVar.Q();
            if (Q2 == fVar3) {
                Q2 = k2.s.x(Boolean.TRUE);
                rVar.m0(Q2);
            }
            k2.z0 z0Var6 = (k2.z0) Q2;
            Object Q3 = rVar.Q();
            if (Q3 == fVar3) {
                Q3 = k2.s.x(Boolean.TRUE);
                rVar.m0(Q3);
            }
            k2.z0 z0Var7 = (k2.z0) Q3;
            Object Q4 = rVar.Q();
            if (Q4 == fVar3) {
                Q4 = new k2.f1(8.0f);
                rVar.m0(Q4);
            }
            k2.f1 f1Var2 = (k2.f1) Q4;
            Object Q5 = rVar.Q();
            if (Q5 == fVar3) {
                Q5 = k2.s.x(BuildConfig.FLAVOR);
                rVar.m0(Q5);
            }
            k2.z0 z0Var8 = (k2.z0) Q5;
            Object Q6 = rVar.Q();
            if (Q6 == fVar3) {
                Q6 = k2.s.x(Boolean.FALSE);
                rVar.m0(Q6);
            }
            k2.z0 z0Var9 = (k2.z0) Q6;
            Object Q7 = rVar.Q();
            if (Q7 == fVar3) {
                Q7 = new k2.h1(0L);
                rVar.m0(Q7);
            }
            k2.h1 h1Var = (k2.h1) Q7;
            eo eoVar = eo.f1601a;
            boolean b10 = s8.j.b(eo.b(), "morse");
            boolean i10 = rVar.i(eoVar);
            Object Q8 = rVar.Q();
            if (i10 || Q8 == fVar3) {
                Q8 = new a8.c1(0, eoVar, eo.class, "stop", "stop()V", 0, 0, 4);
                rVar.m0(Q8);
            }
            w5.v(null, (r8.a) ((s8.h) Q8), null, rVar, 0, 5);
            w5.o(0, 0, rVar, b10);
            j1.d0 d0Var = j1.u1.f5062a;
            long j13 = pn.b().f1924b;
            float f10 = jf.f1826b;
            y2.r z15 = j1.d.z(w5.S(d0Var, j13, f10), 16);
            v3.n0 d10 = j1.q.d(y2.c.P, false);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c12 = y2.a.c(rVar, z15);
            x3.h.O.getClass();
            x3.f fVar4 = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar4);
            } else {
                rVar.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(d10, rVar, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar, valueOf, eVar3);
            x3.d dVar2 = x3.g.f9322h;
            k2.s.z(rVar, dVar2);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c12, rVar, eVar4);
            String str = (String) z0Var5.getValue();
            String F13 = e9.F1("Message", new Object[0], null, null, 28);
            m4.z zVar = q8.f2058a;
            i4.p0 i11 = q8.i(21.0d, m4.z.T);
            boolean h6 = rVar.h(b10);
            Object Q9 = rVar.Q();
            if (h6 || Q9 == fVar3) {
                Q9 = new c.d(b10, z0Var5, 2);
                rVar.m0(Q9);
            }
            w5.k(str, F13, d0Var, i11, false, 0, 0, 0, 0, null, (r8.c) Q9, rVar, 384, 0, 1008);
            rVar.q(true);
            d2.f1.c(null, s2.i.c(-95421437, new u3(z0Var5, 1), rVar), rVar, 48, 1);
            j1.p1 a10 = j1.n1.a(j1.j.g(12), y2.c.Y, rVar, 6);
            int hashCode2 = Long.hashCode(rVar.T);
            k2.o1 m11 = rVar.m();
            y2.o oVar = y2.o.f9663a;
            y2.r c13 = y2.a.c(rVar, oVar);
            rVar.f0();
            if (rVar.S) {
                fVar = fVar4;
                rVar.l(fVar);
            } else {
                fVar = fVar4;
                rVar.p0();
            }
            k2.s.D(a10, rVar, eVar);
            k2.s.D(m11, rVar, eVar2);
            a1.a.q(hashCode2, rVar, eVar3, rVar, dVar2);
            k2.s.D(c13, rVar, eVar4);
            String F14 = e9.F1("Light", new Object[0], null, null, 28);
            boolean booleanValue = ((Boolean) z0Var6.getValue()).booleanValue();
            boolean h10 = rVar.h(b10);
            Object Q10 = rVar.Q();
            if (!h10 && Q10 != fVar3) {
                z0Var = z0Var6;
            } else {
                z0Var = z0Var6;
                Q10 = new v6(0, z0Var, b10);
                rVar.m0(Q10);
            }
            k2.z0 z0Var10 = z0Var;
            w5.g(F14, "flashlight.on.fill", booleanValue, null, (r8.a) Q10, rVar, 48, 8);
            String F15 = e9.F1("Sound", new Object[0], null, null, 28);
            boolean booleanValue2 = ((Boolean) z0Var7.getValue()).booleanValue();
            boolean h11 = rVar.h(b10);
            Object Q11 = rVar.Q();
            if (!h11 && Q11 != fVar3) {
                z0Var2 = z0Var7;
                z10 = true;
            } else {
                z0Var2 = z0Var7;
                z10 = true;
                Q11 = new v6(1, z0Var2, b10);
                rVar.m0(Q11);
            }
            k2.z0 z0Var11 = z0Var2;
            w5.g(F15, "speaker.wave.2.fill", booleanValue2, null, (r8.a) Q11, rVar, 48, 8);
            rVar.q(z10);
            j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar, 0);
            int hashCode3 = Long.hashCode(rVar.T);
            k2.o1 m12 = rVar.m();
            y2.r c14 = y2.a.c(rVar, oVar);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a11, rVar, eVar);
            k2.s.D(m12, rVar, eVar2);
            a1.a.q(hashCode3, rVar, eVar3, rVar, dVar2);
            k2.s.D(c14, rVar, eVar4);
            w5.i(e9.F1("{0} words a minute", new Object[]{Integer.valueOf((int) f1Var2.h())}, null, null, 28), null, null, 0, null, rVar, 0, 30);
            float h12 = f1Var2.h();
            x8.a aVar = new x8.a(4.0f, 20.0f);
            String F16 = e9.F1("{0} words a minute", new Object[]{Integer.valueOf((int) f1Var2.h())}, null, null, 28);
            Object Q12 = rVar.Q();
            if (Q12 == fVar3) {
                f1Var = f1Var2;
                z11 = true;
                Q12 = new u6(f1Var, 1);
                rVar.m0(Q12);
            } else {
                f1Var = f1Var2;
                z11 = true;
            }
            k2.f1 f1Var3 = f1Var;
            w5.p(h12, aVar, F16, null, 15, false, (r8.c) Q12, rVar, 1597440, 40);
            rVar.q(z11);
            if (b10) {
                z12 = false;
                c10 = 28;
                obj4 = null;
                F1 = e9.F1("Stop", new Object[0], null, null, 28);
            } else {
                c10 = 28;
                obj4 = null;
                z12 = false;
                F1 = e9.F1("Send, repeat", new Object[0], null, null, 28);
            }
            mh b11 = pn.b();
            if (b10) {
                j7 = b11.f1931j;
            } else {
                j7 = b11.f1928g;
            }
            mh b12 = pn.b();
            if (b10) {
                j9 = b12.f1932k;
            } else {
                j9 = b12.f1929h;
            }
            Object obj5 = pf.f2041a;
            if (pf.a((String) z0Var5.getValue()).length() > 0 && (((Boolean) z0Var10.getValue()).booleanValue() || ((Boolean) z0Var11.getValue()).booleanValue())) {
                j10 = j7;
                z13 = true;
            } else {
                j10 = j7;
                z13 = z12;
            }
            boolean h13 = rVar.h(b10);
            Object Q13 = rVar.Q();
            if (h13 || Q13 == fVar3) {
                z14 = z12;
                dVar = dVar2;
                fVar2 = fVar;
                c11 = 6;
                w6 w6Var = new w6(b10, z0Var5, f1Var3, z0Var11, z0Var10);
                rVar.m0(w6Var);
                Q13 = w6Var;
            } else {
                z14 = z12;
                dVar = dVar2;
                fVar2 = fVar;
                c11 = 6;
            }
            x3.d dVar3 = dVar;
            int i12 = z14;
            x3.f fVar5 = fVar2;
            w5.d(F1, null, j10, j9, false, z13, false, null, null, (r8.a) Q13, rVar, 0, 466);
            String F17 = e9.F1("Read it", new Object[i12], null, null, 28);
            if (((String) z0Var8.getValue()).length() == 0) {
                F12 = null;
            } else {
                F12 = e9.F1("Clear", new Object[i12], null, null, 28);
            }
            Object Q14 = rVar.Q();
            if (Q14 == fVar3) {
                z0Var3 = z0Var8;
                Q14 = new t6(z0Var3, 3);
                rVar.m0(Q14);
            } else {
                z0Var3 = z0Var8;
            }
            w5.B(F17, F12, null, (r8.a) Q14, rVar, 3072, 4);
            w5.i(e9.F1("Tap along with the light you see: short for a dot, long for a dash.", new Object[i12], null, null, 28), null, null, 0, null, rVar, 0, 30);
            if (((String) z0Var3.getValue()).length() == 0) {
                upperCase = " ";
            } else {
                String str2 = (String) z0Var3.getValue();
                s8.j.f("code", str2);
                char[] cArr = new char[1];
                cArr[i12] = '/';
                upperCase = d8.o.n0(a9.n.q0(str2, cArr, 6), " ", null, null, new vc(16), 30).toUpperCase(Locale.ROOT);
                s8.j.e("toUpperCase(...)", upperCase);
            }
            k2.z0 z0Var12 = z0Var3;
            w5.Q(upperCase, q8.j(34, q8.f2060c), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
            y2.r f11 = j1.u1.f(d0Var, 120);
            if (((Boolean) z0Var9.getValue()).booleanValue()) {
                j11 = pn.b().f1928g;
            } else {
                j11 = pn.b().f1924b;
            }
            y2.r S = w5.S(f11, j11, f10);
            Object Q15 = rVar.Q();
            if (Q15 == fVar3) {
                z0Var4 = z0Var9;
                Q15 = new a7(z0Var4, h1Var, z0Var12);
                rVar.m0(Q15);
            } else {
                z0Var4 = z0Var9;
            }
            y2.r b13 = r3.h0.b(S, a0Var, (PointerInputEventHandler) Q15);
            Object Q16 = rVar.Q();
            if (Q16 == fVar3) {
                Q16 = new s4(13);
                rVar.m0(Q16);
            }
            y2.r b14 = f4.p.b(b13, i12, (r8.c) Q16);
            v3.n0 d11 = j1.q.d(y2.c.T, i12);
            int hashCode4 = Long.hashCode(rVar.T);
            k2.o1 m13 = rVar.m();
            y2.r c15 = y2.a.c(rVar, b14);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar5);
            } else {
                rVar.p0();
            }
            k2.s.D(d11, rVar, eVar);
            k2.s.D(m13, rVar, eVar2);
            a1.a.q(hashCode4, rVar, eVar3, rVar, dVar3);
            k2.s.D(c15, rVar, eVar4);
            String str3 = (String) z0Var12.getValue();
            if (str3.length() == 0) {
                str3 = e9.F1("Tap here", new Object[i12], null, null, 28);
            }
            if (((String) z0Var12.getValue()).length() == 0) {
                U = q8.b(18, i12);
            } else {
                U = w5.U(q8.b(18, i12));
            }
            i4.p0 p0Var = U;
            if (((Boolean) z0Var4.getValue()).booleanValue()) {
                j12 = pn.b().f1929h;
            } else {
                j12 = pn.b().f1927f;
            }
            w5.Q(str3, p0Var, j12, null, 3, new t4.k(3), false, 0.0f, rVar, 24576, 200);
            rVar.q(true);
            return a0Var;
        }
        rVar.W();
        return a0Var;
    }

    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    private final Object h(Object obj, Object obj2, Object obj3) {
        boolean z3;
        int i10;
        k2.f fVar;
        ?? r15;
        k2.r rVar;
        double d10;
        String str;
        String F1;
        x8.a aVar;
        int i11;
        int i12;
        k2.r rVar2 = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$ToolPage", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(intValue & 1, z3)) {
            Object Q = rVar2.Q();
            k2.f fVar2 = k2.m.f5607a;
            if (Q == fVar2) {
                Q = new k2.g1(1);
                rVar2.m0(Q);
            }
            k2.g1 g1Var = (k2.g1) Q;
            List list = dn.f1580a;
            Object[] objArr = new Object[0];
            Object Q2 = rVar2.Q();
            if (Q2 == fVar2) {
                Q2 = new cn(0);
                rVar2.m0(Q2);
            }
            k2.h1 h1Var = (k2.h1) v2.m.c(objArr, (r8.a) Q2, rVar2, 48);
            List K = z.c.K(e9.F1("Boil", new Object[0], "method", null, 24), e9.F1("Bleach", new Object[0], "method", null, 24), e9.F1("Sunlight", new Object[0], "method", null, 24));
            int h6 = g1Var.h();
            Object Q3 = rVar2.Q();
            int i13 = 2;
            if (Q3 == fVar2) {
                Q3 = new h6(g1Var, 2);
                rVar2.m0(Q3);
            }
            w5.C(K, h6, null, null, (r8.c) Q3, rVar2, 24576, 12);
            int h10 = g1Var.h();
            if (h10 != 0) {
                if (h10 != 1) {
                    rVar2.c0(-858461181);
                    i10 = 28;
                    w5.c(e9.F1("6 hours", new Object[0], null, null, 28), null, e9.F1("in full sun, clear plastic bottle", new Object[0], null, null, 28), 0L, null, rVar2, 0, 26);
                    fVar = fVar2;
                    r15 = 0;
                    w5.Q(e9.F1("Two full days if it's cloudy. Use clear PET bottles of 2 liters (half a gallon) or less, lying flat. The water must be clear enough to read print through the bottle. Doesn't work in constant rain.", new Object[0], null, null, 28), null, 0L, null, 0, null, false, 0.0f, rVar2, 0, 254);
                    rVar = rVar2;
                    rVar.q(false);
                } else {
                    fVar = fVar2;
                    r15 = 0;
                    rVar2.c0(-860152324);
                    List list2 = jb.f1817a;
                    List K2 = z.c.K(new c8.j(jb.m("1"), Double.valueOf(10.0d)), new c8.j(jb.m(e9.q1(2.5d, 1)), Double.valueOf(4.0d)), new c8.j(e9.F1("5 to 6%", new Object[0], null, null, 28), Double.valueOf(2.0d)), new c8.j(jb.m(e9.q1(8.25d, 2)), Double.valueOf(1.6d)));
                    uk.f2252a.getClass();
                    boolean b10 = s8.j.b(uk.k(), "metric");
                    Object Q4 = rVar2.Q();
                    if (Q4 == fVar) {
                        if (b10) {
                            i12 = 4;
                        } else {
                            i12 = 1;
                        }
                        k2.g1 g1Var2 = new k2.g1(i12);
                        rVar2.m0(g1Var2);
                        Q4 = g1Var2;
                    }
                    k2.g1 g1Var3 = (k2.g1) Q4;
                    Object Q5 = rVar2.Q();
                    if (Q5 == fVar) {
                        Q5 = new k2.g1(2);
                        rVar2.m0(Q5);
                    }
                    k2.g1 g1Var4 = (k2.g1) Q5;
                    Object Q6 = rVar2.Q();
                    if (Q6 == fVar) {
                        Q6 = k2.s.x(Boolean.FALSE);
                        rVar2.m0(Q6);
                    }
                    k2.z0 z0Var = (k2.z0) Q6;
                    double h11 = g1Var3.h();
                    if (b10) {
                        d10 = 1.0d;
                    } else {
                        d10 = 3.785d;
                    }
                    double doubleValue = ((Number) ((c8.j) K2.get(g1Var4.h())).Q).doubleValue() * h11 * d10;
                    if (!((Boolean) z0Var.getValue()).booleanValue()) {
                        i13 = 1;
                    }
                    double d11 = doubleValue * i13;
                    double d12 = d11 - 1.0E-9d;
                    String valueOf = String.valueOf((int) Math.ceil(d12));
                    String F12 = e9.F1("drops", new Object[0], null, Integer.valueOf((int) Math.ceil(d12)), 20);
                    String F13 = e9.F1("of plain, unscented household bleach", new Object[0], null, null, 28);
                    if (d11 >= 40.0d) {
                        str = a1.a.m("\n", e9.F1("or {0} ml", new Object[]{e9.q1(0.05d * d11, 1)}, null, null, 28));
                    } else {
                        str = BuildConfig.FLAVOR;
                    }
                    w5.c(valueOf, F12, e2.a.i(F13, str), 0L, null, rVar2, 0, 24);
                    j1.x a10 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar2, 0);
                    int hashCode = Long.hashCode(rVar2.T);
                    k2.o1 m10 = rVar2.m();
                    y2.o oVar = y2.o.f9663a;
                    y2.r c10 = y2.a.c(rVar2, oVar);
                    x3.h.O.getClass();
                    x3.f fVar3 = x3.g.f9317b;
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar3);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(a10, rVar2, x3.g.f9320f);
                    k2.s.D(m10, rVar2, x3.g.e);
                    k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
                    k2.s.z(rVar2, x3.g.f9322h);
                    k2.s.D(c10, rVar2, x3.g.f9319d);
                    if (b10) {
                        if (g1Var3.h() == 1) {
                            F1 = e9.F1("1 liter of water", new Object[0], null, null, 28);
                        } else {
                            F1 = e9.F1("{0} liters of water", new Object[]{Integer.valueOf(g1Var3.h())}, null, null, 28);
                        }
                    } else if (g1Var3.h() == 1) {
                        F1 = e9.F1("1 gallon of water", new Object[0], null, null, 28);
                    } else {
                        F1 = e9.F1("{0} gallons of water", new Object[]{Integer.valueOf(g1Var3.h())}, null, null, 28);
                    }
                    i10 = 28;
                    w5.Q(F1, null, 0L, null, 0, null, false, 0.0f, rVar2, 0, 254);
                    float h12 = g1Var3.h();
                    if (b10) {
                        aVar = new x8.a(1.0f, 40.0f);
                    } else {
                        aVar = new x8.a(1.0f, 10.0f);
                    }
                    x8.a aVar2 = aVar;
                    String F14 = e9.F1("Amount of water", new Object[0], null, null, 28);
                    if (b10) {
                        i11 = 38;
                    } else {
                        i11 = 8;
                    }
                    Object Q7 = rVar2.Q();
                    if (Q7 == fVar) {
                        Q7 = new h6(g1Var3, 3);
                        rVar2.m0(Q7);
                    }
                    w5.p(h12, aVar2, F14, null, i11, false, (r8.c) Q7, rVar2, 1572864, 40);
                    rVar2.q(true);
                    String F15 = e9.F1("Strength on the label", new Object[0], null, null, 28);
                    y2.r D = j1.d.D(oVar, 0.0f, 0.0f, 0.0f, 0, 7);
                    m4.z zVar = q8.f2058a;
                    w5.i(F15, D, q8.e(), 0, null, rVar2, 48, 24);
                    ArrayList arrayList = new ArrayList(d8.p.T(K2, 10));
                    Iterator it = K2.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) ((c8.j) it.next()).P);
                    }
                    int h13 = g1Var4.h();
                    Object Q8 = rVar2.Q();
                    if (Q8 == fVar) {
                        Q8 = new h6(g1Var4, 4);
                        rVar2.m0(Q8);
                    }
                    w5.C(arrayList, h13, null, null, (r8.c) Q8, rVar2, 24576, 12);
                    String F16 = e9.F1("Cloudy, colored or very cold", new Object[0], null, null, 28);
                    boolean booleanValue = ((Boolean) z0Var.getValue()).booleanValue();
                    Object Q9 = rVar2.Q();
                    if (Q9 == fVar) {
                        Q9 = new x(z0Var, 21);
                        rVar2.m0(Q9);
                    }
                    w5.N(F16, booleanValue, null, (r8.c) Q9, rVar2, 3072);
                    w5.Q(e9.F1("1. Filter through a clean cloth and let it settle.\n2. Add the bleach, stir.\n3. Wait 30 minutes. It should smell slightly of chlorine.\n4. No smell? Add the same amount once more and wait 15 minutes. Still nothing: throw it away.", new Object[0], null, null, 28), null, 0L, null, 0, null, false, 0.0f, rVar2, 0, 254);
                    x5.K(h1Var, new c8.j[]{new c8.j(1800, e9.F1("Start 30 minutes", new Object[0], null, null, 28))}, rVar2);
                    String F17 = e9.F1("Never use scented, color-safe or thick bleach, or bleach with added cleaners.", new Object[0], null, null, 28);
                    m4.z zVar2 = q8.f2058a;
                    w5.Q(F17, q8.g(), pn.b().f1931j, null, 0, null, false, 0.0f, rVar2, 0, 248);
                    rVar = rVar2;
                    rVar.q(false);
                }
            } else {
                i10 = 28;
                fVar = fVar2;
                r15 = 0;
                rVar2.c0(-860538987);
                w5.c(e9.F1("1 min", new Object[0], null, null, 28), null, e9.F1("at a full rolling boil", new Object[0], null, null, 28), 0L, null, rVar2, 0, 26);
                w5.Q(e9.F1("3 minutes above 2,000 m (6,500 ft). Let it cool by itself, covered.", new Object[0], null, null, 28), null, 0L, null, 0, null, false, 0.0f, rVar2, 0, 254);
                rVar = rVar2;
                String F18 = e9.F1("Boiling kills germs. It's the safest method when you have fuel.", new Object[0], null, null, 28);
                m4.z zVar3 = q8.f2058a;
                w5.i(F18, null, q8.c(), 0, null, rVar, 0, 26);
                x5.K(h1Var, new c8.j[]{new c8.j(60, e9.F1("Start 1 minute", new Object[0], null, null, 28)), new c8.j(180, e9.F1("Start 3 minutes", new Object[0], null, null, 28))}, rVar);
                rVar.q(false);
            }
            w5.e(null, 0L, 8, x5.N, rVar, 3456, 3);
            String F19 = e9.F1("Water near me", new Object[0], r15, r15, i10);
            Object Q10 = rVar.Q();
            if (Q10 == fVar) {
                Q10 = new i3(16);
                rVar.m0(Q10);
            }
            w5.y(F19, "map.fill", false, false, null, (r8.a) Q10, rVar, 196656, 28);
        } else {
            rVar2.W();
        }
        return c8.a0.f1343a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        boolean z3;
        long j7;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$Card", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            c8.j jVar = new c8.j(e9.F1("After", new Object[0], null, null, 28), e9.F1("Radiation", new Object[0], null, null, 28));
            String F1 = e9.F1("1 hour", new Object[0], null, null, 28);
            List list = jb.f1817a;
            int i10 = 0;
            for (c8.j jVar2 : z.c.K(jVar, new c8.j(F1, jb.m("100")), new c8.j(e9.F1("7 hours", new Object[0], null, null, 28), jb.m("10")), new c8.j(e9.F1("2 days", new Object[0], null, null, 28), jb.m("1")), new c8.j(e9.F1("2 weeks", new Object[0], null, null, 28), jb.m(e9.q1(0.1d, 1))))) {
                int i11 = i10 + 1;
                j1.p1 a10 = j1.n1.a(j1.j.f5011a, y2.c.Y, rVar, 0);
                int hashCode = Long.hashCode(rVar.T);
                k2.o1 m10 = rVar.m();
                y2.o oVar = y2.o.f9663a;
                y2.r c10 = y2.a.c(rVar, oVar);
                x3.h.O.getClass();
                x3.f fVar = x3.g.f9317b;
                rVar.f0();
                if (rVar.S) {
                    rVar.l(fVar);
                } else {
                    rVar.p0();
                }
                k2.s.D(a10, rVar, x3.g.f9320f);
                k2.s.D(m10, rVar, x3.g.e);
                k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
                k2.s.z(rVar, x3.g.f9322h);
                k2.s.D(c10, rVar, x3.g.f9319d);
                Object obj4 = jVar2.P;
                Object obj5 = jVar2.Q;
                String str = (String) obj4;
                mh b10 = pn.b();
                if (i10 == 0) {
                    j7 = b10.f1927f;
                } else {
                    j7 = b10.e;
                }
                w5.Q(str, null, j7, j1.u1.q(oVar, 120), 0, null, false, 0.0f, rVar, 3072, 242);
                if (i10 == 0) {
                    rVar.c0(-2122855697);
                    m4.z zVar = q8.f2058a;
                    w5.i((String) obj5, null, q8.c(), 0, null, rVar, 0, 26);
                } else {
                    rVar.c0(-2122854581);
                    w5.Q((String) obj5, q8.b(16, false), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
                }
                rVar.q(false);
                rVar.q(true);
                i10 = i11;
            }
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.String, java.lang.Number] */
    private final Object m(Object obj, Object obj2, Object obj3) {
        boolean z3;
        ag agVar;
        k2.z0 z0Var;
        final int i10;
        int i11;
        ?? r72;
        String F1;
        int i12;
        int i13;
        String m10;
        String F12;
        long j7;
        String F13;
        k2.f fVar;
        final k2.h1 h1Var;
        k2.r rVar;
        ?? r13;
        k2.z0 z0Var2;
        k2.h1 h1Var2;
        k2.r rVar2 = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$ToolPage", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(intValue & 1, z3)) {
            ag agVar2 = (ag) rVar2.k(w5.f2323a);
            uk.f2252a.getClass();
            long longValue = ((Number) uk.A.u(uk.f2253b[24])).longValue();
            Object Q = rVar2.Q();
            k2.f fVar2 = k2.m.f5607a;
            if (Q == fVar2) {
                Q = new k2.h1(System.currentTimeMillis());
                rVar2.m0(Q);
            }
            k2.h1 h1Var3 = (k2.h1) Q;
            Object Q2 = rVar2.Q();
            if (Q2 == fVar2) {
                Q2 = k2.s.x(BuildConfig.FLAVOR);
                rVar2.m0(Q2);
            }
            k2.z0 z0Var3 = (k2.z0) Q2;
            if (longValue == 0) {
                rVar2.c0(-1689110781);
                w5.Q(e9.F1("After a nuclear explosion, radiation from fallout drops fast. After 7 hours a tenth of it is left, after 2 days a hundredth.", new Object[0], null, null, 28), null, 0L, null, 0, null, false, 0.0f, rVar2, 0, 254);
                y2.r B = j1.d.B(w5.S(j1.u1.f5062a, pn.b().f1924b, jf.f1826b), 16, 0.0f, 2);
                j1.x a10 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar2, 0);
                int hashCode = Long.hashCode(rVar2.T);
                k2.o1 m11 = rVar2.m();
                y2.r c10 = y2.a.c(rVar2, B);
                x3.h.O.getClass();
                x3.f fVar3 = x3.g.f9317b;
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar3);
                } else {
                    rVar2.p0();
                }
                k2.s.D(a10, rVar2, x3.g.f9320f);
                k2.s.D(m11, rVar2, x3.g.e);
                k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
                k2.s.z(rVar2, x3.g.f9322h);
                k2.s.D(c10, rVar2, x3.g.f9319d);
                String F14 = e9.F1("Day it happened", new Object[0], null, null, 28);
                String A1 = e9.A1(h1Var3.h());
                Object Q3 = rVar2.Q();
                if (Q3 == fVar2) {
                    Q3 = new t6(z0Var3, 4);
                    rVar2.m0(Q3);
                }
                w5.x(F14, A1, (r8.a) Q3, rVar2, 384);
                w5.r(0.0f, rVar2, 0, 1);
                String F15 = e9.F1("Time", new Object[0], null, null, 28);
                String D = nn.D(h1Var3.h());
                Object Q4 = rVar2.Q();
                if (Q4 == fVar2) {
                    Q4 = new t6(z0Var3, 5);
                    rVar2.m0(Q4);
                }
                w5.x(F15, D, (r8.a) Q4, rVar2, 384);
                int i14 = 1;
                rVar2.q(true);
                String F16 = e9.F1("Start the clock", new Object[0], null, null, 28);
                long j9 = pn.b().f1931j;
                long j10 = pn.b().f1932k;
                Object Q5 = rVar2.Q();
                if (Q5 == fVar2) {
                    h1Var2 = h1Var3;
                    Q5 = new d6(h1Var2, i14);
                    rVar2.m0(Q5);
                } else {
                    h1Var2 = h1Var3;
                }
                z0Var = z0Var3;
                agVar = agVar2;
                i10 = 0;
                w5.d(F16, null, j9, j10, false, false, false, null, null, (r8.a) Q5, rVar2, 805306368, 498);
                rVar = rVar2;
                rVar.q(false);
                h1Var = h1Var2;
                fVar = fVar2;
                r13 = 0;
                i12 = 28;
            } else {
                agVar = agVar2;
                z0Var = z0Var3;
                i10 = 0;
                rVar2.c0(-1688583936);
                double max = Math.max(0.0d, (w5.W(30000L, rVar2) - longValue) / 3600000.0d);
                double min = Math.min(100.0d, Math.pow(Math.max(1.0d, max), -1.2d) * 100);
                double d10 = 48 - max;
                if (max < 1.0d) {
                    i11 = 28;
                    r72 = 0;
                    F1 = e9.F1("{0} min", new Object[]{Integer.valueOf((int) (60 * max))}, null, null, 28);
                } else {
                    i11 = 28;
                    r72 = 0;
                    r72 = 0;
                    if (max < 72.0d) {
                        F1 = e9.F1("{0} h", new Object[]{Integer.valueOf(u8.b.H(max))}, null, null, 28);
                    } else {
                        F1 = e9.F1("{0} days", new Object[]{Integer.valueOf(u8.b.H(max / 24))}, null, null, 28);
                    }
                }
                ?? r18 = r72;
                i12 = i11;
                w5.c(F1, null, e9.F1("since the explosion", new Object[0], r72, r72, i11), 0L, null, rVar2, 0, 26);
                if (max < 1.0d) {
                    m10 = e9.F1("Highest", new Object[0], r18, r18, i12);
                } else {
                    List list = jb.f1817a;
                    if (min < 1.0d) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    m10 = jb.m(e9.q1(min, i13));
                }
                if (max < 1.0d) {
                    F12 = e9.F1("in the first hour, it falls from now on", new Object[0], r18, r18, i12);
                } else {
                    F12 = e9.F1("of the radiation one hour after the explosion", new Object[0], r18, r18, i12);
                }
                String str = F12;
                if (max < 24.0d) {
                    j7 = pn.b().f1931j;
                } else if (max < 48.0d) {
                    j7 = pn.b().f1930i;
                } else {
                    j7 = pn.b().f1933l;
                }
                w5.c(m10, null, str, j7, null, rVar2, 0, 18);
                if (max < 24.0d) {
                    F13 = e9.F1("Stay inside, in the middle of the building or below ground. Don't go out to look for family.", new Object[0], r18, r18, i12);
                } else if (max < 48.0d) {
                    F13 = e9.F1("Stay inside if you can. If you must go out, keep it short and wash when you return.", new Object[0], r18, r18, i12);
                } else {
                    F13 = e9.F1("Much lower, but listen to the radio before you go out.", new Object[0], r18, r18, i12);
                }
                m4.z zVar = q8.f2058a;
                ?? r132 = r18;
                w5.Q(F13, q8.h(), 0L, null, 0, null, false, 0.0f, rVar2, 0, 252);
                if (d10 > 0.0d) {
                    rVar2.c0(-470083660);
                    w5.i(e9.F1("{0} hours until the 48-hour mark", new Object[]{Integer.valueOf((int) Math.ceil(d10))}, r132, r132, i12), null, q8.c(), 0, null, rVar2, 0, 26);
                } else {
                    rVar2.c0(-1687615651);
                }
                rVar2.q(false);
                String F17 = e9.F1("Reset the clock", new Object[0], r132, r132, i12);
                Object Q6 = rVar2.Q();
                fVar = fVar2;
                if (Q6 == fVar) {
                    h1Var = h1Var3;
                    Q6 = new d6(h1Var, 2);
                    rVar2.m0(Q6);
                } else {
                    h1Var = h1Var3;
                }
                w5.y(F17, null, false, false, null, (r8.a) Q6, rVar2, 196608, 30);
                rVar = rVar2;
                rVar.q(false);
                r13 = r132;
            }
            w5.e(null, 0L, 0.0f, x5.P, rVar, 3072, 7);
            w5.i(e9.F1("An estimate for one explosion, once dust has stopped falling. It doesn't apply to power-plant accidents. Official instructions and a real dose meter come first.", new Object[i10], r13, r13, i12), null, null, 0, null, rVar, 0, 30);
            String F18 = e9.F1("Nuclear explosion guide", new Object[i10], r13, r13, i12);
            ag agVar3 = agVar;
            boolean g5 = rVar.g(agVar3);
            Object Q7 = rVar.Q();
            if (g5 || Q7 == fVar) {
                Q7 = new s(agVar3, 16);
                rVar.m0(Q7);
            }
            k2.r rVar3 = rVar;
            w5.y(F18, null, false, false, null, (r8.a) Q7, rVar3, 0, 30);
            k2.r rVar4 = rVar3;
            if (s8.j.b((String) z0Var.getValue(), "day")) {
                rVar4.c0(-470055557);
                long h6 = h1Var.h();
                Object Q8 = rVar4.Q();
                if (Q8 == fVar) {
                    z0Var2 = z0Var;
                    Q8 = new t6(z0Var2, 6);
                    rVar4.m0(Q8);
                } else {
                    z0Var2 = z0Var;
                }
                r8.a aVar = (r8.a) Q8;
                Object Q9 = rVar4.Q();
                if (Q9 == fVar) {
                    Q9 = new r8.c() { // from class: com.oxprobabillity.hardtack.b7
                        @Override // r8.c
                        public final Object g(Object obj4) {
                            Long l10 = (Long) obj4;
                            switch (i10) {
                                case 0:
                                    h1Var.i(Math.min(l10.longValue(), System.currentTimeMillis()));
                                    break;
                                default:
                                    h1Var.i(Math.min(l10.longValue(), System.currentTimeMillis()));
                                    break;
                            }
                            return c8.a0.f1343a;
                        }
                    };
                    rVar4.m0(Q9);
                }
                nn.e(h6, false, aVar, (r8.c) Q9, rVar4, 3504);
            } else {
                z0Var2 = z0Var;
                rVar4.c0(-1686737731);
            }
            rVar4.q(i10);
            if (s8.j.b((String) z0Var2.getValue(), "time")) {
                rVar4.c0(-470051947);
                long h10 = h1Var.h();
                Object Q10 = rVar4.Q();
                if (Q10 == fVar) {
                    Q10 = new t6(z0Var2, 7);
                    rVar4.m0(Q10);
                }
                r8.a aVar2 = (r8.a) Q10;
                Object Q11 = rVar4.Q();
                if (Q11 == fVar) {
                    final int i15 = 1;
                    Q11 = new r8.c() { // from class: com.oxprobabillity.hardtack.b7
                        @Override // r8.c
                        public final Object g(Object obj4) {
                            Long l10 = (Long) obj4;
                            switch (i15) {
                                case 0:
                                    h1Var.i(Math.min(l10.longValue(), System.currentTimeMillis()));
                                    break;
                                default:
                                    h1Var.i(Math.min(l10.longValue(), System.currentTimeMillis()));
                                    break;
                            }
                            return c8.a0.f1343a;
                        }
                    };
                    rVar4.m0(Q11);
                }
                nn.t(h10, aVar2, (r8.c) Q11, rVar4, 432);
                rVar4 = rVar4;
            } else {
                rVar4.c0(-1686631587);
            }
            rVar4.q(i10);
        } else {
            rVar2.W();
        }
        return c8.a0.f1343a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x02fc, code lost:
    
        if (r1 == null) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b7  */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.lang.String, java.lang.Number] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object n(java.lang.Object r31, java.lang.Object r32, java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 1017
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.s6.n(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    private final Object o(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$PageFrame", (j1.y) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            ag agVar = (ag) rVar.k(w5.f2323a);
            rVar.c0(-1738604422);
            sn.T.getClass();
            for (c8.j jVar : sn.U) {
                String str = (String) jVar.P;
                List list = (List) jVar.Q;
                j1.x a10 = j1.w.a(j1.j.g(12), y2.c.f9650b0, rVar, 6);
                int hashCode = Long.hashCode(rVar.T);
                k2.o1 m10 = rVar.m();
                y2.r c10 = y2.a.c(rVar, y2.o.f9663a);
                x3.h.O.getClass();
                x3.f fVar = x3.g.f9317b;
                rVar.f0();
                if (rVar.S) {
                    rVar.l(fVar);
                } else {
                    rVar.p0();
                }
                k2.s.D(a10, rVar, x3.g.f9320f);
                k2.s.D(m10, rVar, x3.g.e);
                k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
                k2.s.z(rVar, x3.g.f9322h);
                k2.s.D(c10, rVar, x3.g.f9319d);
                w5.B(e9.F1(str, new Object[0], null, null, 28), null, null, null, rVar, 0, 14);
                w5.M(0, 0.0f, s2.i.c(2050550185, new a8.t(11, list, agVar), rVar), rVar, 384);
                rVar.q(true);
            }
            rVar.q(false);
            String F1 = e9.F1("Every tool works without internet. Only the translator needs a download first: the AI.", new Object[0], null, null, 28);
            m4.z zVar = q8.f2058a;
            w5.i(F1, null, q8.e(), 0, null, rVar, 0, 26);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$TextButton", (j1.q1) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            w5.Q(e9.F1("OK", new Object[0], null, null, 28), q8.j(20, q8.f2059b), pn.b().f1930i, null, 0, null, false, 0.0f, rVar, 0, 248);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object q(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$TextButton", (j1.q1) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            String F1 = e9.F1("Cancel", new Object[0], null, null, 28);
            m4.z zVar = q8.f2058a;
            w5.Q(F1, q8.j(20, q8.f2058a), pn.b().f1927f, null, 0, null, false, 0.0f, rVar, 0, 248);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object r(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$TextButton", (j1.q1) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            w5.Q(e9.F1("OK", new Object[0], null, null, 28), q8.j(20, q8.f2059b), pn.b().f1930i, null, 0, null, false, 0.0f, rVar, 0, 248);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        boolean z3;
        k2.r rVar = (k2.r) obj2;
        int intValue = ((Integer) obj3).intValue();
        s8.j.f("$this$TextButton", (j1.q1) obj);
        if ((intValue & 17) != 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            String F1 = e9.F1("Cancel", new Object[0], null, null, 28);
            m4.z zVar = q8.f2058a;
            w5.Q(F1, q8.j(20, q8.f2058a), pn.b().f1927f, null, 0, null, false, 0.0f, rVar, 0, 248);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }

    private final Object t(Object obj, Object obj2, Object obj3) {
        SharedPreferences sharedPreferences = (SharedPreferences) obj;
        String str = (String) obj2;
        String str2 = (String) obj3;
        s8.j.f("$this$Pref", sharedPreferences);
        s8.j.f("k", str);
        s8.j.f("v", str2);
        String string = sharedPreferences.getString(str, str2);
        if (string == null) {
            return str2;
        }
        return string;
    }

    private final Object u(Object obj, Object obj2, Object obj3) {
        SharedPreferences sharedPreferences = (SharedPreferences) obj;
        String str = (String) obj2;
        boolean booleanValue = ((Boolean) obj3).booleanValue();
        s8.j.f("$this$Pref", sharedPreferences);
        s8.j.f("k", str);
        return Boolean.valueOf(sharedPreferences.getBoolean(str, booleanValue));
    }

    private final Object v(Object obj, Object obj2, Object obj3) {
        SharedPreferences.Editor editor = (SharedPreferences.Editor) obj;
        String str = (String) obj2;
        boolean booleanValue = ((Boolean) obj3).booleanValue();
        s8.j.f("$this$Pref", editor);
        s8.j.f("k", str);
        editor.putBoolean(str, booleanValue);
        return c8.a0.f1343a;
    }

    private final Object w(Object obj, Object obj2, Object obj3) {
        SharedPreferences.Editor editor = (SharedPreferences.Editor) obj;
        String str = (String) obj2;
        String str2 = (String) obj3;
        s8.j.f("$this$Pref", editor);
        s8.j.f("k", str);
        s8.j.f("v", str2);
        editor.putString(str, str2);
        return c8.a0.f1343a;
    }

    private final Object x(Object obj, Object obj2, Object obj3) {
        SharedPreferences sharedPreferences = (SharedPreferences) obj;
        String str = (String) obj2;
        Set<String> set = (Set) obj3;
        s8.j.f("$this$Pref", sharedPreferences);
        s8.j.f("k", str);
        s8.j.f("v", set);
        Set<String> stringSet = sharedPreferences.getStringSet(str, set);
        if (stringSet != null) {
            return d8.o.K0(stringSet);
        }
        return set;
    }

    private final Object y(Object obj, Object obj2, Object obj3) {
        SharedPreferences.Editor editor = (SharedPreferences.Editor) obj;
        String str = (String) obj2;
        Set<String> set = (Set) obj3;
        s8.j.f("$this$Pref", editor);
        s8.j.f("k", str);
        s8.j.f("v", set);
        editor.putStringSet(str, set);
        return c8.a0.f1343a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v20 */
    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        boolean z10;
        ?? r10;
        boolean z11;
        String F1;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int i10;
        boolean z16;
        x3.d dVar;
        long j7;
        long j9;
        boolean z17;
        String F12;
        long j10;
        long j11;
        float f10;
        boolean z18;
        boolean z19;
        boolean z20;
        int i11 = this.P;
        String str = "invalid weight; must be greater than zero";
        k2.f fVar = k2.m.f5607a;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i11) {
            case 0:
                k2.r rVar = (k2.r) obj2;
                int intValue = ((Integer) obj3).intValue();
                s8.j.f("$this$item", (l1.d) obj);
                if ((intValue & 17) != 16) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    y2.r z21 = j1.d.z(j1.u1.f5062a, 20);
                    v3.n0 d10 = j1.q.d(y2.c.T, false);
                    int hashCode = Long.hashCode(rVar.T);
                    k2.o1 m10 = rVar.m();
                    y2.r c10 = y2.a.c(rVar, z21);
                    x3.h.O.getClass();
                    x3.f fVar2 = x3.g.f9317b;
                    rVar.f0();
                    if (rVar.S) {
                        rVar.l(fVar2);
                    } else {
                        rVar.p0();
                    }
                    k2.s.D(d10, rVar, x3.g.f9320f);
                    k2.s.D(m10, rVar, x3.g.e);
                    k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
                    k2.s.z(rVar, x3.g.f9322h);
                    k2.s.D(c10, rVar, x3.g.f9319d);
                    w5.F(0.0f, 0L, null, rVar, 0, 7);
                    rVar.q(true);
                } else {
                    rVar.W();
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.r rVar2 = (k2.r) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                s8.j.f("$this$group", (j1.y) obj);
                if ((intValue2 & 17) != 16) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    Iterator it = q.V.iterator();
                    int i12 = 0;
                    k2.r rVar3 = rVar2;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i13 = i12 + 1;
                        if (i12 >= 0) {
                            q qVar = (q) next;
                            j1.d0 d0Var = j1.u1.f5062a;
                            boolean e = rVar3.e(qVar.ordinal());
                            Object Q = rVar3.Q();
                            if (e || Q == fVar) {
                                Q = new a0.a(14, qVar);
                                rVar3.m0(Q);
                            }
                            y2.r B = j1.d.B(w5.V(w5.X(d0Var, false, null, null, null, (r8.a) Q, rVar3, 15), "look-" + qVar.name()), 0.0f, 10, 1);
                            j1.p1 a10 = j1.n1.a(j1.j.g((float) 14), y2.c.Z, rVar3, 54);
                            int hashCode2 = Long.hashCode(rVar3.T);
                            k2.o1 m11 = rVar3.m();
                            y2.r c11 = y2.a.c(rVar3, B);
                            x3.h.O.getClass();
                            x3.f fVar3 = x3.g.f9317b;
                            rVar3.f0();
                            if (rVar3.S) {
                                rVar3.l(fVar3);
                            } else {
                                rVar3.p0();
                            }
                            x3.e eVar = x3.g.f9320f;
                            k2.s.D(a10, rVar3, eVar);
                            x3.e eVar2 = x3.g.e;
                            k2.s.D(m11, rVar3, eVar2);
                            Integer valueOf = Integer.valueOf(hashCode2);
                            x3.e eVar3 = x3.g.f9321g;
                            k2.s.u(rVar3, valueOf, eVar3);
                            x3.d dVar2 = x3.g.f9322h;
                            k2.s.z(rVar3, dVar2);
                            x3.e eVar4 = x3.g.f9319d;
                            k2.s.D(c11, rVar3, eVar4);
                            int i14 = i12;
                            k2.f fVar4 = fVar;
                            Iterator it2 = it;
                            String str2 = str;
                            w5.J(qVar.R, pn.b().f1930i, 0.0f, null, null, rVar3, 0, 28);
                            if (1.0f <= 0.0d) {
                                k1.a.a(str2);
                            }
                            j1.b1 b1Var = new j1.b1(1.0f, true);
                            j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar3, 0);
                            int hashCode3 = Long.hashCode(rVar3.T);
                            k2.o1 m12 = rVar3.m();
                            y2.r c12 = y2.a.c(rVar3, b1Var);
                            rVar3.f0();
                            if (rVar3.S) {
                                rVar3.l(fVar3);
                            } else {
                                rVar3.p0();
                            }
                            k2.s.D(a11, rVar3, eVar);
                            k2.s.D(m12, rVar3, eVar2);
                            a1.a.q(hashCode3, rVar3, eVar3, rVar3, dVar2);
                            k2.s.D(c12, rVar3, eVar4);
                            k2.r rVar4 = rVar3;
                            w5.Q(e9.F1(qVar.P, new Object[0], null, null, 28), null, 0L, null, 0, null, false, 0.0f, rVar4, 0, 254);
                            String F13 = e9.F1(qVar.Q, new Object[0], null, null, 28);
                            m4.z zVar = q8.f2058a;
                            w5.i(F13, null, q8.e(), 0, null, rVar4, 0, 26);
                            k2.r rVar5 = rVar4;
                            rVar5.q(true);
                            if (qn.a() == qVar) {
                                rVar5.c0(-559540578);
                                w5.J("checkmark", pn.b().f1930i, 0.0f, null, null, rVar5, 6, 28);
                                r10 = 0;
                            } else {
                                r10 = 0;
                                rVar5.c0(-165858941);
                            }
                            rVar5.q(r10);
                            rVar5.q(true);
                            if (i14 < z.c.v(q.V)) {
                                rVar5.c0(-166315386);
                                w5.r(36, rVar5, 6, r10);
                            } else {
                                rVar5.c0(-860799097);
                            }
                            rVar5.q(r10);
                            it = it2;
                            i12 = i13;
                            str = str2;
                            fVar = fVar4;
                            rVar3 = rVar5;
                        } else {
                            z.c.P();
                            throw null;
                        }
                    }
                } else {
                    rVar2.W();
                }
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                k2.r rVar6 = (k2.r) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                s8.j.f("$this$PageFrame", (j1.y) obj);
                if ((intValue3 & 17) != 16) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar6.T(intValue3 & 1, z11)) {
                    ag agVar = (ag) rVar6.k(w5.f2323a);
                    Object Q2 = rVar6.Q();
                    if (Q2 == fVar) {
                        Q2 = k2.s.x(null);
                        rVar6.m0(Q2);
                    }
                    k2.z0 z0Var = (k2.z0) Q2;
                    boolean z22 = false;
                    x5.I(null, null, s2.i.c(486841759, new t(agVar, 6, z22), rVar6), rVar6, 390, 2);
                    x5.I(e9.F1("Appearance", new Object[0], null, null, 28), null, x5.E, rVar6, 384, 2);
                    x5.I(e9.F1("Downloads", new Object[0], null, null, 28), e9.F1("Books can be tens of gigabytes. Leave this on unless your mobile plan is unlimited.", new Object[0], null, null, 28), s2.i.c(-799458393, new t(agVar, 7, z22), rVar6), rVar6, 384, 0);
                    x5.I(e9.F1("You", new Object[0], null, null, 28), null, s2.i.c(-655048698, new n3(1, z0Var, z22), rVar6), rVar6, 384, 2);
                    String F14 = e9.F1("Version", new Object[0], null, null, 28);
                    if (zo.b() != null) {
                        F1 = null;
                    } else {
                        F1 = e9.F1("Twice a day Hardtack asks oxdev.net for the newest version number. Nothing about you is sent.", new Object[0], null, null, 28);
                    }
                    x5.I(F14, F1, s2.i.c(-510639003, new t(agVar, 8, z22), rVar6), rVar6, 384, 0);
                    x5.I(null, null, s2.i.c(-366229308, new t(agVar, 4, z22), rVar6), rVar6, 390, 2);
                    x5.I(e9.F1("Credits", new Object[0], null, null, 28), null, s2.i.c(-221819613, new t(agVar, 5, z22), rVar6), rVar6, 384, 2);
                    String F15 = e9.F1("Hardtack {0} ({1}). No account, no tracking. Books, maps and the AI come straight from their publishers.", new Object[]{"1.2.1", 6}, null, null, 28);
                    List list = jb.f1817a;
                    String j12 = e2.a.j(F15, jb.c(), e9.F1("Hardtack is not a medical device: it does not diagnose or treat, and it does not replace a doctor or emergency services.", new Object[0], null, null, 28));
                    m4.z zVar2 = q8.f2058a;
                    w5.i(j12, null, q8.e(), 0, null, rVar6, 0, 26);
                    String str3 = (String) z0Var.getValue();
                    if (str3 != null) {
                        int hashCode4 = str3.hashCode();
                        if (hashCode4 != -1613589672) {
                            if (hashCode4 != 111433583) {
                                if (hashCode4 == 957831062 && str3.equals("country")) {
                                    rVar6.c0(-1085225285);
                                    boolean z23 = false;
                                    int i15 = 28;
                                    String F16 = e9.F1("Emergency numbers", new Object[0], null, null, 28);
                                    List a12 = g8.a();
                                    uk.f2252a.getClass();
                                    String d11 = uk.d();
                                    Object Q3 = rVar6.Q();
                                    if (Q3 == fVar) {
                                        Q3 = new u(i15, z0Var, z23);
                                        rVar6.m0(Q3);
                                    }
                                    r8.a aVar = (r8.a) Q3;
                                    Object Q4 = rVar6.Q();
                                    if (Q4 == fVar) {
                                        Q4 = new s4(9);
                                        rVar6.m0(Q4);
                                    }
                                    w5.h(F16, a12, d11, aVar, (r8.c) Q4, rVar6, 27648);
                                    rVar6.q(false);
                                }
                            } else {
                                z12 = false;
                                if (str3.equals("units")) {
                                    rVar6.c0(-1085220712);
                                    String F17 = e9.F1("Units", new Object[0], null, null, 28);
                                    List K = z.c.K(new c8.j("metric", e9.F1("Metric", new Object[0], null, null, 28)), new c8.j("us", e9.F1("US", new Object[0], "units", null, 24)));
                                    uk.f2252a.getClass();
                                    String k10 = uk.k();
                                    Object Q5 = rVar6.Q();
                                    if (Q5 == fVar) {
                                        Q5 = new t6(z0Var, 2);
                                        rVar6.m0(Q5);
                                    }
                                    r8.a aVar2 = (r8.a) Q5;
                                    Object Q6 = rVar6.Q();
                                    if (Q6 == fVar) {
                                        Q6 = new s4(12);
                                        rVar6.m0(Q6);
                                    }
                                    w5.h(F17, K, k10, aVar2, (r8.c) Q6, rVar6, 27648);
                                    rVar6.q(false);
                                }
                                rVar6.c0(718047361);
                                rVar6.q(z12);
                            }
                        } else {
                            z12 = false;
                            if (str3.equals("language")) {
                                rVar6.c0(-1085231753);
                                String F18 = e9.F1("Language of books", new Object[0], null, null, 28);
                                p1 p1Var = p1.f2026a;
                                List e10 = p1.e();
                                ArrayList arrayList = new ArrayList(d8.p.T(e10, 10));
                                Iterator it3 = e10.iterator();
                                while (it3.hasNext()) {
                                    Object obj4 = ((c8.j) it3.next()).P;
                                    p1 p1Var2 = p1.f2026a;
                                    arrayList.add(new c8.j(obj4, p1.f((String) obj4)));
                                }
                                uk.f2252a.getClass();
                                String g5 = uk.g();
                                Object Q7 = rVar6.Q();
                                if (Q7 == fVar) {
                                    Q7 = new u(27, z0Var, false);
                                    rVar6.m0(Q7);
                                }
                                r8.a aVar3 = (r8.a) Q7;
                                Object Q8 = rVar6.Q();
                                if (Q8 == fVar) {
                                    Q8 = new s4(8);
                                    rVar6.m0(Q8);
                                }
                                w5.h(F18, arrayList, g5, aVar3, (r8.c) Q8, rVar6, 27648);
                                rVar6.q(false);
                            }
                            rVar6.c0(718047361);
                            rVar6.q(z12);
                        }
                    }
                    z12 = false;
                    rVar6.c0(718047361);
                    rVar6.q(z12);
                } else {
                    rVar6.W();
                }
                return a0Var;
            case Logger.DEBUG /* 3 */:
                k2.r rVar7 = (k2.r) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                s8.j.f("$this$PageFrame", (j1.y) obj);
                if ((intValue4 & 17) != 16) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (rVar7.T(intValue4 & 1, z13)) {
                    e9.P(0, rVar7);
                } else {
                    rVar7.W();
                }
                return a0Var;
            case Logger.INFO /* 4 */:
                k2.r rVar8 = (k2.r) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                s8.j.f("$this$PageFrame", (j1.y) obj);
                if ((intValue5 & 17) != 16) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (rVar8.T(intValue5 & 1, z14)) {
                    List<c8.p> K2 = z.c.K(new c8.p(e9.F1("Books", new Object[0], null, null, 28), e9.F1("Packaged by Kiwix and openZIM. Wikipedia and its sister projects: CC BY-SA 4.0. Stack Exchange: CC BY-SA. iFixit: CC BY-NC-SA. Each book keeps its own license page.", new Object[0], null, null, 28), "https://kiwix.org"), new c8.p(e9.F1("Maps", new Object[0], null, null, 28), e9.F1("© OpenStreetMap contributors, Open Database License. Vector tiles by VersaTiles.", new Object[0], null, null, 28), "https://www.openstreetmap.org/copyright"), new c8.p(e9.F1("Satellite photos", new Object[0], null, null, 28), e9.F1("Merged by VersaTiles. World: contains modified Copernicus Sentinel-2 data (CC BY 4.0) and NASA Blue Marble. Aerial photos under CC BY 4.0 or similar open licenses: NGI Belgium, ČÚZK, Real Estate Administration of Montenegro, GeoDanmark, the state survey offices of Germany (LGL Baden-Württemberg, Bayerische Vermessungsverwaltung, Geoportal Berlin, LGB, LGV Hamburg, Geobasis NRW, LVermGeo and others), Estonian Land Board, IGN France, State Geodetic Administration of Croatia, DLS Cyprus, LĢIA, swisstopo, NŽT Lithuania, ACT Luxembourg, Lechner Tudásközpont, Malta Planning Authority, beeldmateriaal.nl, BEV Austria, DGT Portugal, AIGA Romania, ASIG Albania, GKÚ Slovakia. Photos can be several years old.", new Object[0], null, null, 28), "https://versatiles.org/sources/"), new c8.p(e9.F1("Star map", new Object[0], null, null, 28), e9.F1("Stars, names, constellation figures and the Milky Way from d3-celestial, BSD 3-Clause. Copyright 2015, Olaf Frohn.", new Object[0], null, null, 28), "https://github.com/ofrohn/d3-celestial"), new c8.p(e9.F1("MapLibre Native", new Object[0], null, null, 28), e9.F1("BSD 2-Clause.", new Object[0], null, null, 28), "https://github.com/maplibre/maplibre-native"), new c8.p("llama.cpp", e9.F1("MIT. Copyright the ggml authors.", new Object[0], null, null, 28), "https://github.com/ggml-org/llama.cpp"), new c8.p(e9.F1("AI assistant", new Object[0], null, null, 28), "Qwen 3.5 and Gemma 4: Apache 2.0. LFM3: LFM Open License.", "https://huggingface.co"), new c8.p("Zstandard, zstd-jni", e2.a.i(e9.F1("BSD. Copyright Meta Platforms, Inc.", new Object[0], null, null, 28), " Luben Karavelov."), "https://github.com/luben/zstd-jni"), new c8.p("Android Jetpack, Kotlin, OkHttp, ZXing, Material icons", "Apache License 2.0.", "https://www.apache.org/licenses/LICENSE-2.0"), new c8.p("Bouncy Castle, Brotli", "MIT.", "https://www.bouncycastle.org/licence.html"), new c8.p("XZ for Java", "BSD Zero Clause.", "https://tukaani.org/xz/java.html"), new c8.p(e9.F1("Barlow, Noto Sans", new Object[0], null, null, 28), e9.F1("SIL Open Font License 1.1.", new Object[0], null, null, 28), "https://openfontlicense.org"), new c8.p(e9.F1("Guides", new Object[0], null, null, 28), e9.F1("Written for Hardtack and checked against the Red Cross, WHO, CDC, NHS, FEMA and other sources named on each guide.", new Object[0], null, null, 28), "https://www.ready.gov"));
                    rVar8.c0(-111835112);
                    for (c8.p pVar : K2) {
                        String str4 = (String) pVar.P;
                        String str5 = (String) pVar.Q;
                        String str6 = (String) pVar.R;
                        float f11 = 4;
                        j1.x a13 = j1.w.a(j1.j.g(f11), y2.c.f9650b0, rVar8, 6);
                        int hashCode5 = Long.hashCode(rVar8.T);
                        k2.o1 m13 = rVar8.m();
                        y2.o oVar = y2.o.f9663a;
                        y2.r c13 = y2.a.c(rVar8, oVar);
                        x3.h.O.getClass();
                        x3.f fVar5 = x3.g.f9317b;
                        rVar8.f0();
                        if (rVar8.S) {
                            rVar8.l(fVar5);
                        } else {
                            rVar8.p0();
                        }
                        k2.s.D(a13, rVar8, x3.g.f9320f);
                        k2.s.D(m13, rVar8, x3.g.e);
                        k2.s.u(rVar8, Integer.valueOf(hashCode5), x3.g.f9321g);
                        k2.s.z(rVar8, x3.g.f9322h);
                        k2.s.D(c13, rVar8, x3.g.f9319d);
                        m4.z zVar3 = q8.f2058a;
                        k2.r rVar9 = rVar8;
                        w5.Q(str4, q8.j(23, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar9, 0, 252);
                        w5.i(str5, null, q8.c(), 0, null, rVar9, 0, 26);
                        String host = Uri.parse(str6).getHost();
                        if (host == null) {
                            host = str6;
                        }
                        i4.p0 e11 = q8.e();
                        long j13 = pn.b().f1930i;
                        boolean g10 = rVar9.g(str6);
                        Object Q9 = rVar9.Q();
                        if (g10 || Q9 == fVar) {
                            Q9 = new v(11, str6, false);
                            rVar9.m0(Q9);
                        }
                        w5.Q(host, e11, j13, j1.d.B(w5.X(oVar, false, null, null, null, (r8.a) Q9, rVar9, 15), 0.0f, f11, 1), 0, null, false, 0.0f, rVar9, 0, 240);
                        rVar8 = rVar9;
                        rVar8.q(true);
                    }
                    rVar8.q(false);
                    String F19 = e9.F1("Hardtack is not affiliated with or endorsed by the Wikimedia Foundation, Kiwix, OpenStreetMap, Google, Alibaba or the agencies named above.", new Object[0], null, null, 28);
                    m4.z zVar4 = q8.f2058a;
                    w5.i(F19, null, q8.e(), 0, null, rVar8, 0, 26);
                } else {
                    rVar8.W();
                }
                return a0Var;
            case 5:
                r8.a aVar4 = (r8.a) obj;
                k2.r rVar10 = (k2.r) obj2;
                int intValue6 = ((Integer) obj3).intValue();
                s8.j.f("it", aVar4);
                if ((intValue6 & 6) == 0) {
                    if (rVar10.i(aVar4)) {
                        i10 = 4;
                    } else {
                        i10 = 2;
                    }
                    intValue6 |= i10;
                }
                if ((intValue6 & 19) != 18) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (rVar10.T(intValue6 & 1, z15)) {
                    e9.J0(aVar4, rVar10, intValue6 & 14);
                } else {
                    rVar10.W();
                }
                return a0Var;
            case 6:
                k2.r rVar11 = (k2.r) obj2;
                int intValue7 = ((Integer) obj3).intValue();
                s8.j.f("$this$ToolPage", (j1.y) obj);
                if ((intValue7 & 17) != 16) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (rVar11.T(intValue7 & 1, z16)) {
                    Object Q10 = rVar11.Q();
                    if (Q10 == fVar) {
                        Q10 = new k2.f1(1.0f);
                        rVar11.m0(Q10);
                    }
                    k2.f1 f1Var = (k2.f1) Q10;
                    w5.o(0, 1, rVar11, false);
                    eo eoVar = eo.f1601a;
                    boolean i16 = rVar11.i(eoVar);
                    Object Q11 = rVar11.Q();
                    if (i16 || Q11 == fVar) {
                        Q11 = new a8.c1(0, eoVar, eo.class, "stop", "stop()V", 0, 0, 3);
                        rVar11.m0(Q11);
                    }
                    w5.v(null, (r8.a) ((s8.h) Q11), null, rVar11, 0, 5);
                    y2.r B2 = j1.d.B(j1.u1.f5062a, 0.0f, 20, 1);
                    y2.j jVar = y2.c.T;
                    v3.n0 d12 = j1.q.d(jVar, false);
                    int hashCode6 = Long.hashCode(rVar11.T);
                    k2.o1 m14 = rVar11.m();
                    y2.r c14 = y2.a.c(rVar11, B2);
                    x3.h.O.getClass();
                    x3.f fVar6 = x3.g.f9317b;
                    rVar11.f0();
                    if (rVar11.S) {
                        rVar11.l(fVar6);
                    } else {
                        rVar11.p0();
                    }
                    x3.e eVar5 = x3.g.f9320f;
                    k2.s.D(d12, rVar11, eVar5);
                    x3.e eVar6 = x3.g.e;
                    k2.s.D(m14, rVar11, eVar6);
                    Integer valueOf2 = Integer.valueOf(hashCode6);
                    x3.e eVar7 = x3.g.f9321g;
                    k2.s.u(rVar11, valueOf2, eVar7);
                    x3.d dVar3 = x3.g.f9322h;
                    k2.s.z(rVar11, dVar3);
                    x3.e eVar8 = x3.g.f9319d;
                    k2.s.D(c14, rVar11, eVar8);
                    Object Q12 = rVar11.Q();
                    if (Q12 == fVar) {
                        Q12 = new a0.a(15, f1Var);
                        rVar11.m0(Q12);
                    }
                    y2.o oVar2 = y2.o.f9663a;
                    y2.r m15 = j1.u1.m(w5.X(oVar2, false, null, null, null, (r8.a) Q12, rVar11, 15), 220);
                    if (eo.d()) {
                        dVar = dVar3;
                        j7 = pn.b().f1928g;
                    } else {
                        dVar = dVar3;
                        j7 = pn.b().f1924b;
                    }
                    y2.r f12 = d1.n.f(m15, j7, r1.e.f7867a);
                    Object Q13 = rVar11.Q();
                    if (Q13 == fVar) {
                        Q13 = new s4(14);
                        rVar11.m0(Q13);
                    }
                    y2.r b10 = f4.p.b(f12, false, (r8.c) Q13);
                    v3.n0 d13 = j1.q.d(jVar, false);
                    int hashCode7 = Long.hashCode(rVar11.T);
                    k2.o1 m16 = rVar11.m();
                    y2.r c15 = y2.a.c(rVar11, b10);
                    rVar11.f0();
                    if (rVar11.S) {
                        rVar11.l(fVar6);
                    } else {
                        rVar11.p0();
                    }
                    k2.s.D(d13, rVar11, eVar5);
                    k2.s.D(m16, rVar11, eVar6);
                    x3.d dVar4 = dVar;
                    a1.a.q(hashCode7, rVar11, eVar7, rVar11, dVar4);
                    k2.s.D(c15, rVar11, eVar8);
                    if (eo.d()) {
                        j9 = pn.b().f1929h;
                    } else {
                        j9 = pn.b().e;
                    }
                    w5.J("power", j9, 90, null, null, rVar11, 390, 24);
                    k2.r rVar12 = rVar11;
                    rVar12.q(true);
                    rVar12.q(true);
                    if (eo.c() > 1) {
                        rVar12.c0(-362408737);
                        if (eo.b() == null) {
                            f10 = 1.0f;
                        } else {
                            f10 = 0.35f;
                        }
                        y2.r T = w5.T(oVar2, f10);
                        j1.p1 a14 = j1.n1.a(j1.j.g(10), y2.c.Z, rVar12, 54);
                        int hashCode8 = Long.hashCode(rVar12.T);
                        k2.o1 m17 = rVar12.m();
                        y2.r c16 = y2.a.c(rVar12, T);
                        rVar12.f0();
                        if (rVar12.S) {
                            rVar12.l(fVar6);
                        } else {
                            rVar12.p0();
                        }
                        k2.s.D(a14, rVar12, eVar5);
                        k2.s.D(m17, rVar12, eVar6);
                        a1.a.q(hashCode8, rVar12, eVar7, rVar12, dVar4);
                        k2.s.D(c16, rVar12, eVar8);
                        w5.J("sun.min.fill", pn.b().f1927f, 0.0f, null, null, rVar12, 6, 28);
                        float h6 = f1Var.h();
                        x8.a aVar5 = new x8.a(0.1f, 1.0f);
                        String F110 = e9.F1("Brightness", new Object[0], null, null, 28);
                        if (1.0f <= 0.0d) {
                            k1.a.a("invalid weight; must be greater than zero");
                        }
                        j1.b1 b1Var2 = new j1.b1(1.0f, true);
                        Object Q14 = rVar12.Q();
                        if (Q14 == fVar) {
                            Q14 = new u6(f1Var, 0);
                            rVar12.m0(Q14);
                        }
                        w5.p(h6, aVar5, F110, b1Var2, 0, false, (r8.c) Q14, rVar12, 1572864, 48);
                        w5.J("sun.max.fill", pn.b().f1927f, 0.0f, null, null, rVar12, 6, 28);
                        rVar12 = rVar12;
                        rVar12.q(true);
                        z17 = false;
                    } else {
                        z17 = false;
                        rVar12.c0(-362061816);
                    }
                    rVar12.q(z17);
                    double d14 = 3 * 0.2d;
                    List K3 = z.c.K(Double.valueOf(0.2d), Double.valueOf(0.2d), Double.valueOf(0.2d), Double.valueOf(0.2d), Double.valueOf(0.2d), Double.valueOf(d14), Double.valueOf(d14), Double.valueOf(0.2d), Double.valueOf(d14), Double.valueOf(0.2d), Double.valueOf(d14), Double.valueOf(d14), Double.valueOf(0.2d), Double.valueOf(0.2d), Double.valueOf(0.2d), Double.valueOf(0.2d), Double.valueOf(0.2d), Double.valueOf(7 * 0.2d));
                    j1.p1 a15 = j1.n1.a(j1.j.g(12), y2.c.Y, rVar12, 6);
                    int hashCode9 = Long.hashCode(rVar12.T);
                    k2.o1 m18 = rVar12.m();
                    y2.r c17 = y2.a.c(rVar12, oVar2);
                    rVar12.f0();
                    if (rVar12.S) {
                        rVar12.l(fVar6);
                    } else {
                        rVar12.p0();
                    }
                    k2.s.D(a15, rVar12, eVar5);
                    k2.s.D(m18, rVar12, eVar6);
                    a1.a.q(hashCode9, rVar12, eVar7, rVar12, dVar4);
                    k2.s.D(c17, rVar12, eVar8);
                    rVar12.c0(-104332927);
                    for (c8.p pVar2 : z.c.K(new c8.p("SOS", "sos", K3), new c8.p(e9.F1("Strobe", new Object[0], null, null, 28), "strobe", z.c.K(Double.valueOf(0.08d), Double.valueOf(0.17d))))) {
                        String str7 = (String) pVar2.P;
                        String str8 = (String) pVar2.Q;
                        List list2 = (List) pVar2.R;
                        eo eoVar2 = eo.f1601a;
                        boolean b11 = s8.j.b(eo.b(), str8);
                        if (b11) {
                            str7 = e9.F1("Stop {0}", new Object[]{str7}, null, null, 28);
                        }
                        String str9 = str7;
                        mh b12 = pn.b();
                        if (b11) {
                            j10 = b12.f1931j;
                        } else {
                            j10 = b12.f1925c;
                        }
                        long j14 = j10;
                        mh b13 = pn.b();
                        if (b11) {
                            j11 = b13.f1932k;
                        } else {
                            j11 = b13.e;
                        }
                        long j15 = j11;
                        if (1.0f <= 0.0d) {
                            k1.a.a("invalid weight; must be greater than zero");
                        }
                        j1.b1 b1Var3 = new j1.b1(1.0f, true);
                        boolean h10 = rVar12.h(b11) | rVar12.g(str8) | rVar12.i(list2);
                        Object Q15 = rVar12.Q();
                        if (h10 || Q15 == fVar) {
                            Q15 = new a8.q(2, str8, list2, b11);
                            rVar12.m0(Q15);
                        }
                        w5.d(str9, null, j14, j15, false, false, false, null, b1Var3, (r8.a) Q15, rVar12, 0, 242);
                    }
                    rVar12.q(false);
                    rVar12.q(true);
                    String F111 = e9.F1("Use the screen as a lamp", new Object[0], null, null, 28);
                    Object Q16 = rVar12.Q();
                    if (Q16 == fVar) {
                        Q16 = new i3(15);
                        rVar12.m0(Q16);
                    }
                    k2.r rVar13 = rVar12;
                    w5.y(F111, "iphone", false, false, null, (r8.a) Q16, rVar13, 196656, 28);
                    eo eoVar3 = eo.f1601a;
                    if (eo.c() > 1) {
                        F12 = e9.F1("SOS is three short, three long, three short. Point it at the rescuer or straight up. A low light lasts several times longer than full brightness.", new Object[0], null, null, 28);
                    } else {
                        F12 = e9.F1("SOS is three short, three long, three short. Point it at the rescuer or straight up.", new Object[0], null, null, 28);
                    }
                    w5.i(F12, null, null, 0, null, rVar13, 0, 30);
                    if (((String) eo.e.getValue()) != null) {
                        rVar13.c0(-361073784);
                    } else {
                        rVar13.c0(-565838699);
                        String F112 = e9.F1("This device has no flashlight.", new Object[0], null, null, 28);
                        m4.z zVar5 = q8.f2058a;
                        w5.Q(F112, q8.e(), pn.b().f1931j, null, 0, null, false, 0.0f, rVar13, 0, 248);
                    }
                    rVar13.q(false);
                } else {
                    rVar11.W();
                }
                return a0Var;
            case 7:
                return d(obj, obj2, obj3);
            case 8:
                return f(obj, obj2, obj3);
            case j1.d.f4947d /* 9 */:
                k2.r rVar14 = (k2.r) obj2;
                int intValue8 = ((Integer) obj3).intValue();
                s8.j.f("$this$item", (l1.d) obj);
                if ((intValue8 & 17) != 16) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (rVar14.T(intValue8 & 1, z18)) {
                    String F113 = e9.F1("Nothing called that. Try Orion, Venus or Polaris.", new Object[0], null, null, 28);
                    y2.r D = j1.d.D(y2.o.f9663a, 0.0f, 12, 0.0f, 0.0f, 13);
                    m4.z zVar6 = q8.f2058a;
                    w5.i(F113, D, q8.c(), 0, null, rVar14, 48, 24);
                } else {
                    rVar14.W();
                }
                return a0Var;
            case j1.d.f4948f /* 10 */:
                k2.r rVar15 = (k2.r) obj2;
                int intValue9 = ((Integer) obj3).intValue();
                s8.j.f("$this$Card", (j1.y) obj);
                if ((intValue9 & 17) != 16) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                if (rVar15.T(intValue9 & 1, z19)) {
                    String F114 = e9.F1("None of this removes chemicals, fuel, salt or radiation.", new Object[0], null, null, 28);
                    m4.z zVar7 = q8.f2058a;
                    w5.R(F114, "exclamationmark.triangle.fill", 0L, q8.c(), rVar15, 48, 4);
                    w5.i(e9.F1("If water smells of fuel, has a strange color, or comes from near a factory, find another source.", new Object[0], null, null, 28), null, null, 0, null, rVar15, 0, 30);
                } else {
                    rVar15.W();
                }
                return a0Var;
            case 11:
                return h(obj, obj2, obj3);
            case 12:
                return k(obj, obj2, obj3);
            case 13:
                return m(obj, obj2, obj3);
            case 14:
                return n(obj, obj2, obj3);
            case j1.d.f4950h /* 15 */:
                k2.r rVar16 = (k2.r) obj2;
                int intValue10 = ((Integer) obj3).intValue();
                s8.j.f("$this$PageFrame", (j1.y) obj);
                if ((intValue10 & 17) != 16) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                if (rVar16.T(intValue10 & 1, z20)) {
                    nn.r(0, rVar16);
                } else {
                    rVar16.W();
                }
                return a0Var;
            case 16:
                return o(obj, obj2, obj3);
            case 17:
                return p(obj, obj2, obj3);
            case 18:
                return q(obj, obj2, obj3);
            case 19:
                return r(obj, obj2, obj3);
            case 20:
                return s(obj, obj2, obj3);
            case 21:
                double doubleValue = ((Double) obj3).doubleValue();
                s8.j.f("$this$Pref", (SharedPreferences) obj);
                s8.j.f("k", (String) obj2);
                return Double.valueOf(r0.getFloat(r1, (float) doubleValue));
            case 22:
                SharedPreferences.Editor editor = (SharedPreferences.Editor) obj;
                String str10 = (String) obj2;
                double doubleValue2 = ((Double) obj3).doubleValue();
                s8.j.f("$this$Pref", editor);
                s8.j.f("k", str10);
                editor.putFloat(str10, (float) doubleValue2);
                return a0Var;
            case 23:
                return u(obj, obj2, obj3);
            case 24:
                return v(obj, obj2, obj3);
            case 25:
                return t(obj, obj2, obj3);
            case 26:
                return w(obj, obj2, obj3);
            case 27:
                return x(obj, obj2, obj3);
            case 28:
                return y(obj, obj2, obj3);
            default:
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                String str11 = (String) obj2;
                long longValue = ((Long) obj3).longValue();
                s8.j.f("$this$Pref", sharedPreferences);
                s8.j.f("k", str11);
                return Long.valueOf(sharedPreferences.getLong(str11, longValue));
        }
    }
}
