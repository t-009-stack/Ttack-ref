package v3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l0 implements u {
    public final x3.o0 P;

    public l0(x3.o0 o0Var) {
        this.P = o0Var;
    }

    @Override // v3.u
    public final long C(long j7) {
        return e3.b.f(this.P.f9366d0.C(j7), b());
    }

    @Override // v3.u
    public final long D(u uVar, long j7) {
        boolean z3 = uVar instanceof l0;
        x3.o0 o0Var = this.P;
        if (z3) {
            x3.o0 o0Var2 = ((l0) uVar).P;
            x3.c1 c1Var = o0Var2.f9366d0;
            c1Var.g1();
            x3.o0 V0 = o0Var.f9366d0.T0(c1Var).V0();
            if (V0 != null) {
                long b10 = u4.j.b(u4.j.c(o0Var2.P0(V0, false), f2.h.l0(j7)), o0Var.P0(V0, false));
                return (Float.floatToRawIntBits((int) (b10 >> 32)) << 32) | (Float.floatToRawIntBits((int) (b10 & 4294967295L)) & 4294967295L);
            }
            x3.o0 j9 = x.j(o0Var2);
            long c10 = u4.j.c(u4.j.c(o0Var2.P0(j9, false), j9.f9367e0), f2.h.l0(j7));
            x3.o0 j10 = x.j(o0Var);
            long b11 = u4.j.b(c10, u4.j.c(o0Var.P0(j10, false), j10.f9367e0));
            long floatToRawIntBits = Float.floatToRawIntBits((int) (b11 >> 32));
            long floatToRawIntBits2 = Float.floatToRawIntBits((int) (b11 & 4294967295L)) & 4294967295L;
            x3.c1 c1Var2 = j10.f9366d0.f9266f0;
            s8.j.c(c1Var2);
            x3.c1 c1Var3 = j9.f9366d0.f9266f0;
            s8.j.c(c1Var3);
            return c1Var2.D(c1Var3, floatToRawIntBits2 | (floatToRawIntBits << 32));
        }
        x3.o0 j11 = x.j(o0Var);
        u uVar2 = j11.f9366d0;
        long D = D(j11.f9369g0, j7);
        float f10 = (int) (j11.f9367e0 & 4294967295L);
        long e = e3.b.e(D, (4294967295L & Float.floatToRawIntBits(f10)) | (Float.floatToRawIntBits((int) (r5 >> 32)) << 32));
        u u10 = uVar2.u();
        if (u10 != null) {
            uVar2 = u10;
        }
        return e3.b.f(e, ((x3.c1) uVar2).D(uVar, 0L));
    }

    @Override // v3.u
    public final boolean F() {
        return this.P.f9366d0.X0().f9666c0;
    }

    @Override // v3.u
    public final void H(float[] fArr) {
        this.P.f9366d0.H(fArr);
    }

    @Override // v3.u
    public final e3.c K(u uVar, boolean z3) {
        return this.P.f9366d0.K(uVar, z3);
    }

    @Override // v3.u
    public final long M() {
        x3.o0 o0Var = this.P;
        return (o0Var.P << 32) | (o0Var.Q & 4294967295L);
    }

    @Override // v3.u
    public final long N(long j7) {
        return this.P.f9366d0.N(e3.b.f(j7, b()));
    }

    @Override // v3.u
    public final void R(u uVar, float[] fArr) {
        this.P.f9366d0.R(uVar, fArr);
    }

    @Override // v3.u
    public final long a(long j7) {
        return this.P.f9366d0.a(e3.b.f(0L, b()));
    }

    public final long b() {
        x3.o0 o0Var = this.P;
        x3.o0 j7 = x.j(o0Var);
        return e3.b.e(D(j7.f9369g0, 0L), o0Var.f9366d0.D(j7.f9366d0, 0L));
    }

    @Override // v3.u
    public final long g(long j7) {
        return e3.b.f(this.P.f9366d0.g(j7), b());
    }

    @Override // v3.u
    public final long h(long j7) {
        return this.P.f9366d0.h(e3.b.f(j7, b()));
    }

    @Override // v3.u
    public final u l() {
        x3.o0 V0;
        if (!F()) {
            u3.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        x3.c1 c1Var = this.P.f9366d0.f9264d0.v0.f9445d.f9266f0;
        if (c1Var != null && (V0 = c1Var.V0()) != null) {
            return V0.f9369g0;
        }
        return null;
    }

    @Override // v3.u
    public final long t(u uVar, long j7) {
        return D(uVar, j7);
    }

    @Override // v3.u
    public final u u() {
        x3.o0 V0;
        if (!F()) {
            u3.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        x3.c1 c1Var = this.P.f9366d0.f9266f0;
        if (c1Var != null && (V0 = c1Var.V0()) != null) {
            return V0.f9369g0;
        }
        return null;
    }
}
