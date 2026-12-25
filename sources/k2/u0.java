package k2;

import com.oxprobabillity.hardtack.zl;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u0 implements a2, d9.v {
    public final h8.h P;
    public final r8.e Q;
    public final i9.d R;
    public d9.p1 S;

    public u0(h8.h hVar, r8.e eVar) {
        this.P = hVar;
        this.Q = eVar;
        this.R = d9.z.a(hVar.G(this));
    }

    @Override // h8.h
    public final h8.f C(h8.g gVar) {
        return f2.f.m(this, gVar);
    }

    @Override // h8.h
    public final h8.h G(h8.h hVar) {
        return f2.f.H(this, hVar);
    }

    @Override // k2.a2
    public final void a() {
        d9.p1 p1Var = this.S;
        if (p1Var != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            p1Var.e(cancellationException);
        }
        this.S = d9.z.r(this.R, null, null, this.Q, 3);
    }

    @Override // k2.a2
    public final void b() {
        d9.p1 p1Var = this.S;
        if (p1Var != null) {
            p1Var.E(new k0(1));
        }
        this.S = null;
    }

    @Override // k2.a2
    public final void d() {
        d9.p1 p1Var = this.S;
        if (p1Var != null) {
            p1Var.E(new k0(1));
        }
        this.S = null;
    }

    @Override // h8.f
    public final h8.g getKey() {
        return d9.u.P;
    }

    @Override // d9.v
    public final void j(h8.h hVar, Throwable th) {
        x2.d dVar = (x2.d) hVar.C(x2.d.Q);
        if (dVar != null) {
            f2.b.H(th, new zl(28, dVar, this));
        }
        d9.v vVar = (d9.v) this.P.C(d9.u.P);
        if (vVar != null) {
            vVar.j(hVar, th);
            return;
        }
        throw th;
    }

    @Override // h8.h
    public final h8.h l(h8.g gVar) {
        return f2.f.D(this, gVar);
    }

    @Override // h8.h
    public final Object n(Object obj, r8.e eVar) {
        return eVar.e(obj, this);
    }
}
