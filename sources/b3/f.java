package b3;

import a1.p1;
import a9.l;
import ca.k;
import s8.j;
import x3.a2;
import x3.v;
import y2.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends q implements a2, v {

    /* renamed from: d0, reason: collision with root package name */
    public f f794d0;

    /* renamed from: e0, reason: collision with root package name */
    public f f795e0;

    /* renamed from: f0, reason: collision with root package name */
    public long f796f0;

    @Override // y2.q
    public final void H0() {
        this.f795e0 = null;
        this.f794d0 = null;
    }

    public final boolean O0(p1 p1Var) {
        f fVar = this.f794d0;
        if (fVar == null) {
            f fVar2 = this.f795e0;
            if (fVar2 != null) {
                return fVar2.O0(p1Var);
            }
            return false;
        }
        return fVar.O0(p1Var);
    }

    public final void P0(p1 p1Var) {
        f fVar = this.f795e0;
        if (fVar == null) {
            f fVar2 = this.f794d0;
            if (fVar2 != null) {
                fVar2.P0(p1Var);
                return;
            }
            return;
        }
        fVar.P0(p1Var);
    }

    public final void Q0(p1 p1Var) {
        f fVar = this.f795e0;
        if (fVar != null) {
            fVar.Q0(p1Var);
        }
        f fVar2 = this.f794d0;
        if (fVar2 != null) {
            fVar2.Q0(p1Var);
        }
        this.f794d0 = null;
    }

    public final void R0(p1 p1Var) {
        a2 a2Var;
        f fVar;
        f fVar2 = this.f794d0;
        if (fVar2 != null && k.a(fVar2, g0.d.y(p1Var))) {
            fVar = fVar2;
        } else {
            if (!this.P.f9666c0) {
                a2Var = null;
            } else {
                l lVar = new l();
                x3.l.B(this, new a1.k(lVar, this, p1Var, 3));
                a2Var = (a2) lVar.Q;
            }
            fVar = (f) a2Var;
        }
        if (fVar != null && fVar2 == null) {
            fVar.P0(p1Var);
            fVar.R0(p1Var);
            f fVar3 = this.f795e0;
            if (fVar3 != null) {
                fVar3.Q0(p1Var);
            }
        } else if (fVar == null && fVar2 != null) {
            f fVar4 = this.f795e0;
            if (fVar4 != null) {
                fVar4.P0(p1Var);
                fVar4.R0(p1Var);
            }
            fVar2.Q0(p1Var);
        } else if (!j.b(fVar, fVar2)) {
            if (fVar != null) {
                fVar.P0(p1Var);
                fVar.R0(p1Var);
            }
            if (fVar2 != null) {
                fVar2.Q0(p1Var);
            }
        } else if (fVar != null) {
            fVar.R0(p1Var);
        } else {
            f fVar5 = this.f795e0;
            if (fVar5 != null) {
                fVar5.R0(p1Var);
            }
        }
        this.f794d0 = fVar;
    }

    public final void S0(p1 p1Var) {
        f fVar = this.f795e0;
        if (fVar == null) {
            f fVar2 = this.f794d0;
            if (fVar2 != null) {
                fVar2.S0(p1Var);
                return;
            }
            return;
        }
        fVar.S0(p1Var);
    }

    @Override // x3.a2
    public final Object l() {
        return d.f793a;
    }

    @Override // x3.v
    public final void n(long j7) {
        this.f796f0 = j7;
    }
}
