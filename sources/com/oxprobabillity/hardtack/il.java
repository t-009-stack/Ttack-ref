package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class il {

    /* renamed from: a, reason: collision with root package name */
    public final long f1796a;

    /* renamed from: b, reason: collision with root package name */
    public final y7.u f1797b;

    /* renamed from: c, reason: collision with root package name */
    public final double f1798c;

    /* renamed from: d, reason: collision with root package name */
    public final double f1799d;
    public final a8.u0 e;

    /* renamed from: f, reason: collision with root package name */
    public final a8.u0 f1800f;

    public il(long j7, y7.u uVar) {
        s8.j.f("place", uVar);
        this.f1796a = j7;
        this.f1797b = uVar;
        double d10 = (j7 / 8.64E7d) - 10957.5d;
        double d11 = (8.101851851851852E-4d + d10) / 36525;
        this.f1798c = d11;
        this.f1799d = (23.4392911d - (0.0130042d * d11)) * 0.017453292519943295d;
        double d12 = ((((d10 * 360.98564736629d) + 280.46061837d) + uVar.f10211b) % 360.0d) * 0.017453292519943295d;
        double d13 = uVar.f10210a * 0.017453292519943295d;
        cp cpVar = new cp(-Math.sin(d12), Math.cos(d12), 0.0d);
        cp cpVar2 = new cp(Math.cos(d12) * (-Math.sin(d13)), Math.sin(d12) * (-Math.sin(d13)), Math.cos(d13));
        cp cpVar3 = new cp(Math.cos(d12) * Math.cos(d13), Math.sin(d12) * Math.cos(d13), Math.sin(d13));
        this.e = new a8.u0(cpVar, cpVar2, cpVar3, 2);
        double d14 = ((((0.017998d * d11) + 0.30188d) * d11) + 2306.2181d) * d11 * 4.84813681109536E-6d;
        double d15 = ((((0.018203d * d11) + 1.09468d) * d11) + 2306.2181d) * d11 * 4.84813681109536E-6d;
        double d16 = (2004.3109d - (((0.041833d * d11) + 0.42665d) * d11)) * d11 * 4.84813681109536E-6d;
        cp cpVar4 = new cp((Math.cos(d15) * (Math.cos(d16) * Math.cos(d14))) - (Math.sin(d15) * Math.sin(d14)), (Math.cos(d15) * (Math.cos(d16) * (-Math.sin(d14)))) - (Math.sin(d15) * Math.cos(d14)), (-Math.sin(d16)) * Math.cos(d15));
        cp cpVar5 = new cp((Math.cos(d15) * Math.sin(d14)) + (Math.sin(d15) * Math.cos(d16) * Math.cos(d14)), (Math.cos(d15) * Math.cos(d14)) + (Math.sin(d15) * Math.cos(d16) * (-Math.sin(d14))), Math.sin(d15) * (-Math.sin(d16)));
        cp cpVar6 = new cp(Math.sin(d16) * Math.cos(d14), Math.sin(d16) * (-Math.sin(d14)), Math.cos(d16));
        a8.u0 u0Var = new a8.u0(new cp(cpVar4.f1546a, cpVar5.f1546a, cpVar6.f1546a), new cp(cpVar4.f1547b, cpVar5.f1547b, cpVar6.f1547b), new cp(cpVar4.f1548c, cpVar5.f1548c, cpVar6.f1548c), 2);
        this.f1800f = new a8.u0(u0Var.R(cpVar), u0Var.R(cpVar2), u0Var.R(cpVar3), 2);
    }

    public final cp a(double d10, double d11) {
        cp h12 = e9.h1(d10, d11);
        double d12 = h12.f1546a;
        double d13 = h12.f1547b;
        double d14 = this.f1799d;
        double cos = Math.cos(d14) * d13;
        double d15 = h12.f1548c;
        return this.e.R(new cp(d12, cos - (Math.sin(d14) * d15), (Math.cos(d14) * d15) + (Math.sin(d14) * d13)));
    }

    public final cp b() {
        c8.p d10 = d();
        double doubleValue = ((Number) d10.P).doubleValue();
        double doubleValue2 = ((Number) d10.Q).doubleValue();
        cp e = a(doubleValue, doubleValue2).e(((Number) d10.R).doubleValue());
        return new cp(e.f1546a - 0.0d, e.f1547b - 0.0d, e.f1548c - 6371.0d).g();
    }

    public final double c() {
        double doubleValue = (((Number) d().P).doubleValue() - e()) % 360.0d;
        if (doubleValue == 0.0d) {
            return doubleValue;
        }
        if (Math.signum(doubleValue) == Math.signum(360.0d)) {
            return doubleValue;
        }
        return doubleValue + 360.0d;
    }

    public final c8.p d() {
        double d10 = this.f1798c;
        double d11 = (481267.88123421d * d10) + 218.3164477d;
        double d12 = ((445267.1114034d * d10) + 297.8501921d) * 0.017453292519943295d;
        double d13 = ((35999.0502909d * d10) + 357.5291092d) * 0.017453292519943295d;
        double d14 = ((477198.8675055d * d10) + 134.9633964d) * 0.017453292519943295d;
        double d15 = ((d10 * 483202.0175233d) + 93.272095d) * 0.017453292519943295d;
        double d16 = 2;
        double d17 = d16 * d12;
        double d18 = d17 - d14;
        double d19 = d16 * d14;
        double d20 = d16 * d15;
        double sin = (((Math.sin(d19) * 0.213618d) + ((Math.sin(d17) * 0.658314d) + ((Math.sin(d18) * 1.274027d) + (Math.sin(d14) * 6.288774d)))) - (Math.sin(d13) * 0.185116d)) - (Math.sin(d20) * 0.114332d);
        double d21 = d17 - d19;
        double d22 = d17 - d13;
        double d23 = d22 - d14;
        double d24 = d17 + d14;
        double sin2 = (((((Math.sin(d22) * 0.045758d) + ((Math.sin(d24) * 0.053322d) + ((Math.sin(d23) * 0.057066d) + (Math.sin(d21) * 0.058793d)))) - (Math.sin(d13 - d14) * 0.040923d)) - (Math.sin(d12) * 0.03472d)) - (Math.sin(d13 + d14) * 0.030383d)) + sin;
        double d25 = 4 * d12;
        return new c8.p(Double.valueOf(d11 + (Math.sin(d25 - d19) * 0.008548d) + (Math.sin(3 * d14) * 0.010034d) + (Math.sin(d25 - d14) * 0.010675d) + (Math.sin(d14 - d20) * 0.01098d) + ((Math.sin(d17 - d20) * 0.015327d) - (Math.sin(d14 + d20) * 0.012528d)) + sin2), Double.valueOf((Math.sin(d19 - d15) * 0.008822d) + (Math.sin(d24 - d15) * 0.009266d) + (Math.sin(d19 + d15) * 0.017198d) + (Math.sin(d17 + d15) * 0.032573d) + (Math.sin(d18 - d15) * 0.046271d) + (Math.sin(d18 + d15) * 0.055413d) + (Math.sin(d17 - d15) * 0.173237d) + (Math.sin(d14 - d15) * 0.277693d) + (Math.sin(d14 + d15) * 0.280602d) + (Math.sin(d15) * 5.128122d)), Double.valueOf(((((Math.cos(d21) * 246.158d) + ((((385000.56d - (Math.cos(d14) * 20905.355d)) - (Math.cos(d18) * 3699.111d)) - (Math.cos(d17) * 2955.968d)) - (Math.cos(d19) * 569.925d))) - (Math.cos(d22) * 204.586d)) - (Math.cos(d24) * 170.733d)) - (Math.cos(d23) * 152.138d)));
    }

    public final double e() {
        double d10 = this.f1798c;
        double d11 = ((35999.05029d * d10) + 357.52911d) * 0.017453292519943295d;
        return ((Math.sin(3 * d11) * 2.89E-4d) + ((Math.sin(2 * d11) * 0.019993d) + ((Math.sin(d11) * (1.914602d - (d10 * 0.004817d))) + ((36000.76983d * d10) + 280.46646d)))) - 0.00569d;
    }

    public final cp f(double[] dArr, double[] dArr2) {
        double[] dArr3 = new double[6];
        for (int i10 = 0; i10 < 6; i10++) {
            dArr3[i10] = (dArr2[i10] * this.f1798c) + dArr[i10];
        }
        double d10 = dArr3[4];
        double d11 = dArr3[5];
        double d12 = (d10 - d11) * 0.017453292519943295d;
        double d13 = d11 * 0.017453292519943295d;
        double d14 = dArr3[2] * 0.017453292519943295d;
        double d15 = ((dArr3[3] - d10) % 360.0d) * 0.017453292519943295d;
        double d16 = d15;
        for (int i11 = 0; i11 < 8; i11++) {
            double d17 = d16;
            d16 = d17 - (((d16 - (Math.sin(d16) * dArr3[1])) - d15) / (1 - (Math.cos(d17) * dArr3[1])));
        }
        double d18 = d16;
        double d19 = dArr3[0];
        double cos = Math.cos(d18);
        double d20 = dArr3[1];
        double d21 = (cos - d20) * d19;
        double sin = Math.sin(d18) * Math.sqrt(1 - (d20 * d20)) * dArr3[0];
        return new cp((((Math.cos(d13) * (-Math.sin(d12))) - (Math.cos(d14) * (Math.sin(d13) * Math.cos(d12)))) * sin) + (((Math.cos(d13) * Math.cos(d12)) - (Math.cos(d14) * (Math.sin(d13) * Math.sin(d12)))) * d21), (((Math.cos(d14) * Math.cos(d13) * Math.cos(d12)) + (Math.sin(d13) * (-Math.sin(d12)))) * sin) + (((Math.cos(d14) * Math.cos(d13) * Math.sin(d12)) + (Math.sin(d13) * Math.cos(d12))) * d21), (Math.sin(d14) * Math.cos(d12) * sin) + (Math.sin(d14) * Math.sin(d12) * d21));
    }

    public final c8.j g(wi wiVar) {
        double d10;
        double d11;
        s8.j.f("p", wiVar);
        cp f10 = f(wiVar.R, wiVar.S);
        wi.T.getClass();
        cp c10 = f10.c(f(wi.U, wi.V));
        double d12 = c10.f1548c;
        double d13 = c10.f1547b;
        double log10 = Math.log10(Math.sqrt(c10.b(c10)) * Math.sqrt(f10.b(f10))) * 5;
        int ordinal = wiVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal == 4) {
                            d11 = 8.7d;
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        d11 = 9.4d;
                    }
                } else {
                    d11 = 1.3d;
                }
                d10 = log10 - d11;
            } else {
                d10 = -4.2d;
            }
        } else {
            d10 = 0.0d;
        }
        return new c8.j(this.f1800f.R(new cp(c10.f1546a, (Math.cos(0.4090928040284034d) * d13) - (Math.sin(0.4090928040284034d) * d12), (Math.cos(0.4090928040284034d) * d12) + (Math.sin(0.4090928040284034d) * d13))).g(), Double.valueOf(d10));
    }
}
