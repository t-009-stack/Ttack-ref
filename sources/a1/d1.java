package a1;

import b1.s1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d1 extends k1 {

    /* renamed from: d0, reason: collision with root package name */
    public s1 f27d0;

    /* renamed from: e0, reason: collision with root package name */
    public b1.l1 f28e0;

    /* renamed from: f0, reason: collision with root package name */
    public b1.l1 f29f0;

    /* renamed from: g0, reason: collision with root package name */
    public b1.l1 f30g0;

    /* renamed from: h0, reason: collision with root package name */
    public e1 f31h0;

    /* renamed from: i0, reason: collision with root package name */
    public f1 f32i0;

    /* renamed from: j0, reason: collision with root package name */
    public r8.a f33j0;

    /* renamed from: k0, reason: collision with root package name */
    public u0 f34k0;

    /* renamed from: l0, reason: collision with root package name */
    public long f35l0 = m0.f58a;

    /* renamed from: m0, reason: collision with root package name */
    public y2.e f36m0;

    /* renamed from: n0, reason: collision with root package name */
    public final c1 f37n0;

    /* renamed from: o0, reason: collision with root package name */
    public final c1 f38o0;

    public d1(s1 s1Var, b1.l1 l1Var, b1.l1 l1Var2, b1.l1 l1Var3, e1 e1Var, f1 f1Var, r8.a aVar, u0 u0Var) {
        this.f27d0 = s1Var;
        this.f28e0 = l1Var;
        this.f29f0 = l1Var2;
        this.f30g0 = l1Var3;
        this.f31h0 = e1Var;
        this.f32i0 = f1Var;
        this.f33j0 = aVar;
        this.f34k0 = u0Var;
        u4.b.b(0, 0, 15);
        this.f37n0 = new c1(this, 0);
        this.f38o0 = new c1(this, 1);
    }

    @Override // y2.q
    public final void G0() {
        this.f35l0 = m0.f58a;
    }

    public final y2.e O0() {
        y2.e eVar;
        y2.e eVar2;
        if (this.f27d0.f().a(s0.P, s0.Q)) {
            n0 n0Var = this.f31h0.f40a.f76c;
            if (n0Var != null && (eVar2 = n0Var.f60a) != null) {
                return eVar2;
            }
            n0 n0Var2 = this.f32i0.f43a.f76c;
            if (n0Var2 != null) {
                return n0Var2.f60a;
            }
            return null;
        }
        n0 n0Var3 = this.f32i0.f43a.f76c;
        if (n0Var3 != null && (eVar = n0Var3.f60a) != null) {
            return eVar;
        }
        n0 n0Var4 = this.f31h0.f40a.f76c;
        if (n0Var4 != null) {
            return n0Var4.f60a;
        }
        return null;
    }

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        b1.k1 k1Var;
        b1.k1 k1Var2;
        f3.r0 r0Var;
        b1.k1 k1Var3;
        long j9;
        b1.k1 k1Var4;
        long j10;
        long j11;
        long j12;
        if (this.f27d0.c() == this.f27d0.f668d.getValue()) {
            this.f36m0 = null;
        } else if (this.f36m0 == null) {
            y2.e O0 = O0();
            if (O0 == null) {
                O0 = y2.c.P;
            }
            this.f36m0 = O0;
        }
        boolean o10 = p0Var.o();
        d8.w wVar = d8.w.P;
        if (o10) {
            v3.c1 e = m0Var.e(j7);
            long j13 = (e.P << 32) | (e.Q & 4294967295L);
            this.f35l0 = j13;
            return p0Var.x0((int) (j13 >> 32), (int) (j13 & 4294967295L), wVar, new g0(e, 1));
        }
        if (((Boolean) this.f33j0.a()).booleanValue()) {
            u0 u0Var = this.f34k0;
            b1.l1 l1Var = u0Var.f90a;
            b1.l1 l1Var2 = u0Var.f91b;
            s1 s1Var = u0Var.f92c;
            e1 e1Var = u0Var.f93d;
            r1 r1Var = e1Var.f40a;
            f1 f1Var = u0Var.e;
            b1.l1 l1Var3 = u0Var.f94f;
            if (l1Var != null) {
                k1Var = l1Var.a(new v0(e1Var, f1Var, 0), new v0(e1Var, f1Var, 1));
            } else {
                k1Var = null;
            }
            if (l1Var2 != null) {
                k1Var2 = l1Var2.a(new v0(e1Var, f1Var, 2), new v0(e1Var, f1Var, 3));
            } else {
                k1Var2 = null;
            }
            if (s1Var.c() == s0.P) {
                l1 l1Var4 = r1Var.f77d;
                if (l1Var4 != null) {
                    r0Var = new f3.r0(l1Var4.f56b);
                } else {
                    l1 l1Var5 = f1Var.f43a.f77d;
                    if (l1Var5 != null) {
                        r0Var = new f3.r0(l1Var5.f56b);
                    }
                    r0Var = null;
                }
            } else {
                l1 l1Var6 = f1Var.f43a.f77d;
                if (l1Var6 != null) {
                    r0Var = new f3.r0(l1Var6.f56b);
                } else {
                    l1 l1Var7 = r1Var.f77d;
                    if (l1Var7 != null) {
                        r0Var = new f3.r0(l1Var7.f56b);
                    }
                    r0Var = null;
                }
            }
            if (l1Var3 != null) {
                k1Var3 = l1Var3.a(d.X, new k(r0Var, e1Var, f1Var, 2));
            } else {
                k1Var3 = null;
            }
            k kVar = new k(k1Var, k1Var2, k1Var3, 1);
            v3.c1 e10 = m0Var.e(j7);
            long j14 = (e10.P << 32) | (e10.Q & 4294967295L);
            if (!u4.l.a(this.f35l0, m0.f58a)) {
                j9 = this.f35l0;
            } else {
                j9 = j14;
            }
            b1.l1 l1Var8 = this.f28e0;
            if (l1Var8 != null) {
                k1Var4 = l1Var8.a(this.f37n0, new b1(this, j9, 0));
            } else {
                k1Var4 = null;
            }
            if (k1Var4 != null) {
                j14 = ((u4.l) k1Var4.getValue()).f8678a;
            }
            long d10 = u4.b.d(j7, j14);
            b1.l1 l1Var9 = this.f29f0;
            long j15 = 0;
            if (l1Var9 != null) {
                j10 = ((u4.j) l1Var9.a(d.f26a0, new b1(this, j9, 1)).getValue()).f8673a;
            } else {
                j10 = 0;
            }
            b1.l1 l1Var10 = this.f30g0;
            if (l1Var10 != null) {
                j11 = 4294967295L;
                j12 = ((u4.j) l1Var10.a(this.f38o0, new b1(this, j9, 2)).getValue()).f8673a;
            } else {
                j11 = 4294967295L;
                j12 = 0;
            }
            y2.e eVar = this.f36m0;
            if (eVar != null) {
                j15 = eVar.a(j9, d10, u4.m.P);
            }
            return p0Var.x0((int) (d10 >> 32), (int) (d10 & j11), wVar, new a1(e10, u4.j.c(j15, j12), j10, kVar));
        }
        v3.c1 e11 = m0Var.e(j7);
        return p0Var.x0(e11.P, e11.Q, wVar, new g0(e11, 2));
    }
}
