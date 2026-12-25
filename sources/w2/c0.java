package w2;

import y0.i0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c0 extends b {

    /* renamed from: o, reason: collision with root package name */
    public final b f9136o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f9137p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f9138q;

    /* renamed from: r, reason: collision with root package name */
    public r8.c f9139r;

    /* renamed from: s, reason: collision with root package name */
    public r8.c f9140s;

    /* renamed from: t, reason: collision with root package name */
    public final long f9141t;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c0(w2.b r8, r8.c r9, r8.c r10, boolean r11, boolean r12) {
        /*
            r7 = this;
            v2.d r0 = w2.l.f9154a
            if (r8 == 0) goto La
            r8.c r0 = r8.e()
            if (r0 != 0) goto Le
        La:
            w2.a r0 = w2.l.f9162j
            r8.c r0 = r0.e
        Le:
            r8.c r5 = w2.l.k(r9, r0, r11)
            if (r8 == 0) goto L1a
            r8.c r9 = r8.i()
            if (r9 != 0) goto L1e
        L1a:
            w2.a r9 = w2.l.f9162j
            r8.c r9 = r9.f9126f
        L1e:
            r8.c r6 = w2.l.l(r10, r9)
            r2 = 0
            w2.j r4 = w2.j.T
            r1 = r7
            r1.<init>(r2, r4, r5, r6)
            r1.f9136o = r8
            r1.f9137p = r11
            r1.f9138q = r12
            r8.c r7 = r1.e
            r1.f9139r = r7
            r8.c r7 = r1.f9126f
            r1.f9140s = r7
            long r7 = s2.i.b()
            r1.f9141t = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.c0.<init>(w2.b, r8.c, r8.c, boolean, boolean):void");
    }

    @Override // w2.b
    public final void B(i0 i0Var) {
        q.l();
        throw null;
    }

    @Override // w2.b
    public final b C(r8.c cVar, r8.c cVar2) {
        r8.c k10 = l.k(cVar, this.f9139r, true);
        r8.c l10 = l.l(cVar2, this.f9140s);
        if (!this.f9137p) {
            return new c0(D().C(null, l10), k10, l10, false, true);
        }
        return D().C(k10, l10);
    }

    public final b D() {
        b bVar = this.f9136o;
        if (bVar == null) {
            return l.f9162j;
        }
        return bVar;
    }

    @Override // w2.b, w2.f
    public final void c() {
        b bVar;
        this.f9150c = true;
        if (this.f9138q && (bVar = this.f9136o) != null) {
            bVar.c();
        }
    }

    @Override // w2.f
    public final j d() {
        return D().d();
    }

    @Override // w2.b, w2.f
    public final r8.c e() {
        return this.f9139r;
    }

    @Override // w2.b, w2.f
    public final boolean f() {
        return D().f();
    }

    @Override // w2.f
    public final long g() {
        return D().g();
    }

    @Override // w2.b, w2.f
    public final int h() {
        return D().h();
    }

    @Override // w2.b, w2.f
    public final r8.c i() {
        return this.f9140s;
    }

    @Override // w2.b, w2.f
    public final void k() {
        q.l();
        throw null;
    }

    @Override // w2.b, w2.f
    public final void l() {
        q.l();
        throw null;
    }

    @Override // w2.b, w2.f
    public final void m() {
        D().m();
    }

    @Override // w2.b, w2.f
    public final void n(y yVar) {
        D().n(yVar);
    }

    @Override // w2.f
    public final void r(j jVar) {
        q.l();
        throw null;
    }

    @Override // w2.f
    public final void s(long j7) {
        q.l();
        throw null;
    }

    @Override // w2.b, w2.f
    public final void t(int i10) {
        D().t(i10);
    }

    @Override // w2.b, w2.f
    public final f u(r8.c cVar) {
        r8.c k10 = l.k(cVar, this.f9139r, true);
        if (!this.f9137p) {
            return l.g(D().u(null), k10, true);
        }
        return D().u(k10);
    }

    @Override // w2.b
    public final q w() {
        return D().w();
    }

    @Override // w2.b
    public final i0 x() {
        return D().x();
    }

    @Override // w2.b
    /* renamed from: y */
    public final r8.c e() {
        return this.f9139r;
    }
}
