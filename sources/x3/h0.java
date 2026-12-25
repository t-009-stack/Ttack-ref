package x3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 implements h3.e {
    public final h3.b P = new h3.b();
    public n Q;

    @Override // h3.e
    public final void A0(f3.p pVar, long j7, long j9, float f10, h3.f fVar) {
        this.P.A0(pVar, j7, j9, f10, fVar);
    }

    @Override // h3.e
    public final void B(f3.f fVar, long j7, long j9, long j10, float f10, f3.m mVar, int i10) {
        this.P.B(fVar, j7, j9, j10, f10, mVar, i10);
    }

    @Override // h3.e
    public final a8.u0 G() {
        return this.P.Q;
    }

    @Override // h3.e
    public final void I(long j7, long j9, long j10, long j11, h3.f fVar) {
        this.P.I(j7, j9, j10, j11, fVar);
    }

    @Override // u4.c
    public final float J(long j7) {
        return this.P.J(j7);
    }

    @Override // h3.e
    public final void L(long j7, long j9, long j10, float f10, int i10, f3.j jVar, int i11) {
        this.P.L(j7, j9, j10, f10, i10, jVar, i11);
    }

    @Override // u4.c
    public final int P(float f10) {
        return this.P.P(f10);
    }

    @Override // h3.e
    public final void U(f3.i iVar, f3.p pVar, float f10, h3.f fVar, int i10) {
        this.P.U(iVar, pVar, f10, fVar, i10);
    }

    @Override // h3.e
    public final long V() {
        return this.P.V();
    }

    @Override // u4.c
    public final long Y(long j7) {
        return this.P.Y(j7);
    }

    public final void a() {
        h3.b bVar = this.P;
        f3.r n9 = bVar.Q.n();
        j jVar = this.Q;
        if (jVar != null) {
            y2.q qVar = (y2.q) jVar;
            y2.q qVar2 = qVar.P.U;
            if (qVar2 != null && (qVar2.S & 4) != 0) {
                while (qVar2 != null) {
                    int i10 = qVar2.R;
                    if ((i10 & 2) != 0) {
                        break;
                    } else if ((i10 & 4) != 0) {
                        break;
                    } else {
                        qVar2 = qVar2.U;
                    }
                }
            }
            qVar2 = null;
            if (qVar2 != null) {
                m2.e eVar = null;
                while (qVar2 != null) {
                    if (qVar2 instanceof n) {
                        n nVar = (n) qVar2;
                        i3.b bVar2 = (i3.b) bVar.Q.Q;
                        c1 t3 = l.t(nVar, 4);
                        long G = f2.b.G(t3.R);
                        f0 f0Var = t3.f9264d0;
                        f0Var.getClass();
                        ((y3.t) i0.a(f0Var)).getSharedDrawScope().d(n9, G, t3, nVar, bVar2);
                    } else if ((qVar2.R & 4) != 0 && (qVar2 instanceof k)) {
                        int i11 = 0;
                        for (y2.q qVar3 = ((k) qVar2).f9352e0; qVar3 != null; qVar3 = qVar3.U) {
                            if ((qVar3.R & 4) != 0) {
                                i11++;
                                if (i11 == 1) {
                                    qVar2 = qVar3;
                                } else {
                                    if (eVar == null) {
                                        eVar = new m2.e(new y2.q[16]);
                                    }
                                    if (qVar2 != null) {
                                        eVar.b(qVar2);
                                        qVar2 = null;
                                    }
                                    eVar.b(qVar3);
                                }
                            }
                        }
                        if (i11 == 1) {
                        }
                    }
                    qVar2 = l.e(eVar);
                }
                return;
            }
            c1 t10 = l.t(jVar, 4);
            if (t10.X0() == qVar.P) {
                t10 = t10.f9265e0;
                s8.j.c(t10);
            }
            t10.m1(n9, (i3.b) bVar.Q.Q);
            return;
        }
        throw e2.a.c("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
    }

    @Override // u4.c
    public final float b() {
        return this.P.b();
    }

    @Override // u4.c
    public final float b0(long j7) {
        return this.P.b0(j7);
    }

    @Override // h3.e
    public final long c() {
        return this.P.c();
    }

    public final void d(f3.r rVar, long j7, c1 c1Var, n nVar, i3.b bVar) {
        n nVar2 = this.Q;
        this.Q = nVar;
        u4.m mVar = c1Var.f9264d0.f9306p0;
        h3.b bVar2 = this.P;
        a8.u0 u0Var = bVar2.Q;
        h3.a aVar = ((h3.b) u0Var.S).P;
        u4.c cVar = aVar.f4489a;
        u4.m mVar2 = aVar.f4490b;
        f3.r n9 = u0Var.n();
        a8.u0 u0Var2 = bVar2.Q;
        long u10 = u0Var2.u();
        i3.b bVar3 = (i3.b) u0Var2.Q;
        u0Var2.M(c1Var);
        u0Var2.N(mVar);
        u0Var2.L(rVar);
        u0Var2.O(j7);
        u0Var2.Q = bVar;
        rVar.m();
        try {
            nVar.t(this);
            rVar.j();
            u0Var2.M(cVar);
            u0Var2.N(mVar2);
            u0Var2.L(n9);
            u0Var2.O(u10);
            u0Var2.Q = bVar3;
            this.Q = nVar2;
        } catch (Throwable th) {
            rVar.j();
            u0Var2.M(cVar);
            u0Var2.N(mVar2);
            u0Var2.L(n9);
            u0Var2.O(u10);
            u0Var2.Q = bVar3;
            throw th;
        }
    }

    public final void e(f3.p pVar, long j7, long j9, long j10, float f10, h3.f fVar) {
        h3.b bVar = this.P;
        int i10 = (int) (j7 >> 32);
        int i11 = (int) (j7 & 4294967295L);
        bVar.P.f4491c.a(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j9 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (j9 & 4294967295L)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), bVar.d(pVar, fVar, f10, null, 3, 1));
    }

    @Override // h3.e
    public final void f0(long j7, long j9, long j10, float f10, int i10) {
        this.P.f0(j7, j9, j10, f10, i10);
    }

    @Override // h3.e
    public final u4.m getLayoutDirection() {
        return this.P.P.f4490b;
    }

    @Override // u4.c
    public final float j() {
        return this.P.j();
    }

    @Override // h3.e
    public final void k0(long j7, float f10, long j9, h3.f fVar, int i10) {
        this.P.k0(j7, f10, j9, fVar, i10);
    }

    @Override // u4.c
    public final long l0(float f10) {
        return this.P.l0(f10);
    }

    @Override // h3.e
    public final void m0(f3.i iVar, long j7, h3.f fVar) {
        this.P.m0(iVar, j7, fVar);
    }

    @Override // h3.e
    public final void n0(long j7, float f10, float f11, long j9, long j10, h3.f fVar) {
        this.P.n0(j7, f10, f11, j9, j10, fVar);
    }

    @Override // h3.e
    public final void r(f3.j0 j0Var, float f10, long j7, h3.f fVar) {
        this.P.r(j0Var, f10, j7, fVar);
    }

    @Override // u4.c
    public final float t0(int i10) {
        return this.P.t0(i10);
    }

    @Override // u4.c
    public final long v(float f10) {
        return this.P.v(f10);
    }

    @Override // u4.c
    public final long x(long j7) {
        return this.P.x(j7);
    }

    @Override // u4.c
    public final float z(float f10) {
        return this.P.b() * f10;
    }

    @Override // u4.c
    public final float z0(float f10) {
        return f10 / this.P.b();
    }
}
