package com.oxprobabillity.hardtack;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class jl {

    /* renamed from: a, reason: collision with root package name */
    public final h3.e f1839a;

    /* renamed from: b, reason: collision with root package name */
    public final hl f1840b;

    /* renamed from: c, reason: collision with root package name */
    public final il f1841c;

    /* renamed from: d, reason: collision with root package name */
    public final dl f1842d;
    public final i4.n0 e;

    /* renamed from: f, reason: collision with root package name */
    public final long f1843f;

    /* renamed from: g, reason: collision with root package name */
    public final bl f1844g;

    /* renamed from: h, reason: collision with root package name */
    public final float f1845h;

    /* renamed from: i, reason: collision with root package name */
    public final float f1846i;

    /* renamed from: j, reason: collision with root package name */
    public final float f1847j;

    /* renamed from: k, reason: collision with root package name */
    public final lb f1848k;

    /* renamed from: l, reason: collision with root package name */
    public final lb f1849l;

    /* renamed from: m, reason: collision with root package name */
    public final double f1850m;

    /* renamed from: n, reason: collision with root package name */
    public final long f1851n;

    /* renamed from: o, reason: collision with root package name */
    public final double f1852o;

    /* renamed from: p, reason: collision with root package name */
    public final pl f1853p;

    /* renamed from: q, reason: collision with root package name */
    public final Integer f1854q;

    /* renamed from: r, reason: collision with root package name */
    public final jg f1855r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f1856s;

    public jl(h3.e eVar, hl hlVar, il ilVar, dl dlVar, i4.n0 n0Var, float f10, long j7) {
        Integer num;
        s8.j.f("g", eVar);
        s8.j.f("s", dlVar);
        s8.j.f("texts", n0Var);
        this.f1839a = eVar;
        this.f1840b = hlVar;
        this.f1841c = ilVar;
        this.f1842d = dlVar;
        this.e = n0Var;
        this.f1843f = j7;
        bl c10 = hlVar.c();
        this.f1844g = c10;
        float b10 = eVar.b();
        this.f1845h = b10;
        float intBitsToFloat = Float.intBitsToFloat((int) (eVar.c() >> 32)) / b10;
        this.f1846i = intBitsToFloat;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (eVar.c() & 4294967295L)) / b10;
        this.f1847j = intBitsToFloat2;
        double d10 = intBitsToFloat;
        double d11 = intBitsToFloat2;
        this.f1848k = new lb(c10, d10, d11, ilVar.f1800f);
        lb lbVar = new lb(c10, d10, d11, null);
        this.f1849l = lbVar;
        this.f1850m = lbVar.f1899d;
        this.f1851n = (Float.floatToRawIntBits((float) (d10 * c10.e)) << 32) | (Float.floatToRawIntBits((float) (d11 * c10.f1500f)) & 4294967295L);
        this.f1852o = 62 / c10.f1499d;
        this.f1853p = (pl) hlVar.f1749j.getValue();
        if (hlVar.d()) {
            num = Integer.valueOf(hlVar.f1747h.h());
        } else {
            num = null;
        }
        this.f1854q = num;
        this.f1855r = hlVar.d() ? new jg(ilVar) : null;
        this.f1856s = z.c.a(new e3.c(0.0f, 0.0f, intBitsToFloat, f10 - 2));
    }

    public static final long d(jl jlVar, double d10, double d11, double d12, double d13) {
        long j7 = jlVar.f1851n;
        double d14 = jlVar.f1850m;
        float intBitsToFloat = (float) ((((d10 * d12) - (d11 * d13)) * d14) + Float.intBitsToFloat((int) (j7 >> 32)));
        float intBitsToFloat2 = (float) (Float.intBitsToFloat((int) (j7 & 4294967295L)) - (((d10 * d13) + (d11 * d12)) * d14));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public static final void i(jl jlVar, cp cpVar, cp cpVar2, h3.i iVar) {
        f3.i a10 = f3.l.a();
        boolean z3 = false;
        for (int i10 = 0; i10 < 25; i10++) {
            double d10 = i10 / 24.0d;
            e3.b a11 = jlVar.f1849l.a(cpVar.e(1 - d10).d(cpVar2.e(d10)).g());
            if (a11 == null) {
                z3 = false;
            } else {
                long j7 = a11.f3041a;
                if (z3) {
                    a10.f(Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat((int) (j7 & 4294967295L)));
                } else {
                    a10.g(Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat((int) (j7 & 4294967295L)));
                    z3 = true;
                }
            }
        }
        h3.e.S(jlVar.f1839a, a10, jm.f1859c, iVar, 52);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.List, java.lang.Object] */
    public final void a() {
        hl hlVar;
        Iterator it;
        long j7;
        int i10;
        hl hlVar2 = this.f1840b;
        Iterator it2 = hlVar2.f1762w.iterator();
        while (it2.hasNext()) {
            el elVar = (el) it2.next();
            e3.b d10 = this.f1849l.d(elVar.f1598b);
            if (d10 != null) {
                long j9 = d10.f3041a;
                pl plVar = elVar.f1597a;
                boolean equals = plVar.equals(ll.f1909a);
                h3.e eVar = this.f1839a;
                double d11 = this.f1850m;
                if (equals) {
                    float max = (float) Math.max(11.0d, d11 * 0.004537856055185257d);
                    cp cpVar = ((el) hlVar2.f1762w.get(0)).f1598b;
                    cp cpVar2 = elVar.f1598b;
                    cp c10 = cpVar.c(cpVar2.e(cpVar.b(cpVar2)));
                    bl blVar = this.f1844g;
                    double atan2 = Math.atan2(-blVar.f1497b.b(c10), blVar.f1496a.b(c10));
                    double cos = Math.cos(this.f1841c.c() * 0.017453292519943295d);
                    h3.e.g0(this.f1839a, f3.y.d(4281019434L), max, j9, null, 0, 120);
                    f3.i a10 = f3.l.a();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= 41) {
                            break;
                        }
                        double d12 = ((i11 / 40.0d) * 3.141592653589793d) - 1.5707963267948966d;
                        hl hlVar3 = hlVar2;
                        Iterator it3 = it2;
                        double d13 = max;
                        float cos2 = (float) (Math.cos(d12) * d13);
                        float sin = (float) (Math.sin(d12) * d13);
                        if (i11 == 0) {
                            a10.g(cos2, sin);
                        } else {
                            a10.f(cos2, sin);
                        }
                        i11++;
                        hlVar2 = hlVar3;
                        it2 = it3;
                    }
                    hlVar = hlVar2;
                    it = it2;
                    int i12 = 0;
                    for (i10 = 41; i12 < i10; i10 = 41) {
                        double d14 = 1.5707963267948966d - ((i12 / 40.0d) * 3.141592653589793d);
                        double d15 = max;
                        a10 = a10;
                        a10.f((float) (Math.cos(d14) * cos * d15), (float) (Math.sin(d14) * d15));
                        i12++;
                    }
                    a10.d();
                    a8.u0 G = eVar.G();
                    long u10 = G.u();
                    G.n().m();
                    try {
                        h3.c cVar = (h3.c) G.R;
                        cVar.x(Float.intBitsToFloat((int) (j9 >> 32)), Float.intBitsToFloat((int) (j9 & 4294967295L)));
                        cVar.s((float) (atan2 / 0.017453292519943295d), 0L);
                        h3.e.S(eVar, a10, f3.y.d(4294373858L), null, 60);
                    } finally {
                        a1.a.s(G, u10);
                    }
                } else {
                    hlVar = hlVar2;
                    it = it2;
                    boolean equals2 = plVar.equals(nl.f1960a);
                    dl dlVar = this.f1842d;
                    if (equals2) {
                        float max2 = (float) Math.max(14.0d, d11 * 0.00471238898038469d);
                        this.f1842d.b(f3.b.a(eVar.G().n()), dlVar.f1572a, Float.intBitsToFloat((int) (j9 >> 32)), Float.intBitsToFloat((int) (j9 & 4294967295L)), 4 * max2, 1.0d);
                        h3.e.g0(this.f1839a, f3.y.d(4294959242L), max2, j9, null, 0, 120);
                    } else {
                        float max3 = (float) Math.max(2.8d, 4.4d - (elVar.f1599c * 0.55d));
                        this.f1842d.b(f3.b.a(eVar.G().n()), dlVar.f1572a, Float.intBitsToFloat((int) (j9 >> 32)), Float.intBitsToFloat((int) (j9 & 4294967295L)), 4 * max3, 0.55d);
                        if (plVar.equals(new ol(wi.W))) {
                            j7 = 4294941291L;
                        } else if (plVar.equals(new ol(wi.X))) {
                            j7 = 4294105504L;
                        } else {
                            j7 = 4294964959L;
                        }
                        h3.e.g0(this.f1839a, f3.y.d(j7), max3, j9, null, 0, 120);
                    }
                }
                hlVar2 = hlVar;
                it2 = it;
            }
        }
    }

    public final void b() {
        dl dlVar;
        float f10;
        Paint paint;
        boolean z3;
        boolean z10;
        Iterator it = z.c.K(Boolean.FALSE, Boolean.TRUE).iterator();
        while (it.hasNext()) {
            boolean booleanValue = ((Boolean) it.next()).booleanValue();
            c8.o oVar = xm.f2380i;
            Iterator it2 = e9.l1().f2387g.iterator();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                boolean hasNext = it2.hasNext();
                dlVar = this.f1842d;
                if (!hasNext) {
                    break;
                }
                int i12 = i10 + 1;
                vm vmVar = (vm) it2.next();
                if (s8.j.b(this.f1853p, new kl(i10)) == booleanValue) {
                    ArrayList arrayList = vmVar.e;
                    int size = arrayList.size();
                    int i13 = 0;
                    while (i13 < size) {
                        Object obj = arrayList.get(i13);
                        i13++;
                        float f11 = 0.0f;
                        float f12 = 0.0f;
                        boolean z11 = false;
                        boolean z12 = false;
                        for (cp cpVar : (List) obj) {
                            Iterator it3 = it;
                            lb lbVar = this.f1848k;
                            boolean b10 = lbVar.b(cpVar);
                            boolean z13 = booleanValue;
                            if (b10 && lbVar.c(40.0f)) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!z11 || !b10 || (!z12 && !z3)) {
                                z10 = z3;
                            } else {
                                int i14 = i11 + 4;
                                float[] fArr = dlVar.f1579i;
                                z10 = z3;
                                if (i14 > fArr.length) {
                                    float[] copyOf = Arrays.copyOf(fArr, i11 * 2);
                                    s8.j.e("copyOf(...)", copyOf);
                                    dlVar.f1579i = copyOf;
                                }
                                float[] fArr2 = dlVar.f1579i;
                                fArr2[i11] = f11;
                                fArr2[i11 + 1] = f12;
                                fArr2[i11 + 2] = lbVar.f1903i;
                                fArr2[i11 + 3] = lbVar.f1904j;
                                i11 = i14;
                            }
                            f11 = lbVar.f1903i;
                            f12 = lbVar.f1904j;
                            z11 = b10;
                            it = it3;
                            booleanValue = z13;
                            z12 = z10;
                        }
                    }
                }
                i10 = i12;
            }
            Iterator it4 = it;
            boolean z14 = booleanValue;
            Paint paint2 = dlVar.f1577g;
            long j7 = jm.f1858b;
            if (this.f1854q != null) {
                f10 = 0.28f;
            } else {
                f10 = 0.5f;
            }
            paint2.setColor(f3.y.x(f3.s.b(f10, j7)));
            Canvas a10 = f3.b.a(this.f1839a.G().n());
            float[] fArr3 = dlVar.f1579i;
            if (z14) {
                paint = dlVar.f1578h;
            } else {
                paint = dlVar.f1577g;
            }
            a10.drawLines(fArr3, 0, i11, paint);
            it = it4;
        }
    }

    public final void c() {
        f3.i iVar;
        double d10;
        bl blVar = this.f1844g;
        double d11 = blVar.f1496a.f1548c;
        double d12 = blVar.f1497b.f1548c;
        double d13 = blVar.f1498c.f1548c;
        double hypot = Math.hypot(d11, d12);
        float f10 = this.f1846i;
        double d14 = f10;
        float f11 = this.f1847j;
        double d15 = f11;
        double hypot2 = (float) Math.hypot(d14, d15);
        double d16 = this.f1850m;
        double d17 = hypot2 / d16;
        long d18 = f3.y.d(3759411725L);
        long b10 = f3.s.b(0.8f, jm.f1859c);
        int i10 = 1;
        if (d13 * d13 * d17 * d17 < 3 * hypot * hypot) {
            double d19 = d11 / hypot;
            double d20 = d12 / hypot;
            f3.i a10 = f3.l.a();
            int i11 = 0;
            while (true) {
                double d21 = (((i11 * 2.0d) / 64) - i10) * d17;
                double d22 = 4;
                double d23 = d22 - (d21 * d21);
                d10 = d19;
                long d24 = d(this, d10, d20, (((-2) * d13) * d23) / (Math.sqrt((((d22 * d13) * d13) * d23) + ((16 * hypot) * hypot)) + (d22 * hypot)), d21);
                if (i11 == 0) {
                    a10.g(Float.intBitsToFloat((int) (d24 >> 32)), Float.intBitsToFloat((int) (d24 & 4294967295L)));
                } else {
                    a10.f(Float.intBitsToFloat((int) (d24 >> 32)), Float.intBitsToFloat((int) (d24 & 4294967295L)));
                }
                if (i11 == 64) {
                    break;
                }
                i11++;
                d19 = d10;
                i10 = 1;
            }
            f3.i a11 = f3.l.a();
            f3.i.a(a11, a10);
            Iterator it = z.c.K(Double.valueOf(d17), Double.valueOf(-d17)).iterator();
            while (it.hasNext()) {
                long d25 = d(this, d10, d20, (-3) * d17, ((Number) it.next()).doubleValue());
                a11.f(Float.intBitsToFloat((int) (d25 >> 32)), Float.intBitsToFloat((int) (d25 & 4294967295L)));
            }
            a11.d();
            h3.e.S(this.f1839a, a11, d18, null, 60);
            h3.e.S(this.f1839a, a10, b10, new h3.i(1.5f, 0.0f, 0, 0, null, 30), 52);
            return;
        }
        double d26 = 2;
        float abs = (float) ((d26 / Math.abs(d13)) * d16);
        long j7 = this.f1851n;
        float intBitsToFloat = (float) (Float.intBitsToFloat((int) (j7 >> 32)) + (((d11 * d26) / d13) * d16));
        float intBitsToFloat2 = (float) (Float.intBitsToFloat((int) (j7 & 4294967295L)) - (((d12 * d26) / d13) * d16));
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
        if (e3.b.d(e3.b.e(floatToRawIntBits, j7)) + ((float) Math.hypot(d14, d15)) < abs) {
            if (d13 < 0.0d) {
                h3.e.k(this.f1839a, d18, (Float.floatToRawIntBits(f10) << 32) | (Float.floatToRawIntBits(f11) & 4294967295L), 0.0f, 122);
                return;
            }
            return;
        }
        f3.i a12 = f3.l.a();
        int i12 = (int) (floatToRawIntBits >> 32);
        float intBitsToFloat3 = Float.intBitsToFloat(i12) - abs;
        int i13 = (int) (floatToRawIntBits & 4294967295L);
        float intBitsToFloat4 = Float.intBitsToFloat(i13) - abs;
        float intBitsToFloat5 = Float.intBitsToFloat(i12) + abs;
        float intBitsToFloat6 = Float.intBitsToFloat(i13) + abs;
        f3.h0 h0Var = f3.h0.P;
        if (a12.f3538b == null) {
            a12.f3538b = new RectF();
        }
        RectF rectF = a12.f3538b;
        s8.j.c(rectF);
        rectF.set(intBitsToFloat3, intBitsToFloat4, intBitsToFloat5, intBitsToFloat6);
        Path path = a12.f3537a;
        RectF rectF2 = a12.f3538b;
        s8.j.c(rectF2);
        path.addOval(rectF2, f3.l.b(h0Var));
        if (d13 > 0.0d) {
            f3.i a13 = f3.l.a();
            a13.j(1);
            f3.i.b(a13, new e3.c(0.0f, 0.0f, f10, f11));
            f3.i.a(a13, a12);
            h3.e.S(this.f1839a, a13, d18, null, 60);
            iVar = a12;
        } else {
            iVar = a12;
            h3.e.S(this.f1839a, iVar, d18, null, 60);
        }
        h3.e.S(this.f1839a, iVar, b10, new h3.i(1.5f, 0.0f, 0, 0, null, 30), 52);
    }

    public final void e() {
        cp cpVar;
        List list;
        int i10;
        long j7;
        e3.b d10;
        long j9 = this.f1851n;
        il ilVar = this.f1841c;
        pl plVar = this.f1853p;
        if (plVar != null && !(plVar instanceof kl) && (d10 = this.f1849l.d(plVar.b(ilVar))) != null) {
            h3.e.g0(this.f1839a, jm.f1859c, 19.0f, d10.f3041a, new h3.i(2.0f, 0.0f, 0, 0, null, 30), 0, 104);
        }
        if (!this.f1840b.f()) {
            return;
        }
        if (plVar == null || (cpVar = plVar.b(ilVar)) == null) {
            jg jgVar = this.f1855r;
            if (jgVar != null && (list = jgVar.f1833h) != null) {
                Integer num = this.f1854q;
                if (num != null) {
                    i10 = num.intValue();
                } else {
                    i10 = 0;
                }
                ig igVar = (ig) d8.o.k0(list, i10);
                if (igVar != null) {
                    Iterator it = igVar.f1786b.iterator();
                    if (it.hasNext()) {
                        Object next = it.next();
                        while (it.hasNext()) {
                            next = ((cp) next).d((cp) it.next());
                        }
                        cp cpVar2 = (cp) next;
                        if (cpVar2 != null) {
                            cpVar = cpVar2.g();
                        }
                    } else {
                        throw new UnsupportedOperationException("Empty collection can't be reduced.");
                    }
                }
            }
            cpVar = null;
        }
        if (cpVar != null) {
            bl blVar = this.f1844g;
            if (cpVar.b(blVar.f1498c) < Math.cos((blVar.f1499d / 5) * 0.017453292519943295d)) {
                double atan2 = Math.atan2(blVar.f1497b.b(cpVar), blVar.f1496a.b(cpVar));
                double min = Math.min(this.f1846i, this.f1847j) * 0.3d;
                f3.i a10 = f3.l.a();
                a10.g(18.0f, 0.0f);
                a10.f(-12.0f, -15.0f);
                a10.f(-5.0f, 0.0f);
                a10.f(-12.0f, 15.0f);
                a10.d();
                h3.e eVar = this.f1839a;
                a8.u0 G = eVar.G();
                long u10 = G.u();
                G.n().m();
                try {
                    h3.c cVar = (h3.c) G.R;
                    cVar.x((float) ((Math.cos(atan2) * min) + Float.intBitsToFloat((int) (j9 >> 32))), (float) (Float.intBitsToFloat((int) (j9 & 4294967295L)) - (Math.sin(atan2) * min)));
                    cVar.s((float) ((-atan2) / 0.017453292519943295d), 0L);
                    j7 = u10;
                    try {
                        h3.e.S(eVar, a10, jm.f1859c, null, 60);
                        a1.a.s(G, j7);
                    } catch (Throwable th) {
                        th = th;
                        a1.a.s(G, j7);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j7 = u10;
                }
            }
        }
        h3.e.g0(this.f1839a, f3.s.b(0.55f, jm.f1857a), 34.0f, this.f1851n, new h3.i(1.5f, 0.0f, 0, 0, f3.i0.a(new float[]{5.0f, 5.0f}), 14), 0, 104);
    }

    public final void f(String str, long j7, i4.p0 p0Var, long j9, float f10, boolean z3) {
        float f11;
        int i10;
        i4.l0 l0Var;
        float intBitsToFloat;
        i4.l0 l0Var2;
        float f12 = this.f1846i;
        if (!z3) {
            int i11 = (int) (j7 >> 32);
            if (Float.intBitsToFloat(i11) <= 0.0f || Float.intBitsToFloat(i11) >= f12) {
                return;
            }
        }
        i4.p0 a10 = i4.p0.a(p0Var, j9, 0L, null, null, 0L, null, 0, 0, 0L, null, 16777214);
        int i12 = 0;
        long b10 = u4.b.b(0, 0, 15);
        i4.n0 n0Var = this.e;
        u4.m mVar = n0Var.f4774c;
        u4.c cVar = n0Var.f4773b;
        m4.o oVar = n0Var.f4772a;
        i4.g gVar = new i4.g(str);
        a8.u0 u0Var = n0Var.f4775d;
        d8.v vVar = d8.v.P;
        i4.k0 k0Var = new i4.k0(gVar, a10, vVar, 1, true, 1, cVar, mVar, oVar, b10);
        i4.l0 l0Var3 = null;
        if (u0Var != null) {
            i4.j jVar = new i4.j(k0Var);
            f11 = 0.0f;
            y0.s sVar = (y0.s) u0Var.R;
            if (sVar != null) {
                l0Var2 = (i4.l0) sVar.a(jVar);
            } else if (s8.j.b((i4.j) u0Var.Q, jVar)) {
                l0Var2 = (i4.l0) u0Var.S;
            }
            if (l0Var2 != null && !l0Var2.f4762b.f4779a.b()) {
                l0Var3 = l0Var2;
            }
        } else {
            f11 = 0.0f;
        }
        if (l0Var3 != null) {
            l0Var = new i4.l0(k0Var, l0Var3.f4762b, u4.b.d(b10, (((int) Math.ceil(r1.f4782d)) << 32) | (((int) Math.ceil(r1.e)) & 4294967295L)));
        } else {
            cc.a aVar = new cc.a(gVar, i4.f0.h(a10, mVar), vVar, cVar, oVar);
            int j10 = u4.a.j(b10);
            if (u4.a.d(b10)) {
                i10 = u4.a.h(b10);
            } else {
                i10 = Integer.MAX_VALUE;
            }
            if (j10 != i10) {
                i10 = f2.e.l((int) Math.ceil(aVar.c()), j10, i10);
            }
            i4.l0 l0Var4 = new i4.l0(k0Var, new i4.p(aVar, f2.e.w(0, i10, 0, u4.a.g(b10)), 1, 1), u4.b.d(b10, (((int) Math.ceil(r13.e)) & 4294967295L) | (((int) Math.ceil(r13.f4782d)) << 32)));
            if (u0Var != null) {
                y0.s sVar2 = (y0.s) u0Var.R;
                if (sVar2 != null) {
                    sVar2.b(new i4.j(k0Var), l0Var4);
                } else {
                    u0Var.Q = new i4.j(k0Var);
                    u0Var.S = l0Var4;
                }
            }
            l0Var = l0Var4;
        }
        long j11 = l0Var.f4763c;
        float f13 = (int) (j11 >> 32);
        float f14 = this.f1845h;
        float f15 = f13 / f14;
        float f16 = (int) (j11 & 4294967295L);
        float f17 = f16 / f14;
        int i13 = (int) (j7 >> 32);
        if (Float.intBitsToFloat(i13) >= f11 && Float.intBitsToFloat(i13) <= f12) {
            intBitsToFloat = f2.e.k(Float.intBitsToFloat(i13) - (f15 / 2), 6.0f, Math.max(6.0f, (f12 - f15) - 6));
        } else {
            intBitsToFloat = Float.intBitsToFloat(i13) - (f15 / 2);
        }
        float intBitsToFloat2 = (Float.intBitsToFloat((int) (j7 & 4294967295L)) + f10) - (f17 / 2);
        e3.c a11 = g0.d.a((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), (Float.floatToRawIntBits(f15) << 32) | (Float.floatToRawIntBits(f17) & 4294967295L));
        float f18 = a11.f3043b;
        float f19 = a11.f3042a;
        ArrayList arrayList = this.f1856s;
        if (!z3 && (arrayList == null || !arrayList.isEmpty())) {
            int size = arrayList.size();
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                if (((e3.c) obj).h(a11)) {
                    return;
                }
            }
        }
        float f20 = 4;
        float f21 = 1;
        arrayList.add(new e3.c(f19 - f20, f18 - f21, a11.f3044c + f20, a11.f3045d + f21));
        float f22 = f18 * f14;
        long floatToRawIntBits = (Float.floatToRawIntBits(f19 * f14) << 32) | (Float.floatToRawIntBits(f22) & 4294967295L);
        long j12 = f3.s.f3586g;
        i4.k0 k0Var2 = l0Var.f4761a;
        i4.g0 g0Var = k0Var2.f4751b.f4787a;
        f3.n0 n0Var2 = g0Var.f4737n;
        t4.l lVar = g0Var.f4736m;
        h3.f fVar = g0Var.f4739p;
        h3.e eVar = this.f1839a;
        a8.u0 G = eVar.G();
        long u10 = G.u();
        G.n().m();
        try {
            h3.c cVar2 = (h3.c) G.R;
            cVar2.x(Float.intBitsToFloat((int) (floatToRawIntBits >> 32)), Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)));
            if (l0Var.e() && k0Var2.f4754f != 3) {
                ((a8.u0) cVar2.Q).n().h(0.0f, 0.0f, f13, f16, 1);
            }
            i4.p0 p0Var2 = k0Var2.f4751b;
            f3.p b11 = p0Var2.f4787a.f4725a.b();
            i4.p pVar = l0Var.f4762b;
            float f23 = Float.NaN;
            if (b11 != null && j12 == 16) {
                f3.r n9 = eVar.G().n();
                if (Float.isNaN(Float.NaN)) {
                    f23 = p0Var2.f4787a.f4725a.c();
                }
                pVar.j(n9, b11, f23, n0Var2, lVar, fVar);
            } else {
                f3.r n10 = eVar.G().n();
                if (j12 == 16) {
                    j12 = p0Var2.b();
                }
                pVar.i(n10, f2.b.y(Float.NaN, j12), n0Var2, lVar, fVar);
            }
            a1.a.s(G, u10);
        } catch (Throwable th) {
            a1.a.s(G, u10);
            throw th;
        }
    }

    public final void g() {
        int i10;
        float f10;
        lb lbVar;
        int i11;
        double d10;
        jl jlVar = this;
        c8.o oVar = xm.f2380i;
        xm l12 = e9.l1();
        double d11 = jlVar.f1852o;
        double min = Math.min(6.0d, ((Math.log(Math.max(0.6d, d11)) / u8.a.f8795a) * 1.6d) + 4.9d);
        double min2 = Math.min(1.6d, Math.sqrt(d11));
        Canvas a10 = f3.b.a(jlVar.f1839a.G().n());
        int size = l12.f2382a.size();
        int i12 = 0;
        while (i12 < size) {
            double d12 = l12.f2383b[i12];
            if (d12 <= min) {
                cp cpVar = (cp) l12.f2382a.get(i12);
                lb lbVar2 = jlVar.f1848k;
                if (!lbVar2.b(cpVar) || !lbVar2.c(40.0f)) {
                    i10 = i12;
                } else {
                    float max = (float) Math.max(0.8d, (4.3d - (0.7d * d12)) * min2);
                    int i13 = i12;
                    dl dlVar = jlVar.f1842d;
                    if (d12 < 2.2d) {
                        Bitmap bitmap = dlVar.f1572a;
                        float f11 = lbVar2.f1903i;
                        float f12 = lbVar2.f1904j;
                        float f13 = 4.5f * max;
                        if (d12 < 1.3d) {
                            d10 = 0.55d;
                        } else {
                            d10 = 0.3d;
                        }
                        i10 = i13;
                        lbVar = lbVar2;
                        f10 = max;
                        dlVar.b(a10, bitmap, f11, f12, f13, d10);
                    } else {
                        f10 = max;
                        lbVar = lbVar2;
                        i10 = i13;
                    }
                    float f14 = lbVar.f1903i;
                    float f15 = lbVar.f1904j;
                    ArrayList arrayList = dlVar.f1576f;
                    int i14 = l12.f2384c[i10] * 4;
                    if (d12 < 3.0d) {
                        i11 = 0;
                    } else if (d12 < 4.0d) {
                        i11 = 1;
                    } else if (d12 < 5.0d) {
                        i11 = 2;
                    } else {
                        i11 = 3;
                    }
                    a10.drawCircle(f14, f15, f10, (Paint) arrayList.get(i14 + i11));
                }
                i12 = i10 + 1;
                jlVar = this;
            } else {
                return;
            }
        }
    }

    public final void h(jg jgVar) {
        lb lbVar;
        int i10;
        Integer num = this.f1854q;
        if (num != null) {
            int intValue = num.intValue();
            List list = jgVar.f1830d;
            List list2 = jgVar.e;
            cp cpVar = jgVar.f1828b;
            Iterator it = list.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                lbVar = this.f1849l;
                if (!hasNext) {
                    break;
                }
                List list3 = (List) it.next();
                for (c8.j jVar : d8.o.M0(list3)) {
                    i(this, (cp) jVar.P, (cp) jVar.Q, new h3.i(2.5f, 0.0f, 1, 0, null, 26));
                }
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    e3.b a10 = lbVar.a((cp) it2.next());
                    if (a10 != null) {
                        h3.e.g0(this.f1839a, jm.f1859c, 4.0f, a10.f3041a, null, 0, 120);
                    }
                }
            }
            if (!list2.isEmpty() && (i10 = intValue + 1) >= 2) {
                i(this, (cp) list2.get(list2.size() - 2), cpVar, new h3.i(2.0f, 0.0f, 0, 0, f3.i0.a(new float[]{8.0f, 6.0f}), 14));
                Iterator it3 = jgVar.f1831f.iterator();
                while (it3.hasNext()) {
                    e3.b a11 = lbVar.a((cp) it3.next());
                    if (a11 != null) {
                        h3.e.g0(this.f1839a, jm.f1859c, 3.5f, a11.f3041a, null, 0, 120);
                    }
                }
                e3.b a12 = lbVar.a(cpVar);
                if (a12 != null) {
                    h3.e.g0(this.f1839a, jm.f1859c, 13.0f, a12.f3041a, new h3.i(2.5f, 0.0f, 0, 0, null, 30), 0, 104);
                }
                if (i10 >= 3) {
                    i(this, cpVar, jgVar.f1829c, new h3.i(3.0f, 0.0f, 0, 0, f3.i0.a(new float[]{3.0f, 6.0f}), 14));
                }
            }
        }
    }
}
