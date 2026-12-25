package w2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d0 extends f {
    public final f e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f9143f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f9144g;

    /* renamed from: h, reason: collision with root package name */
    public r8.c f9145h;

    /* renamed from: i, reason: collision with root package name */
    public final long f9146i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f fVar, r8.c cVar, boolean z3, boolean z10) {
        super(0L, j.T);
        r8.c e;
        v2.d dVar = l.f9154a;
        this.e = fVar;
        this.f9143f = z3;
        this.f9144g = z10;
        this.f9145h = l.k(cVar, (fVar == null || (e = fVar.e()) == null) ? l.f9162j.e : e, z3);
        this.f9146i = s2.i.b();
    }

    @Override // w2.f
    public final void c() {
        f fVar;
        this.f9150c = true;
        if (this.f9144g && (fVar = this.e) != null) {
            fVar.c();
        }
    }

    @Override // w2.f
    public final j d() {
        return v().d();
    }

    @Override // w2.f
    public final r8.c e() {
        return this.f9145h;
    }

    @Override // w2.f
    public final boolean f() {
        return v().f();
    }

    @Override // w2.f
    public final long g() {
        return v().g();
    }

    @Override // w2.f
    public final r8.c i() {
        return null;
    }

    @Override // w2.f
    public final void k() {
        q.l();
        throw null;
    }

    @Override // w2.f
    public final void l() {
        q.l();
        throw null;
    }

    @Override // w2.f
    public final void m() {
        v().m();
    }

    @Override // w2.f
    public final void n(y yVar) {
        v().n(yVar);
    }

    @Override // w2.f
    public final f u(r8.c cVar) {
        r8.c k10 = l.k(cVar, this.f9145h, true);
        if (!this.f9143f) {
            return l.g(v().u(null), k10, true);
        }
        return v().u(k10);
    }

    public final f v() {
        f fVar = this.e;
        if (fVar == null) {
            return l.f9162j;
        }
        return fVar;
    }
}
