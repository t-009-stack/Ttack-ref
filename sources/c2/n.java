package c2;

import d2.b0;
import d2.h1;
import d2.i1;
import d2.y;
import d2.y0;
import d2.z;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n implements d2.m {
    public long P = 0;
    public final /* synthetic */ j Q;
    public final /* synthetic */ h1 R;
    public final /* synthetic */ long S;

    public n(j jVar, h1 h1Var, long j7) {
        this.Q = jVar;
        this.R = h1Var;
        this.S = j7;
    }

    @Override // d2.m
    public final boolean c(long j7, y yVar, int i10) {
        v3.u uVar = (v3.u) this.Q.a();
        if (uVar != null && uVar.F()) {
            h1 h1Var = this.R;
            y0 y0Var = h1Var.f2690f;
            if (y0Var != null) {
                y0Var.j(Boolean.FALSE, uVar, new e3.b(j7), yVar);
            }
            this.P = j7;
            return i1.a(h1Var, this.S);
        }
        return false;
    }

    @Override // d2.m
    public final void d() {
        b0 b0Var = this.R.f2692h;
        if (b0Var != null) {
            b0Var.a();
        }
    }

    @Override // d2.m
    public final boolean e(long j7) {
        v3.u uVar = (v3.u) this.Q.a();
        if (uVar != null) {
            if (uVar.F()) {
                h1 h1Var = this.R;
                if (!i1.a(h1Var, this.S)) {
                    return false;
                }
                if (h1Var.b(uVar, j7, this.P, z.f2804d, false)) {
                    this.P = j7;
                    return true;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // d2.m
    public final boolean f(long j7, y yVar) {
        v3.u uVar = (v3.u) this.Q.a();
        if (uVar != null) {
            if (uVar.F()) {
                h1 h1Var = this.R;
                if (!i1.a(h1Var, this.S)) {
                    return false;
                }
                if (h1Var.b(uVar, j7, this.P, yVar, false)) {
                    this.P = j7;
                    return true;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // d2.m
    public final boolean j(long j7) {
        v3.u uVar = (v3.u) this.Q.a();
        if (uVar != null && uVar.F()) {
            long j9 = this.P;
            y yVar = z.f2804d;
            h1 h1Var = this.R;
            if (h1Var.b(uVar, j7, j9, yVar, false)) {
                this.P = j7;
            }
            return i1.a(h1Var, this.S);
        }
        return false;
    }
}
