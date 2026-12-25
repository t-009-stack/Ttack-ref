package com.oxprobabillity.hardtack;

import android.animation.ValueAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class hl {

    /* renamed from: a, reason: collision with root package name */
    public final d9.x f1741a;

    /* renamed from: b, reason: collision with root package name */
    public final k2.j1 f1742b;

    /* renamed from: c, reason: collision with root package name */
    public final k2.j1 f1743c;

    /* renamed from: d, reason: collision with root package name */
    public final k2.j1 f1744d;
    public final k2.j1 e;

    /* renamed from: f, reason: collision with root package name */
    public final k2.j1 f1745f;

    /* renamed from: g, reason: collision with root package name */
    public final k2.j1 f1746g;

    /* renamed from: h, reason: collision with root package name */
    public final k2.g1 f1747h;

    /* renamed from: i, reason: collision with root package name */
    public final k2.e1 f1748i;

    /* renamed from: j, reason: collision with root package name */
    public final k2.j1 f1749j;

    /* renamed from: k, reason: collision with root package name */
    public final k2.f1 f1750k;

    /* renamed from: l, reason: collision with root package name */
    public double f1751l;

    /* renamed from: m, reason: collision with root package name */
    public double f1752m;

    /* renamed from: n, reason: collision with root package name */
    public c9 f1753n;

    /* renamed from: o, reason: collision with root package name */
    public double f1754o;

    /* renamed from: p, reason: collision with root package name */
    public double f1755p;

    /* renamed from: q, reason: collision with root package name */
    public double f1756q;

    /* renamed from: r, reason: collision with root package name */
    public double f1757r;

    /* renamed from: s, reason: collision with root package name */
    public double f1758s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1759t;

    /* renamed from: u, reason: collision with root package name */
    public d9.p1 f1760u;

    /* renamed from: v, reason: collision with root package name */
    public d9.p1 f1761v;

    /* renamed from: w, reason: collision with root package name */
    public Object f1762w;

    /* renamed from: x, reason: collision with root package name */
    public y7.u f1763x;

    public hl(d9.x xVar) {
        s8.j.f("scope", xVar);
        this.f1741a = xVar;
        this.f1742b = k2.s.x(null);
        cp cpVar = new cp(Math.cos(0.0d), -Math.sin(0.0d), 0.0d);
        cp cpVar2 = new cp(Math.sin(0.0d) * Math.cos(0.6108652381980153d), Math.cos(0.6108652381980153d) * Math.cos(0.0d), Math.sin(0.6108652381980153d));
        this.f1743c = k2.s.x(new bl(cpVar, cpVar.a(cpVar2), cpVar2, 62.0d, 0.5d, 0.42d));
        Boolean bool = Boolean.FALSE;
        this.f1744d = k2.s.x(bool);
        this.e = k2.s.x(null);
        this.f1745f = k2.s.x(null);
        this.f1746g = k2.s.x(bool);
        this.f1747h = new k2.g1(0);
        this.f1748i = new k2.e1(0.0d);
        this.f1749j = k2.s.x(null);
        this.f1750k = new k2.f1(0.0f);
        this.f1751l = 390.0d;
        this.f1752m = 800.0d;
        this.f1753n = new c9(0.14d, 0.17d, 0.72d, 0.45d);
        this.f1754o = 0.5d;
        this.f1755p = 0.42d;
        this.f1757r = 35.0d;
        this.f1759t = true;
        this.f1762w = d8.v.P;
    }

    public final void a(double d10) {
        double d11 = this.f1756q;
        double d12 = this.f1757r;
        double d13 = this.f1754o;
        double d14 = this.f1755p;
        double d15 = d11 * 0.017453292519943295d;
        double d16 = d12 * 0.017453292519943295d;
        cp cpVar = new cp(Math.cos(d15), -Math.sin(d15), 0.0d);
        cp cpVar2 = new cp(Math.cos(d16) * Math.sin(d15), Math.cos(d16) * Math.cos(d15), Math.sin(d16));
        this.f1743c.setValue(new bl(cpVar, cpVar.a(cpVar2), cpVar2, d10, d13, d14));
        n();
    }

    public final void b(cp cpVar, Double d10) {
        double d11;
        s8.j.f("to", cpVar);
        if (f()) {
            return;
        }
        d9.p1 p1Var = this.f1760u;
        if (p1Var != null) {
            p1Var.e(null);
        }
        double d12 = this.f1756q;
        double d13 = this.f1757r;
        double d14 = c().f1499d;
        wc wcVar = wc.f2330a;
        double d15 = d12 % 360.0d;
        if (d15 != 0.0d && Math.signum(d15) != Math.signum(360.0d)) {
            d15 += 360.0d;
        }
        double atan2 = (Math.atan2(cpVar.f1546a, cpVar.f1547b) / 0.017453292519943295d) % 360.0d;
        if (atan2 != 0.0d && Math.signum(atan2) != Math.signum(360.0d)) {
            atan2 += 360.0d;
        }
        double n9 = wc.n(d15, atan2);
        double j7 = f2.e.j(Math.asin(f2.e.j(cpVar.f1548c, -1.0d, 1.0d)) / 0.017453292519943295d, -20.0d, 89.0d);
        if (d10 != null) {
            d11 = d10.doubleValue();
        } else {
            d11 = d14;
        }
        this.f1760u = d9.z.r(this.f1741a, null, null, new gl(!ValueAnimator.areAnimatorsEnabled(), this, d12, n9, d13, j7, d14, d11, null), 3);
    }

    public final bl c() {
        return (bl) this.f1743c.getValue();
    }

    public final boolean d() {
        return ((Boolean) this.f1746g.getValue()).booleanValue();
    }

    public final il e() {
        return (il) this.f1742b.getValue();
    }

    public final boolean f() {
        return ((Boolean) this.f1744d.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0337, code lost:
    
        b(r6, java.lang.Double.valueOf(r13));
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x033e, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(int r48) {
        /*
            Method dump skipped, instructions count: 831
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.hl.g(int):void");
    }

    public final void h() {
        d9.p1 p1Var = this.f1760u;
        if (p1Var != null) {
            p1Var.e(null);
        }
        if (!f()) {
            return;
        }
        this.f1744d.setValue(Boolean.FALSE);
        cp cpVar = c().f1498c;
        double atan2 = (Math.atan2(cpVar.f1546a, cpVar.f1547b) / 0.017453292519943295d) % 360.0d;
        if (atan2 != 0.0d && Math.signum(atan2) != Math.signum(360.0d)) {
            atan2 += 360.0d;
        }
        this.f1756q = atan2;
        this.f1757r = f2.e.j(Math.asin(f2.e.j(c().f1498c.f1548c, -1.0d, 1.0d)) / 0.017453292519943295d, -30.0d, 89.0d);
        a(c().f1499d);
    }

    public final void i() {
        il e;
        pl plVar = (pl) this.f1749j.getValue();
        if (plVar == null || (e = e()) == null) {
            return;
        }
        d9.p1 p1Var = this.f1761v;
        h8.c cVar = null;
        if (p1Var != null) {
            p1Var.e(null);
        }
        this.f1761v = d9.z.r(this.f1741a, null, null, new b1.f(this, plVar, e, cVar, 10), 3);
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List, java.lang.Object] */
    public final pl j(cp cpVar, double d10, boolean z3) {
        double d11;
        double d12;
        double d13;
        il e = e();
        pl plVar = null;
        if (e == null) {
            return null;
        }
        c8.o oVar = xm.f2380i;
        xm l12 = e9.l1();
        cp R = e.f1800f.S().R(cpVar);
        double d14 = 0.017453292519943295d;
        double cos = Math.cos(d10 * 0.017453292519943295d);
        Iterator it = this.f1762w.iterator();
        double d15 = Double.MAX_VALUE;
        while (true) {
            d11 = d14;
            if (!it.hasNext()) {
                break;
            }
            el elVar = (el) it.next();
            double b10 = elVar.f1598b.b(cpVar);
            double d16 = elVar.f1599c;
            if (b10 > cos) {
                double max = (Math.max(0.0d, d16) * 0.12d) + ((Math.acos(Math.min(1.0d, b10)) / d11) / d10);
                if (max < d15) {
                    plVar = elVar.f1597a;
                    d15 = max;
                }
            }
            d14 = d11;
        }
        ArrayList arrayList = l12.f2382a;
        double[] dArr = l12.f2383b;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            double d17 = dArr[i10];
            if (z3) {
                d12 = 5.0d;
            } else {
                d12 = 3.6d;
            }
            if (d17 > d12) {
                break;
            }
            double b11 = ((cp) l12.f2382a.get(i10)).b(R);
            if (b11 > cos && (z3 || l12.e.get(Integer.valueOf(i10)) != null)) {
                double d18 = dArr[i10];
                if (b11 > cos) {
                    d13 = cos;
                    double max2 = (Math.max(0.0d, d18) * 0.12d) + ((Math.acos(Math.min(1.0d, b11)) / d11) / d10);
                    if (max2 < d15) {
                        plVar = new ml(i10);
                        d15 = max2;
                    }
                    i10++;
                    cos = d13;
                }
            }
            d13 = cos;
            i10++;
            cos = d13;
        }
        if (plVar == null && !z3) {
            double cos2 = Math.cos(0.13962634015954636d);
            Iterator it2 = l12.f2387g.iterator();
            int i11 = 0;
            while (it2.hasNext()) {
                int i12 = i11 + 1;
                ArrayList arrayList2 = ((vm) it2.next()).f2318f;
                int size2 = arrayList2.size();
                int i13 = 0;
                while (i13 < size2) {
                    Object obj = arrayList2.get(i13);
                    i13++;
                    double b12 = ((cp) obj).b(R);
                    if (b12 > cos2) {
                        plVar = new kl(i11);
                        cos2 = b12;
                    }
                }
                i11 = i12;
            }
            return plVar;
        }
        return plVar;
    }

    public final void k() {
        long currentTimeMillis = System.currentTimeMillis() + ((long) (this.f1750k.h() * 3600000.0d));
        y7.u uVar = this.f1763x;
        if (uVar == null) {
            return;
        }
        il ilVar = new il(currentTimeMillis, uVar);
        this.f1742b.setValue(ilVar);
        List K = z.c.K(new el(nl.f1960a, ilVar.a(ilVar.e(), 0.0d), -26.0d), new el(ll.f1909a, ilVar.b(), -12.0d));
        k8.b bVar = wi.Z;
        ArrayList arrayList = new ArrayList(d8.p.T(bVar, 10));
        c8.r rVar = new c8.r(4, bVar);
        while (rVar.hasNext()) {
            wi wiVar = (wi) rVar.next();
            c8.j g5 = ilVar.g(wiVar);
            arrayList.add(new el(new ol(wiVar), (cp) g5.P, ((Number) g5.Q).doubleValue()));
        }
        this.f1762w = d8.o.v0(K, arrayList);
        i();
        n();
    }

    public final void l(boolean z3) {
        this.f1746g.setValue(Boolean.valueOf(z3));
    }

    public final void m(pl plVar) {
        k2.j1 j1Var = this.f1749j;
        if (!s8.j.b(plVar, (pl) j1Var.getValue())) {
            j1Var.setValue(plVar);
            this.f1745f.setValue(null);
            i();
        }
    }

    public final void n() {
        pl j7 = j(c().f1498c, 4.0d, false);
        k2.j1 j1Var = this.e;
        if (!s8.j.b(j7, (pl) j1Var.getValue())) {
            j1Var.setValue(j7);
        }
    }
}
