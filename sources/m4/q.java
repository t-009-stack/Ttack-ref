package m4;

import h2.k1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q implements o {

    /* renamed from: a, reason: collision with root package name */
    public final b f6586a;

    /* renamed from: b, reason: collision with root package name */
    public final d f6587b;

    /* renamed from: c, reason: collision with root package name */
    public final l0.a f6588c;

    /* renamed from: d, reason: collision with root package name */
    public final u f6589d;
    public final h3.c e;

    /* renamed from: f, reason: collision with root package name */
    public final k1 f6590f;

    public q(b bVar, d dVar) {
        l0.a aVar = r.f6591a;
        u uVar = new u(r.f6592b);
        h3.c cVar = new h3.c(20);
        this.f6586a = bVar;
        this.f6587b = dVar;
        this.f6588c = aVar;
        this.f6589d = uVar;
        this.e = cVar;
        this.f6590f = new k1(14, this);
    }

    public final k0 a(h0 h0Var) {
        l0.a aVar = this.f6588c;
        d2.d0 d0Var = new d2.d0(24, this, h0Var);
        synchronized (((e0.g) aVar.Q)) {
            k0 k0Var = (k0) ((y0.s) aVar.R).a(h0Var);
            if (k0Var != null) {
                if (k0Var.b()) {
                    return k0Var;
                }
            }
            try {
                k0 k0Var2 = (k0) d0Var.g(new d2.d0(25, aVar, h0Var));
                synchronized (((e0.g) aVar.Q)) {
                    if (((y0.s) aVar.R).a(h0Var) == null && k0Var2.b()) {
                        ((y0.s) aVar.R).b(h0Var, k0Var2);
                    }
                }
                return k0Var2;
            } catch (Exception e) {
                throw new IllegalStateException("Could not load font", e);
            }
        }
    }

    public final k0 b(p pVar, z zVar, int i10, int i11) {
        z zVar2;
        d dVar = this.f6587b;
        dVar.getClass();
        int i12 = dVar.P;
        if (i12 != 0 && i12 != Integer.MAX_VALUE) {
            zVar2 = new z(f2.e.l(zVar.P + i12, 1, 1000));
        } else {
            zVar2 = zVar;
        }
        this.f6586a.getClass();
        return a(new h0(pVar, zVar2, i10, i11, null));
    }
}
