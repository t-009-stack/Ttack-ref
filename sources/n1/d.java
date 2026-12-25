package n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends y2.q {

    /* renamed from: d0, reason: collision with root package name */
    public g4.d f6734d0;

    /* renamed from: e0, reason: collision with root package name */
    public final /* synthetic */ e f6735e0;

    public d(e eVar) {
        this.f6735e0 = eVar;
    }

    @Override // y2.q
    public final void G0() {
        e eVar = this.f6735e0;
        eVar.f6736a = this;
        if (eVar.f6737b != null) {
            O0();
        }
    }

    @Override // y2.q
    public final void H0() {
        e eVar = this.f6735e0;
        if (eVar.f6736a == this) {
            eVar.f6736a = null;
        }
        g4.d dVar = this.f6734d0;
        if (dVar != null) {
            dVar.b();
        }
        this.f6734d0 = null;
    }

    public final void O0() {
        d2.d0 d0Var = new d2.d0(26, this, this.f6735e0);
        x3.f0 v10 = x3.l.v(this);
        int i10 = v10.Q;
        g4.b rectManager = ((y3.t) x3.i0.a(v10)).getRectManager();
        g4.e eVar = rectManager.f3879b;
        eVar.getClass();
        y0.w wVar = eVar.f3900a;
        g4.d dVar = new g4.d(eVar, i10, this, d0Var);
        Object b10 = wVar.b(i10);
        if (b10 == null) {
            wVar.i(i10, dVar);
            b10 = dVar;
        }
        g4.d dVar2 = (g4.d) b10;
        if (dVar2 != dVar) {
            while (true) {
                g4.d dVar3 = dVar2.f3896d;
                if (dVar3 == null) {
                    break;
                } else {
                    dVar2 = dVar3;
                }
            }
            dVar2.f3896d = dVar;
        }
        if (x3.l.v(this.P).W) {
            rectManager.f3878a.j(i10, true);
        }
        rectManager.f3881d = true;
        rectManager.i();
        this.f6734d0 = dVar;
    }
}
