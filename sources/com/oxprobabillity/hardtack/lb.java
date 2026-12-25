package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class lb {

    /* renamed from: a, reason: collision with root package name */
    public final cp f1896a;

    /* renamed from: b, reason: collision with root package name */
    public final cp f1897b;

    /* renamed from: c, reason: collision with root package name */
    public final cp f1898c;

    /* renamed from: d, reason: collision with root package name */
    public final double f1899d;
    public final double e;

    /* renamed from: f, reason: collision with root package name */
    public final double f1900f;

    /* renamed from: g, reason: collision with root package name */
    public final double f1901g;

    /* renamed from: h, reason: collision with root package name */
    public final double f1902h;

    /* renamed from: i, reason: collision with root package name */
    public float f1903i;

    /* renamed from: j, reason: collision with root package name */
    public float f1904j;

    public lb(bl blVar, double d10, double d11, a8.u0 u0Var) {
        a8.u0 u0Var2;
        s8.j.f("cam", blVar);
        cp cpVar = blVar.f1498c;
        cp cpVar2 = blVar.f1497b;
        cp cpVar3 = blVar.f1496a;
        if (u0Var != null) {
            u0Var2 = u0Var.S();
        } else {
            u0Var2 = null;
        }
        this.f1896a = u0Var2 != null ? u0Var2.R(cpVar3) : cpVar3;
        this.f1897b = u0Var2 != null ? u0Var2.R(cpVar2) : cpVar2;
        this.f1898c = u0Var2 != null ? u0Var2.R(cpVar) : cpVar;
        this.f1899d = blVar.c(d10, d11);
        this.e = blVar.e * d10;
        this.f1900f = blVar.f1500f * d11;
        this.f1901g = d10;
        this.f1902h = d11;
    }

    public final e3.b a(cp cpVar) {
        s8.j.f("v", cpVar);
        if (b(cpVar)) {
            float f10 = this.f1903i;
            float f11 = this.f1904j;
            return new e3.b((Float.floatToRawIntBits(f11) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
        }
        return null;
    }

    public final boolean b(cp cpVar) {
        s8.j.f("v", cpVar);
        double b10 = this.f1898c.b(cpVar);
        if (b10 <= -0.35d) {
            return false;
        }
        double d10 = (2 / (1 + b10)) * this.f1899d;
        this.f1903i = (float) ((this.f1896a.b(cpVar) * d10) + this.e);
        this.f1904j = (float) (this.f1900f - (this.f1897b.b(cpVar) * d10));
        return true;
    }

    public final boolean c(float f10) {
        float f11 = this.f1903i;
        float f12 = -f10;
        if (f11 > f12) {
            double d10 = f10;
            if (f11 < this.f1901g + d10) {
                float f13 = this.f1904j;
                if (f13 > f12 && f13 < this.f1902h + d10) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final e3.b d(cp cpVar) {
        s8.j.f("v", cpVar);
        if (b(cpVar) && c(40.0f)) {
            float f10 = this.f1903i;
            float f11 = this.f1904j;
            return new e3.b((Float.floatToRawIntBits(f11) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
        }
        return null;
    }
}
