package x3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r extends o0 {
    @Override // x3.o0
    public final void N0() {
        r0 r0Var = this.f9366d0.f9264d0.f9312w0.f9348q;
        s8.j.c(r0Var);
        r0Var.C0();
    }

    @Override // v3.m0
    public final int O(int i10) {
        l0.a t3 = this.f9366d0.f9264d0.t();
        v3.n0 y5 = t3.y();
        f0 f0Var = (f0) t3.Q;
        return y5.g(f0Var.v0.f9445d, f0Var.l(), i10);
    }

    @Override // v3.m0
    public final int Z(int i10) {
        l0.a t3 = this.f9366d0.f9264d0.t();
        v3.n0 y5 = t3.y();
        f0 f0Var = (f0) t3.Q;
        return y5.h(f0Var.v0.f9445d, f0Var.l(), i10);
    }

    @Override // v3.m0
    public final int a0(int i10) {
        l0.a t3 = this.f9366d0.f9264d0.t();
        v3.n0 y5 = t3.y();
        f0 f0Var = (f0) t3.Q;
        return y5.i(f0Var.v0.f9445d, f0Var.l(), i10);
    }

    @Override // v3.m0
    public final v3.c1 e(long j7) {
        r0(j7);
        c1 c1Var = this.f9366d0;
        m2.e y5 = c1Var.f9264d0.y();
        Object[] objArr = y5.P;
        int i10 = y5.R;
        for (int i11 = 0; i11 < i10; i11++) {
            r0 r0Var = ((f0) objArr[i11]).f9312w0.f9348q;
            s8.j.c(r0Var);
            r0Var.Y = d0.R;
        }
        f0 f0Var = c1Var.f9264d0;
        o0.M0(this, f0Var.f9303m0.c(this, f0Var.l(), j7));
        return this;
    }

    @Override // v3.m0
    public final int f(int i10) {
        l0.a t3 = this.f9366d0.f9264d0.t();
        v3.n0 y5 = t3.y();
        f0 f0Var = (f0) t3.Q;
        return y5.a(f0Var.v0.f9445d, f0Var.l(), i10);
    }

    @Override // x3.n0
    public final int u0(v3.a aVar) {
        int i10;
        r0 r0Var = this.f9366d0.f9264d0.f9312w0.f9348q;
        s8.j.c(r0Var);
        g0 g0Var = r0Var.f9385g0;
        if (!r0Var.Z) {
            j0 j0Var = r0Var.U;
            if (j0Var.f9336d == b0.Q) {
                g0Var.f9327f = true;
                if (g0Var.f9324b) {
                    j0Var.f9337f = true;
                    j0Var.f9338g = true;
                }
            } else {
                g0Var.f9328g = true;
            }
        }
        r rVar = r0Var.q().H0;
        if (rVar != null) {
            rVar.Z = true;
        }
        r0Var.y();
        r rVar2 = r0Var.q().H0;
        if (rVar2 != null) {
            rVar2.Z = false;
        }
        Integer num = (Integer) g0Var.f9330i.get(aVar);
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = Integer.MIN_VALUE;
        }
        this.f9371i0.g(i10, aVar);
        return i10;
    }
}
