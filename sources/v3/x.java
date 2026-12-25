package v3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public static final t0 f9084a = new t0(5);

    /* renamed from: b, reason: collision with root package name */
    public static final Object f9085b = new Object();

    public static final void a(m1 m1Var, y2.r rVar, r8.e eVar, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        int i14;
        rVar2.d0(-511989831);
        if ((i10 & 6) == 0) {
            if (rVar2.i(m1Var)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i11 = i14 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.g(rVar)) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i11 |= i13;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.i(eVar)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i11 |= i12;
        }
        if ((i11 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            int hashCode = Long.hashCode(rVar2.T);
            k2.p A = k2.s.A(rVar2);
            y2.r c10 = y2.a.c(rVar2, rVar);
            k2.o1 m10 = rVar2.m();
            x3.f fVar = x3.f.S;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(m1Var, rVar2, m1Var.f9042c);
            k2.s.D(A, rVar2, m1Var.f9043d);
            k2.s.D(eVar, rVar2, m1Var.e);
            x3.h.O.getClass();
            k2.s.D(m10, rVar2, x3.g.e);
            k2.s.z(rVar2, x3.g.f9322h);
            k2.s.D(c10, rVar2, x3.g.f9319d);
            k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
            rVar2.q(true);
            if (!rVar2.F()) {
                rVar2.c0(-1259244916);
                boolean i15 = rVar2.i(m1Var);
                Object Q = rVar2.Q();
                if (i15 || Q == k2.m.f5607a) {
                    Q = new a1.c0(11, m1Var);
                    rVar2.m0(Q);
                }
                k2.s.i((r8.a) Q, rVar2);
            } else {
                rVar2.c0(-1266202711);
            }
            rVar2.q(false);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new i1(m1Var, rVar, eVar, i10, 0);
        }
    }

    public static final void b(y2.r rVar, r8.e eVar, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        rVar2.d0(-1298353104);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i11 = i13 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.i(eVar)) {
                i12 = 32;
            } else {
                i12 = 16;
            }
            i11 |= i12;
        }
        if ((i11 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            Object Q = rVar2.Q();
            if (Q == k2.m.f5607a) {
                Q = new m1(t0.Q);
                rVar2.m0(Q);
            }
            a((m1) Q, rVar, eVar, rVar2, (i11 << 3) & 1008);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new h1(rVar, eVar, i10, 0);
        }
    }

    public static final float c(long j7, long j9) {
        return Math.min(Float.intBitsToFloat((int) (j9 >> 32)) / Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat((int) (j9 & 4294967295L)) / Float.intBitsToFloat((int) (j7 & 4294967295L)));
    }

    public static final float d(b1 b1Var, boolean z3, m[] mVarArr, float f10) {
        boolean z10;
        float f11 = Float.NaN;
        for (m mVar : mVarArr) {
            float d10 = b1Var.d(mVar);
            if (!Float.isNaN(f11)) {
                if (d10 > f11) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z3 != z10) {
                }
            }
            f11 = d10;
        }
        if (Float.isNaN(f11)) {
            return f10;
        }
        return f11;
    }

    public static final e3.c e(u uVar) {
        u l10 = uVar.l();
        if (l10 != null) {
            return l10.K(uVar, true);
        }
        return new e3.c(0.0f, 0.0f, (int) (uVar.M() >> 32), (int) (uVar.M() & 4294967295L));
    }

    public static final e3.c f(u uVar, boolean z3) {
        u h6 = h(uVar);
        float M = (int) (h6.M() >> 32);
        float M2 = (int) (h6.M() & 4294967295L);
        e3.c K = h6.K(uVar, z3);
        float f10 = K.f3045d;
        float f11 = K.f3044c;
        float f12 = K.f3043b;
        float f13 = K.f3042a;
        if (z3) {
            if (f13 < 0.0f) {
                f13 = 0.0f;
            }
            if (f13 > M) {
                f13 = M;
            }
        }
        if (z3) {
            if (f12 < 0.0f) {
                f12 = 0.0f;
            }
            if (f12 > M2) {
                f12 = M2;
            }
        }
        if (z3) {
            if (f11 < 0.0f) {
                f11 = 0.0f;
            }
            if (f11 <= M) {
                M = f11;
            }
            f11 = M;
        }
        if (z3) {
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            if (f10 <= M2) {
                M2 = f10;
            }
            f10 = M2;
        }
        if (f13 == f11 || f12 == f10) {
            return e3.c.e;
        }
        long h10 = h6.h((Float.floatToRawIntBits(f13) << 32) | (Float.floatToRawIntBits(f12) & 4294967295L));
        long h11 = h6.h((Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(f12) & 4294967295L));
        long h12 = h6.h((Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L));
        long h13 = h6.h((Float.floatToRawIntBits(f13) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L));
        float intBitsToFloat = Float.intBitsToFloat((int) (h10 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (h11 >> 32));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (h13 >> 32));
        float intBitsToFloat4 = Float.intBitsToFloat((int) (h12 >> 32));
        float min = Math.min(intBitsToFloat, Math.min(intBitsToFloat2, Math.min(intBitsToFloat3, intBitsToFloat4)));
        float max = Math.max(intBitsToFloat, Math.max(intBitsToFloat2, Math.max(intBitsToFloat3, intBitsToFloat4)));
        float intBitsToFloat5 = Float.intBitsToFloat((int) (h10 & 4294967295L));
        float intBitsToFloat6 = Float.intBitsToFloat((int) (h11 & 4294967295L));
        float intBitsToFloat7 = Float.intBitsToFloat((int) (h13 & 4294967295L));
        float intBitsToFloat8 = Float.intBitsToFloat((int) (h12 & 4294967295L));
        return new e3.c(min, Math.min(intBitsToFloat5, Math.min(intBitsToFloat6, Math.min(intBitsToFloat7, intBitsToFloat8))), max, Math.max(intBitsToFloat5, Math.max(intBitsToFloat6, Math.max(intBitsToFloat7, intBitsToFloat8))));
    }

    public static final boolean g(long j7, long j9) {
        if (j7 == j9) {
            return true;
        }
        return false;
    }

    public static final u h(u uVar) {
        u uVar2;
        x3.c1 c1Var;
        u l10 = uVar.l();
        while (true) {
            u uVar3 = l10;
            uVar2 = uVar;
            uVar = uVar3;
            if (uVar == null) {
                break;
            }
            l10 = uVar.l();
        }
        if (uVar2 instanceof x3.c1) {
            c1Var = (x3.c1) uVar2;
        } else {
            c1Var = null;
        }
        if (c1Var == null) {
            return uVar2;
        }
        x3.c1 c1Var2 = c1Var.f9266f0;
        while (true) {
            x3.c1 c1Var3 = c1Var2;
            x3.c1 c1Var4 = c1Var;
            c1Var = c1Var3;
            if (c1Var != null) {
                c1Var2 = c1Var.f9266f0;
            } else {
                return c1Var4;
            }
        }
    }

    public static final Object i(m0 m0Var) {
        y yVar;
        Object i10 = m0Var.i();
        if (i10 instanceof y) {
            yVar = (y) i10;
        } else {
            yVar = null;
        }
        if (yVar == null) {
            return null;
        }
        return yVar.f9088d0;
    }

    public static final x3.o0 j(x3.o0 o0Var) {
        x3.f0 f0Var;
        x3.f0 f0Var2 = o0Var.f9366d0.f9264d0;
        while (true) {
            x3.f0 u10 = f0Var2.u();
            x3.f0 f0Var3 = null;
            if (u10 != null) {
                f0Var = u10.X;
            } else {
                f0Var = null;
            }
            if (f0Var != null) {
                x3.f0 u11 = f0Var2.u();
                if (u11 != null) {
                    f0Var3 = u11.X;
                }
                s8.j.c(f0Var3);
                x3.f0 u12 = f0Var2.u();
                s8.j.c(u12);
                f0Var2 = u12.X;
                s8.j.c(f0Var2);
            } else {
                x3.o0 V0 = f0Var2.v0.f9445d.V0();
                s8.j.c(V0);
                return V0;
            }
        }
    }

    public static final y2.r k(y2.r rVar, r8.f fVar) {
        return rVar.e(new v(fVar));
    }

    public static final y2.r l(y2.r rVar, Object obj) {
        return rVar.e(new w(obj));
    }

    public static final y2.r m(y2.r rVar, r8.c cVar) {
        return rVar.e(new u0(cVar));
    }

    public static final y2.r n(y2.r rVar, r8.c cVar) {
        return rVar.e(new w0(cVar));
    }

    public static final long o(long j7, long j9) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32)) * Float.intBitsToFloat((int) (j7 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j9 & 4294967295L)) * Float.intBitsToFloat((int) (j7 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }
}
