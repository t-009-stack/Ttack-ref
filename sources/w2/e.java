package w2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends f {
    public final r8.c e;

    /* renamed from: f, reason: collision with root package name */
    public int f9147f;

    public e(long j7, j jVar, r8.c cVar) {
        super(j7, jVar);
        this.e = cVar;
        this.f9147f = 1;
    }

    @Override // w2.f
    public final void c() {
        if (!this.f9150c) {
            l();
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
        this.f9147f++;
    }

    @Override // w2.f
    public final void l() {
        int i10 = this.f9147f - 1;
        this.f9147f = i10;
        if (i10 == 0) {
            a();
        }
    }

    @Override // w2.f
    public final void n(y yVar) {
        v2.d dVar = l.f9154a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // w2.f
    public final f u(r8.c cVar) {
        l.c(this);
        return new d(this.f9149b, this.f9148a, l.k(cVar, this.e, true), this);
    }

    @Override // w2.f
    public final void m() {
    }
}
