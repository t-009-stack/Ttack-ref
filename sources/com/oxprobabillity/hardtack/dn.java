package com.oxprobabillity.hardtack;

import android.icu.util.MeasureUnit;
import java.text.NumberFormat;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class dn {

    /* renamed from: a, reason: collision with root package name */
    public static final List f1580a = z.c.K(new c8.j("Distance", z.c.K(new ef("Kilometers", 1000.0d, MeasureUnit.KILOMETER, 8), new ef("Miles", 1609.344d, MeasureUnit.MILE, 8), new ef("Meters", 1.0d, MeasureUnit.METER, 8), new ef("Feet", 0.3048d, MeasureUnit.FOOT, 8), new ef("Centimeters", 0.01d, MeasureUnit.CENTIMETER, 8), new ef("Inches", 0.0254d, MeasureUnit.INCH, 8), new ef("Nautical miles", 1852.0d, MeasureUnit.NAUTICAL_MILE, 8))), new c8.j("Volume", z.c.K(new ef("Liters", 1.0d, MeasureUnit.LITER, 8), new ef("US gallons", 3.785411784d, MeasureUnit.GALLON, 8), new ef("Milliliters", 0.001d, MeasureUnit.MILLILITER, 8), new ef("US cups", 0.2365882365d, MeasureUnit.CUP, 8), new ef("US teaspoons", 0.00492892159375d, MeasureUnit.TEASPOON, 8), new ef("US fluid ounces", 0.0295735295625d, MeasureUnit.FLUID_OUNCE, 8))), new c8.j("Weight", z.c.K(new ef("Kilograms", 1.0d, MeasureUnit.KILOGRAM, 8), new ef("Pounds", 0.45359237d, MeasureUnit.POUND, 8), new ef("Grams", 0.001d, MeasureUnit.GRAM, 8), new ef("Ounces", 0.028349523125d, MeasureUnit.OUNCE, 8))), new c8.j("Heat", z.c.K(new ef("Celsius", 1.0d, MeasureUnit.CELSIUS, 8), new ef("Fahrenheit", 0.5555555555555556d, MeasureUnit.FAHRENHEIT, -17.77777777777778d), new ef("Kelvin", 1.0d, MeasureUnit.KELVIN, -273.15d))), new c8.j("Pressure", z.c.K(new ef("Hectopascals", 1.0d, MeasureUnit.HECTOPASCAL, 8), new ef("Bar", 1000.0d, (MeasureUnit) null, 12), new ef("Pounds per square inch", 68.9475729317831d, MeasureUnit.POUND_PER_SQUARE_INCH, 8), new ef("Inches of mercury", 33.8638866667d, MeasureUnit.INCH_HG, 8))), new c8.j("Energy", z.c.K(new ef("Kilowatt-hours", 3600000.0d, MeasureUnit.KILOWATT_HOUR, 8), new ef("Kilojoules", 1000.0d, MeasureUnit.KILOJOULE, 8), new ef("Kilocalories", 4184.0d, MeasureUnit.KILOCALORIE, 8))));

    public static final void a(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(-2086581684);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar2 = rVar;
            w5.O(sn.f2189i0, 0.0f, null, x5.Q, rVar2, 3078, 6);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new xk(i10, 4);
        }
    }

    public static final void b(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(-1990041194);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = k2.s.x(null);
                rVar.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            rVar2 = rVar;
            w5.O(sn.f2188h0, 0.0f, null, s2.i.c(1302357181, new n3(4, z0Var, false), rVar), rVar2, 3078, 6);
            hn hnVar = (hn) z0Var.getValue();
            if (hnVar == null) {
                rVar2.c0(-1881942976);
            } else {
                rVar2.c0(-1881942975);
                Object Q2 = rVar2.Q();
                if (Q2 == fVar) {
                    Q2 = new lg(z0Var, 24);
                    rVar2.m0(Q2);
                }
                d(hnVar, (r8.a) Q2, rVar2, 48);
            }
            rVar2.q(false);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new xk(i10, 5);
        }
    }

    public static final double c(double d10) {
        if (d10 < 10.0d) {
            return Math.round(d10 * 10) / 10.0d;
        }
        return Math.floor(d10);
    }

    public static final void d(hn hnVar, r8.a aVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(1526752711);
        if (rVar.i(hnVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        if ((i12 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            w5.D(aVar, false, s2.i.c(-367950807, new e(20, hnVar, aVar), rVar), rVar, 390);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new zm(hnVar, aVar, i10, 0);
        }
    }

    public static final void e(hn hnVar, r8.a aVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        r8.a aVar2;
        int i13;
        String F1;
        long j7;
        k2.r rVar2 = rVar;
        rVar2.d0(1747574740);
        if (rVar2.i(hnVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i11 | i10;
        if (rVar2.i(aVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i15 = i14 | i12;
        if ((i15 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i15 & 1, z3)) {
            y2.r B = j1.d.B(j1.u1.h(w5.X(j1.u1.f5062a, false, null, null, null, aVar, rVar2, 15), 56, 0.0f, 2), 0.0f, 5, 1);
            j1.p1 a10 = j1.n1.a(j1.j.g(14), y2.c.Z, rVar2, 54);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, B);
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
            w5.K(hnVar.f1767c.Q, pn.b().f1930i, 40, rVar2, 384, 0);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            j1.b1 b1Var = new j1.b1(1.0f, true);
            j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar2, 0);
            int hashCode2 = Long.hashCode(rVar2.T);
            k2.o1 m11 = rVar2.m();
            y2.r c11 = y2.a.c(rVar2, b1Var);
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
            rVar2 = rVar;
            aVar2 = aVar;
            w5.Q(hnVar.f1766b, null, 0L, null, 0, null, false, 0.0f, rVar2, 0, 254);
            Long l10 = hnVar.f1769f;
            if (l10 == null) {
                rVar2.c0(886906836);
            } else {
                rVar2.c0(886906837);
                double currentTimeMillis = (r1 - System.currentTimeMillis()) / 8.64E7d;
                Object[] objArr = {e9.A1(l10.longValue())};
                if (currentTimeMillis < 0.0d) {
                    F1 = e9.F1("Past its date, {0}", objArr, null, null, 28);
                } else {
                    F1 = e9.F1("Use by {0}", objArr, null, null, 28);
                }
                m4.z zVar = q8.f2058a;
                i4.p0 e = q8.e();
                if (currentTimeMillis < 60.0d) {
                    j7 = pn.b().f1931j;
                } else {
                    j7 = pn.b().f1927f;
                }
                w5.Q(F1, e, j7, null, 0, null, false, 0.0f, rVar2, 0, 248);
            }
            rVar2.q(false);
            rVar2.q(true);
            double d10 = hnVar.f1768d;
            NumberFormat numberInstance = NumberFormat.getNumberInstance(jb.f().f1658b);
            numberInstance.setGroupingUsed(false);
            numberInstance.setMaximumFractionDigits(2);
            String format = numberInstance.format(d10);
            s8.j.e("format(...)", format);
            i13 = 1;
            w5.Q(format, q8.b(16, false), 0L, null, 0, null, false, 0.0f, rVar2, 0, 252);
            rVar2.q(true);
        } else {
            aVar2 = aVar;
            i13 = 1;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new zm(hnVar, aVar2, i10, i13);
        }
    }

    public static final void f(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(-1712346416);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar2 = rVar;
            w5.O(sn.f2196p0, 0.0f, null, x5.R, rVar2, 3078, 6);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new xk(i10, 6);
        }
    }

    public static final void g(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(-1540451288);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar2 = rVar;
            w5.O(sn.f2187g0, 0.0f, null, x5.O, rVar2, 3078, 6);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new xk(i10, 3);
        }
    }
}
