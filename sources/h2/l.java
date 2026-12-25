package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements a8 {

    /* renamed from: a, reason: collision with root package name */
    public final a8 f4273a;

    /* renamed from: b, reason: collision with root package name */
    public final x3.s1 f4274b;

    /* renamed from: d, reason: collision with root package name */
    public float f4276d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public b1.d f4277f;

    /* renamed from: c, reason: collision with root package name */
    public final k2.j1 f4275c = k2.s.x(new u4.f(0));

    /* renamed from: g, reason: collision with root package name */
    public final d1.k1 f4278g = new d1.k1();

    public l(a8 a8Var, x3.s1 s1Var) {
        this.f4273a = a8Var;
        this.f4274b = s1Var;
        this.f4276d = ((a8Var.e() % 12) * 0.5235988f) - 1.5707964f;
        this.e = (a8Var.f() * 0.10471976f) - 1.5707964f;
        this.f4277f = b1.e.a(this.f4276d);
    }

    public static float j(float f10) {
        double d10 = f10 % 6.283185307179586d;
        if (d10 < 0.0d) {
            d10 += 6.283185307179586d;
        }
        return (float) d10;
    }

    @Override // h2.a8
    public final void a(int i10) {
        this.f4276d = ((i10 % 12) * 0.5235988f) - 1.5707964f;
        a8 a8Var = this.f4273a;
        a8Var.a(i10);
        if (a8Var.b() == 0) {
            this.f4277f = b1.e.a(this.f4276d);
        }
    }

    @Override // h2.a8
    public final int b() {
        return this.f4273a.b();
    }

    @Override // h2.a8
    public final boolean c() {
        return this.f4273a.c();
    }

    @Override // h2.a8
    public final void d(int i10) {
        r8.c cVar;
        this.e = (i10 * 0.10471976f) - 1.5707964f;
        a8 a8Var = this.f4273a;
        a8Var.d(i10);
        if (a8Var.b() == 1) {
            this.f4277f = b1.e.a(this.e);
        }
        w2.f e = w2.q.e();
        if (e != null) {
            cVar = e.e();
        } else {
            cVar = null;
        }
        w2.f h6 = w2.q.h(e);
        try {
            a8Var.d(a8Var.f());
        } finally {
            w2.q.k(e, h6, cVar);
        }
    }

    @Override // h2.a8
    public final int e() {
        return this.f4273a.e();
    }

    @Override // h2.a8
    public final int f() {
        return this.f4273a.f();
    }

    @Override // h2.a8
    public final void g(int i10) {
        this.f4273a.g(i10);
    }

    public final float h(float f10) {
        float floatValue = ((Number) this.f4277f.d()).floatValue() - f10;
        while (floatValue > 3.1415927f) {
            floatValue -= 6.2831855f;
        }
        while (floatValue <= -3.1415927f) {
            floatValue += 6.2831855f;
        }
        return ((Number) this.f4277f.d()).floatValue() - floatValue;
    }

    public final float i() {
        return ((u4.f) this.f4275c.getValue()).P;
    }
}
