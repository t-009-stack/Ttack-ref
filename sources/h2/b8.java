package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b8 implements a8 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4097a;

    /* renamed from: b, reason: collision with root package name */
    public final k2.j1 f4098b;

    /* renamed from: c, reason: collision with root package name */
    public final k2.g1 f4099c;

    /* renamed from: d, reason: collision with root package name */
    public final k2.g1 f4100d;

    public b8(int i10, int i11, boolean z3) {
        if (i10 >= 0 && i10 < 24) {
            if (i11 >= 0 && i11 < 60) {
                this.f4097a = z3;
                this.f4098b = k2.s.x(new z7(0));
                this.f4099c = new k2.g1(i10);
                this.f4100d = new k2.g1(i11);
                return;
            }
            throw new IllegalArgumentException("initialMinute should be in [0..59] range");
        }
        throw new IllegalArgumentException("initialHour should in [0..23] range");
    }

    @Override // h2.a8
    public final void a(int i10) {
        this.f4099c.i(i10);
    }

    @Override // h2.a8
    public final int b() {
        return ((z7) this.f4098b.getValue()).f4488a;
    }

    @Override // h2.a8
    public final boolean c() {
        return this.f4097a;
    }

    @Override // h2.a8
    public final void d(int i10) {
        this.f4100d.i(i10);
    }

    @Override // h2.a8
    public final int e() {
        return this.f4099c.h();
    }

    @Override // h2.a8
    public final int f() {
        return this.f4100d.h();
    }

    @Override // h2.a8
    public final void g(int i10) {
        this.f4098b.setValue(new z7(i10));
    }
}
