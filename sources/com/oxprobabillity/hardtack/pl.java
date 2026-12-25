package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface pl {
    static double a(pl plVar, il ilVar, double d10, double d11) {
        cp b10 = plVar.b(new il(ilVar.f1796a + ((long) (d11 * 1000)), ilVar.f1797b));
        s8.j.f("v", b10);
        return (Math.asin(f2.e.j(b10.f1548c, -1.0d, 1.0d)) / 0.017453292519943295d) - d10;
    }

    default cp b(il ilVar) {
        a8.u0 u0Var = ilVar.f1800f;
        if (this instanceof ml) {
            c8.o oVar = xm.f2380i;
            return u0Var.R((cp) e9.l1().f2382a.get(((ml) this).f1940a));
        }
        if (this instanceof ol) {
            return (cp) ilVar.g(((ol) this).f2021a).P;
        }
        if (equals(ll.f1909a)) {
            return ilVar.b();
        }
        if (equals(nl.f1960a)) {
            return ilVar.a(ilVar.e(), 0.0d);
        }
        if (this instanceof kl) {
            c8.o oVar2 = xm.f2380i;
            return u0Var.R(((vm) e9.l1().f2387g.get(((kl) this).f1883a)).f2317d);
        }
        throw new RuntimeException();
    }

    default String c(il ilVar) {
        String str;
        int i10;
        c8.o oVar = xm.f2380i;
        xm l12 = e9.l1();
        boolean z3 = true;
        if (this instanceof ml) {
            LinkedHashMap linkedHashMap = l12.e;
            int i11 = ((ml) this).f1940a;
            if (linkedHashMap.get(Integer.valueOf(i11)) != null && (i10 = l12.f2385d[i11]) >= 0) {
                str = ((vm) l12.f2387g.get(i10)).a();
            } else {
                str = BuildConfig.FLAVOR;
            }
            if (str.length() != 0) {
                z3 = false;
            }
            if (s8.j.b(l12.e.get(Integer.valueOf(i11)), "Polaris")) {
                return e9.F1("The North Star. It stays above north all night.", new Object[0], null, null, 28);
            }
            if (i11 == 0) {
                if (z3) {
                    return e9.F1("The brightest star of all", new Object[0], null, null, 28);
                }
                return e9.F1("The brightest star of all, in {0}", new Object[]{str}, null, null, 28);
            }
            if (i11 < 10) {
                if (z3) {
                    return e9.F1("One of the ten brightest stars", new Object[0], null, null, 28);
                }
                return e9.F1("One of the ten brightest stars, in {0}", new Object[]{str}, null, null, 28);
            }
            double d10 = l12.f2383b[i11];
            if (d10 < 1.6d) {
                if (z3) {
                    return e9.F1("Bright star", new Object[0], null, null, 28);
                }
                return e9.F1("Bright star in {0}", new Object[]{str}, null, null, 28);
            }
            if (d10 < 3.5d) {
                if (z3) {
                    return e9.F1("Star", new Object[0], null, null, 28);
                }
                return e9.F1("Star in {0}", new Object[]{str}, null, null, 28);
            }
            if (z3) {
                return e9.F1("Dim star", new Object[0], null, null, 28);
            }
            return e9.F1("Dim star in {0}", new Object[]{str}, null, null, 28);
        }
        if (this instanceof ol) {
            if (b(ilVar).b(ilVar.a(ilVar.e(), 0.0d)) > Math.cos(0.20943951023931956d)) {
                return e9.F1("Planet, too close to the sun to see now", new Object[0], null, null, 28);
            }
            return e9.F1(((ol) this).f2021a.Q, new Object[0], null, null, 28);
        }
        if (equals(ll.f1909a)) {
            double c10 = ilVar.c();
            return e9.F1("{0}, {1}% lit", new Object[]{e9.p1((c10 / 360) * 29.530588853d), Integer.valueOf(u8.b.H(((1 - Math.cos(c10 * 0.017453292519943295d)) / 2) * 100))}, null, null, 28);
        }
        if (equals(nl.f1960a)) {
            return e9.F1("Never look at it, or point binoculars at it", new Object[0], null, null, 28);
        }
        if (this instanceof kl) {
            String F1 = e9.F1(((vm) l12.f2387g.get(((kl) this).f1883a)).f2315b, new Object[0], "sky", null, 24);
            if (F1.length() == 0) {
                return e9.F1("Constellation", new Object[0], null, null, 28);
            }
            return F1;
        }
        throw new RuntimeException();
    }

    default String getName() {
        String F1;
        c8.o oVar = xm.f2380i;
        xm l12 = e9.l1();
        if (this instanceof ml) {
            LinkedHashMap linkedHashMap = l12.e;
            int i10 = ((ml) this).f1940a;
            String str = (String) linkedHashMap.get(Integer.valueOf(i10));
            if (str != null && (F1 = e9.F1(str, new Object[0], "star", null, 24)) != null) {
                return F1;
            }
            int i11 = l12.f2385d[i10];
            if (i11 >= 0) {
                return e9.F1("Star in {0}", new Object[]{((vm) l12.f2387g.get(i11)).a()}, null, null, 28);
            }
            return e9.F1("Faint star", new Object[0], null, null, 28);
        }
        if (this instanceof ol) {
            return e9.F1(((ol) this).f2021a.P, new Object[0], null, null, 28);
        }
        if (equals(ll.f1909a)) {
            return e9.F1("Moon", new Object[0], null, null, 28);
        }
        if (equals(nl.f1960a)) {
            return e9.F1("Sun", new Object[0], null, null, 28);
        }
        if (this instanceof kl) {
            return ((vm) l12.f2387g.get(((kl) this).f1883a)).a();
        }
        throw new RuntimeException();
    }
}
