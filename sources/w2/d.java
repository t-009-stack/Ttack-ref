package w2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends f {
    public final r8.c e;

    /* renamed from: f, reason: collision with root package name */
    public final f f9142f;

    public d(long j7, j jVar, r8.c cVar, f fVar) {
        super(j7, jVar);
        this.e = cVar;
        this.f9142f = fVar;
        fVar.k();
    }

    @Override // w2.f
    public final void c() {
        f fVar = this.f9142f;
        if (!this.f9150c) {
            if (this.f9149b != fVar.g()) {
                a();
            }
            fVar.l();
            this.f9150c = true;
            synchronized (l.f9156c) {
                o();
            }
        }
    }

    @Override // w2.f
    public final r8.c e() {
        return this.e;
    }

    @Override // w2.f
    public final boolean f() {
        return true;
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
    public final void n(y yVar) {
        v2.d dVar = l.f9154a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // w2.f
    public final f u(r8.c cVar) {
        return new d(this.f9149b, this.f9148a, l.k(cVar, this.e, true), this.f9142f);
    }

    @Override // w2.f
    public final void m() {
    }
}
