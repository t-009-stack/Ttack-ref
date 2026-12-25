package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class jg {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f1827a;

    /* renamed from: b, reason: collision with root package name */
    public final cp f1828b;

    /* renamed from: c, reason: collision with root package name */
    public final cp f1829c;

    /* renamed from: d, reason: collision with root package name */
    public final List f1830d;
    public final List e;

    /* renamed from: f, reason: collision with root package name */
    public final List f1831f;

    /* renamed from: g, reason: collision with root package name */
    public final List f1832g;

    /* renamed from: h, reason: collision with root package name */
    public final List f1833h;

    /* JADX WARN: Multi-variable type inference failed */
    public jg(il ilVar) {
        boolean z3;
        cp cpVar;
        cp cpVar2;
        int i10;
        String F1;
        int i11;
        String F12;
        List K;
        String F13;
        a8.u0 u0Var = ilVar.f1800f;
        y7.u uVar = ilVar.f1797b;
        if (uVar.f10210a < 0.0d) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1827a = z3;
        c8.o oVar = xm.f2380i;
        xm l12 = e9.l1();
        double d10 = uVar.f10210a * 0.017453292519943295d;
        cp R = u0Var.R(l12.a("Polaris"));
        if (z3) {
            double d11 = -Math.cos(d10);
            cpVar = new cp(0.0d, 0.0d, -Math.sin(d10));
        } else {
            cpVar = new cp(0.0d, Math.cos(d10), Math.sin(d10));
        }
        if (z3) {
            cpVar2 = cpVar;
        } else {
            cpVar2 = R;
        }
        this.f1828b = cpVar2;
        double b10 = b(cpVar);
        double a12 = e9.a1(cpVar2) * 0.017453292519943295d;
        this.f1829c = new cp(Math.sin(a12), Math.cos(a12), 0.0d);
        if (z3) {
            i10 = 1;
            F1 = e9.F1("Go straight down to the horizon. That is south.", new Object[0], null, null, 28);
        } else {
            i10 = 1;
            F1 = e9.F1("Go straight down to the horizon. That is north.", new Object[0], null, null, 28);
        }
        List list = jb.f1817a;
        cp cpVar3 = z3;
        ig igVar = new ig(e2.a.j(F1, jb.c(), e9.F1("The spot is {0}° up, about the same as your latitude.", new Object[]{Integer.valueOf(u8.b.H(b10))}, null, null, 28)), z.c.K(cpVar2, cpVar3));
        d8.v vVar = d8.v.P;
        if (b10 < 8.0d) {
            cp R2 = u0Var.R(l12.a("Mintaka"));
            double b11 = b(R2);
            List K2 = z.c.K(R2, u0Var.R(l12.a("Alnilam")), u0Var.R(l12.a("Alnitak")));
            this.f1830d = z.c.J(K2);
            this.f1832g = z.c.J(new c8.j("Mintaka", R2));
            this.e = vVar;
            this.f1831f = vVar;
            if (b11 > 3.0d) {
                K = d8.o.w0(K2, new cp(R2.f1546a, R2.f1547b, 0.0d).g());
            } else {
                K = z.c.K(cpVar3, cpVar3.d(new cp(0.0d, 0.0d, 0.7d)).g());
            }
            ig igVar2 = new ig(e9.F1("You are close to the equator: the pole of the sky sits on the horizon. Use Orion's Belt instead, three stars in a row.", new Object[0], null, null, 28), K);
            String F14 = e9.F1("Mintaka, the first star of the Belt, rises due east and sets due west. ", new Object[0], null, null, 28);
            if (b11 > 3.0d) {
                F13 = e9.F1("Now it is {0}, {1}° up.", new Object[]{x5.w(e9.a1(R2)), Integer.valueOf(u8.b.H(b11))}, null, null, 28);
            } else {
                F13 = e9.F1("Now it is below the horizon. Come back later, or use the sun.", new Object[0], null, null, 28);
            }
            this.f1833h = z.c.K(igVar2, new ig(e2.a.i(F14, F13), K));
            return;
        }
        if (cpVar3 != 0) {
            cp R3 = u0Var.R(l12.a("Gacrux"));
            cp R4 = u0Var.R(l12.a("Acrux"));
            cp R5 = u0Var.R(l12.a("Mimosa"));
            cp R6 = u0Var.R(l12.a("Imai"));
            List K3 = z.c.K(u0Var.R(l12.a("Hadar")), u0Var.R(l12.a("Rigil Kentaurus")));
            List K4 = z.c.K(R3, R4);
            List K5 = z.c.K(R5, R6);
            List[] listArr = new List[3];
            listArr[0] = K4;
            listArr[i10] = K5;
            listArr[2] = K3;
            this.f1830d = z.c.K(listArr);
            this.e = z.c.K(R3, R4, cpVar2);
            this.f1831f = a(R3, R4, cpVar2);
            this.f1832g = z.c.K(new c8.j("Southern Cross", R3), new c8.j("Pointers", K3.get(i10)));
            if (b(R4) > 6.0d) {
                i11 = 0;
                F12 = e9.F1("Find the Southern Cross: four bright stars like a kite, with two bright Pointers beside it.", new Object[0], null, null, 28);
            } else {
                i11 = 0;
                F12 = e9.F1("The Southern Cross is very low now, near the horizon here.", new Object[0], null, null, 28);
            }
            this.f1833h = z.c.K(new ig(F12, d8.o.v0(z.c.K(R3, R4, R5, R6), K3)), new ig(e9.F1("Follow its long side from top to foot. Go on 4 and a half times its length. No star marks the spot.", new Object[i11], null, null, 28), z.c.K(R3, R4, cpVar2)), igVar);
            return;
        }
        List K6 = z.c.K("Alkaid", "Mizar", "Alioth", "Megrez", "Dubhe", "Merak", "Phecda", "Megrez");
        ArrayList arrayList = new ArrayList(d8.p.T(K6, 10));
        Iterator it = K6.iterator();
        while (it.hasNext()) {
            arrayList.add(u0Var.R(l12.a((String) it.next())));
        }
        cp cpVar4 = (cp) arrayList.get(4);
        cp cpVar5 = (cp) arrayList.get(5);
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            double b12 = b((cp) it2.next());
            while (it2.hasNext()) {
                b12 = Math.min(b12, b((cp) it2.next()));
            }
            if (b12 > 4.0d) {
                this.f1830d = z.c.J(arrayList);
                this.e = z.c.K(cpVar5, cpVar4, R);
                this.f1831f = a(cpVar5, cpVar4, R);
                this.f1832g = z.c.K(new c8.j("Merak", cpVar5), new c8.j("Dubhe", cpVar4), new c8.j("Polaris", R));
                this.f1833h = z.c.K(new ig(e9.F1("Find the Big Dipper: seven bright stars in the shape of a saucepan.", new Object[0], null, null, 28), arrayList), new ig(e9.F1("Follow the two stars at the front of the pan, Merak and Dubhe, about 5 times their distance. You reach Polaris, the North Star.", new Object[0], null, null, 28), z.c.K(cpVar5, cpVar4, R)), igVar);
                return;
            }
            cp R7 = u0Var.R(xm.f2381j);
            List K7 = z.c.K(u0Var.R(l12.a("Caph")), u0Var.R(l12.a("Shedar")), R7, u0Var.R(l12.a("Ruchbah")), u0Var.R(l12.a("Segin")));
            this.f1830d = z.c.J(K7);
            this.e = z.c.K(R7, R);
            this.f1831f = vVar;
            this.f1832g = z.c.K(new c8.j("Cassiopeia", R7), new c8.j("Polaris", R));
            this.f1833h = z.c.K(new ig(e9.F1("The Big Dipper is too low now. Find Cassiopeia instead: five bright stars like a W or M.", new Object[0], null, null, 28), K7), new ig(e9.F1("The middle of the W points roughly to Polaris, a medium bright star that stands alone.", new Object[0], null, null, 28), d8.o.w0(K7, R)), igVar);
            return;
        }
        throw new NoSuchElementException();
    }

    public static final List a(cp cpVar, cp cpVar2, cp cpVar3) {
        final double b12 = e9.b1(cpVar, cpVar2);
        final double b13 = e9.b1(cpVar2, cpVar3);
        return z8.j.M(z8.j.J(new o8.h(3, z8.j.I(Double.valueOf(b12), new na(b12, 1)), new r8.c() { // from class: com.oxprobabillity.hardtack.hg
            @Override // r8.c
            public final Object g(Object obj) {
                boolean z3;
                if (((Double) obj).doubleValue() < b13 - (b12 * 0.6d)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            }
        }), new b1.k0(20, cpVar2, cpVar3.c(cpVar2.e(cpVar2.b(cpVar3))).g())));
    }

    public static final double b(cp cpVar) {
        s8.j.f("v", cpVar);
        return Math.asin(f2.e.j(cpVar.f1548c, -1.0d, 1.0d)) / 0.017453292519943295d;
    }
}
