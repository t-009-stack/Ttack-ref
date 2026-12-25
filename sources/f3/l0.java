package f3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l0 implements u4.c {
    public int P;
    public float Q = 1.0f;
    public float R = 1.0f;
    public float S = 1.0f;
    public float T;
    public float U;
    public long V;
    public long W;
    public float X;
    public float Y;
    public long Z;

    /* renamed from: a0, reason: collision with root package name */
    public o0 f3545a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f3546b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f3547c0;

    /* renamed from: d0, reason: collision with root package name */
    public long f3548d0;

    /* renamed from: e0, reason: collision with root package name */
    public u4.c f3549e0;

    /* renamed from: f0, reason: collision with root package name */
    public u4.m f3550f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f3551g0;

    /* renamed from: h0, reason: collision with root package name */
    public y f3552h0;

    public l0() {
        long j7 = z.f3603a;
        this.V = j7;
        this.W = j7;
        this.Y = 8.0f;
        this.Z = r0.f3579b;
        this.f3545a0 = y.f3602b;
        this.f3547c0 = 0;
        this.f3548d0 = 9205357640488583168L;
        this.f3549e0 = f2.f.a();
        this.f3550f0 = u4.m.P;
        this.f3551g0 = 3;
    }

    public final void a() {
        g(1.0f);
        h(1.0f);
        d(1.0f);
        q(0.0f);
        i(0.0f);
        long j7 = z.f3603a;
        e(j7);
        m(j7);
        if (this.X != 0.0f) {
            this.P |= 1024;
            this.X = 0.0f;
        }
        if (this.Y != 8.0f) {
            this.P |= 2048;
            this.Y = 8.0f;
        }
        n(r0.f3579b);
        l(y.f3602b);
        f(false);
        if (this.f3551g0 != 3) {
            this.P |= 524288;
            this.f3551g0 = 3;
        }
        if (this.f3547c0 != 0) {
            this.P |= 32768;
            this.f3547c0 = 0;
        }
        this.f3548d0 = 9205357640488583168L;
        this.f3552h0 = null;
        this.P = 0;
    }

    @Override // u4.c
    public final float b() {
        return this.f3549e0.b();
    }

    public final void d(float f10) {
        if (this.S == f10) {
            return;
        }
        this.P |= 4;
        this.S = f10;
    }

    public final void e(long j7) {
        if (!s.c(this.V, j7)) {
            this.P |= 64;
            this.V = j7;
        }
    }

    public final void f(boolean z3) {
        if (this.f3546b0 != z3) {
            this.P |= 16384;
            this.f3546b0 = z3;
        }
    }

    public final void g(float f10) {
        if (this.Q == f10) {
            return;
        }
        this.P |= 1;
        this.Q = f10;
    }

    public final void h(float f10) {
        if (this.R == f10) {
            return;
        }
        this.P |= 2;
        this.R = f10;
    }

    public final void i(float f10) {
        if (this.U == f10) {
            return;
        }
        this.P |= 32;
        this.U = f10;
    }

    @Override // u4.c
    public final float j() {
        return this.f3549e0.j();
    }

    public final void l(o0 o0Var) {
        if (!s8.j.b(this.f3545a0, o0Var)) {
            this.P |= 8192;
            this.f3545a0 = o0Var;
        }
    }

    public final void m(long j7) {
        if (!s.c(this.W, j7)) {
            this.P |= 128;
            this.W = j7;
        }
    }

    public final void n(long j7) {
        if (!r0.a(this.Z, j7)) {
            this.P |= 4096;
            this.Z = j7;
        }
    }

    public final void q(float f10) {
        if (this.T == f10) {
            return;
        }
        this.P |= 8;
        this.T = f10;
    }
}
