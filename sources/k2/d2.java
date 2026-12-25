package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d2 implements d9.x, a2 {
    public static final h S = new Object();
    public final h8.h P;
    public final d2 Q = this;
    public volatile h8.h R;

    public d2(h8.h hVar) {
        this.P = hVar;
    }

    @Override // k2.a2
    public final void b() {
        c();
    }

    public final void c() {
        synchronized (this.Q) {
            try {
                h8.h hVar = this.R;
                if (hVar == null) {
                    this.R = S;
                } else {
                    k0 k0Var = new k0(0);
                    d9.b1 b1Var = (d9.b1) hVar.C(d9.u.Q);
                    if (b1Var != null) {
                        b1Var.e(k0Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // k2.a2
    public final void d() {
        c();
    }

    @Override // d9.x
    public final h8.h i() {
        h8.h hVar;
        h8.h hVar2;
        h8.h hVar3 = this.R;
        if (hVar3 == null || hVar3 == S) {
            x2.d dVar = (x2.d) this.P.C(x2.d.Q);
            if (dVar != null) {
                hVar = new c2(dVar, this);
            } else {
                hVar = h8.i.P;
            }
            synchronized (this.Q) {
                try {
                    h8.h hVar4 = this.R;
                    if (hVar4 == null) {
                        h8.h hVar5 = this.P;
                        hVar2 = hVar5.G(new d9.d1((d9.b1) hVar5.C(d9.u.Q))).G(h8.i.P).G(hVar);
                    } else if (hVar4 == S) {
                        h8.h hVar6 = this.P;
                        d9.d1 d1Var = new d9.d1((d9.b1) hVar6.C(d9.u.Q));
                        d1Var.B(new k0(0));
                        hVar2 = hVar6.G(d1Var).G(h8.i.P).G(hVar);
                    } else {
                        hVar2 = hVar4;
                    }
                    this.R = hVar2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            hVar3 = hVar2;
        }
        s8.j.c(hVar3);
        return hVar3;
    }

    @Override // k2.a2
    public final void a() {
    }
}
