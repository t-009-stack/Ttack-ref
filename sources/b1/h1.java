package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h1 implements i {

    /* renamed from: a, reason: collision with root package name */
    public final a2 f609a;

    /* renamed from: b, reason: collision with root package name */
    public final z1 f610b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f611c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f612d;
    public final s e;

    /* renamed from: f, reason: collision with root package name */
    public final s f613f;

    /* renamed from: g, reason: collision with root package name */
    public final s f614g;

    /* renamed from: h, reason: collision with root package name */
    public long f615h;

    /* renamed from: i, reason: collision with root package name */
    public s f616i;

    public h1(m mVar, z1 z1Var, Object obj, Object obj2, s sVar) {
        s c10;
        this.f609a = mVar.a(z1Var);
        this.f610b = z1Var;
        this.f611c = obj2;
        this.f612d = obj;
        this.e = (s) z1Var.f716a.g(obj);
        r8.c cVar = z1Var.f716a;
        this.f613f = (s) cVar.g(obj2);
        if (sVar != null) {
            c10 = e.j(sVar);
        } else {
            c10 = ((s) cVar.g(obj)).c();
        }
        this.f614g = c10;
        this.f615h = -1L;
    }

    @Override // b1.i
    public final boolean c() {
        return this.f609a.c();
    }

    @Override // b1.i
    public final Object d(long j7) {
        if (!i(j7)) {
            s q8 = this.f609a.q(j7, this.e, this.f613f, this.f614g);
            int b10 = q8.b();
            for (int i10 = 0; i10 < b10; i10++) {
                if (Float.isNaN(q8.a(i10))) {
                    u0.b("AnimationVector cannot contain a NaN. " + q8 + ". Animation: " + this + ", playTimeNanos: " + j7);
                }
            }
            return this.f610b.f717b.g(q8);
        }
        return this.f611c;
    }

    @Override // b1.i
    public final long e() {
        if (this.f615h < 0) {
            this.f615h = this.f609a.d(this.e, this.f613f, this.f614g);
        }
        return this.f615h;
    }

    @Override // b1.i
    public final z1 f() {
        return this.f610b;
    }

    @Override // b1.i
    public final Object g() {
        return this.f611c;
    }

    @Override // b1.i
    public final s h(long j7) {
        if (!i(j7)) {
            return this.f609a.r(j7, this.e, this.f613f, this.f614g);
        }
        s sVar = this.f616i;
        if (sVar == null) {
            s n9 = this.f609a.n(this.e, this.f613f, this.f614g);
            this.f616i = n9;
            return n9;
        }
        return sVar;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f612d + " -> " + this.f611c + ",initial velocity: " + this.f614g + ", duration: " + (e() / 1000000) + " ms,animationSpec: " + this.f609a;
    }
}
