package x3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y extends c1 {
    public static final f3.g I0;
    public w G0;
    public x H0;

    static {
        f3.g g5 = f3.y.g();
        g5.B(f3.s.e);
        g5.I(1.0f);
        g5.J(1);
        I0 = g5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y(f0 f0Var, w wVar) {
        super(f0Var);
        x xVar;
        this.G0 = wVar;
        if (f0Var.X != null) {
            xVar = new x(this);
        } else {
            xVar = null;
        }
        this.H0 = xVar;
        if ((((y2.q) wVar).P.R & 512) == 0) {
        } else {
            throw new ClassCastException();
        }
    }

    @Override // v3.m0
    public final int O(int i10) {
        w wVar = this.G0;
        c1 c1Var = this.f9265e0;
        s8.j.c(c1Var);
        return wVar.u0(this, c1Var, i10);
    }

    @Override // x3.c1
    public final void S0() {
        if (this.H0 == null) {
            this.H0 = new x(this);
        }
    }

    @Override // x3.c1
    public final o0 V0() {
        return this.H0;
    }

    @Override // x3.c1
    public final y2.q X0() {
        return ((y2.q) this.G0).P;
    }

    @Override // v3.m0
    public final int Z(int i10) {
        w wVar = this.G0;
        c1 c1Var = this.f9265e0;
        s8.j.c(c1Var);
        return wVar.w(this, c1Var, i10);
    }

    @Override // v3.m0
    public final int a0(int i10) {
        w wVar = this.G0;
        c1 c1Var = this.f9265e0;
        s8.j.c(c1Var);
        return wVar.o0(this, c1Var, i10);
    }

    @Override // v3.m0
    public final v3.c1 e(long j7) {
        r0(j7);
        w wVar = this.G0;
        c1 c1Var = this.f9265e0;
        s8.j.c(c1Var);
        q1(wVar.d(this, c1Var, j7));
        h1();
        return this;
    }

    @Override // v3.m0
    public final int f(int i10) {
        w wVar = this.G0;
        c1 c1Var = this.f9265e0;
        s8.j.c(c1Var);
        return wVar.C(this, c1Var, i10);
    }

    @Override // x3.c1
    public final void m1(f3.r rVar, i3.b bVar) {
        c1 c1Var;
        c1 c1Var2 = this.f9265e0;
        s8.j.c(c1Var2);
        c1Var2.Q0(rVar, bVar);
        if (((y3.t) i0.a(this.f9264d0)).getShowLayoutBounds() && (c1Var = this.f9265e0) != null) {
            if (!u4.l.a(this.R, c1Var.R) || !u4.j.a(c1Var.f9275o0, 0L)) {
                long j7 = this.R;
                rVar.p(0.5f, 0.5f, ((int) (j7 >> 32)) - 0.5f, ((int) (j7 & 4294967295L)) - 0.5f, I0);
            }
        }
    }

    @Override // v3.c1
    public final void o0(long j7, float f10, r8.c cVar) {
        n1(j7, f10, cVar);
        if (!this.Y) {
            i1();
            c1 c1Var = this.f9265e0;
            s8.j.c(c1Var);
            c1Var.Z = this.Z;
            F0().e();
            c1Var.Z = false;
        }
    }

    @Override // x3.n0
    public final int u0(v3.a aVar) {
        x xVar = this.H0;
        if (xVar != null) {
            y0.c0 c0Var = xVar.f9371i0;
            int d10 = c0Var.d(aVar);
            if (d10 >= 0) {
                return c0Var.f9556c[d10];
            }
            return Integer.MIN_VALUE;
        }
        return l.c(this, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y1(w wVar) {
        if (!wVar.equals(this.G0) && (((y2.q) wVar).P.R & 512) != 0) {
            throw new ClassCastException();
        }
        this.G0 = wVar;
    }
}
