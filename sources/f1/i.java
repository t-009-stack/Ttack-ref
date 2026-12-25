package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends y2.q implements x3.i, x3.v {

    /* renamed from: d0, reason: collision with root package name */
    public n1 f3367d0;

    /* renamed from: e0, reason: collision with root package name */
    public final q2 f3368e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f3369f0;

    /* renamed from: g0, reason: collision with root package name */
    public d f3370g0;

    /* renamed from: h0, reason: collision with root package name */
    public final f2 f3371h0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f3373j0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f3375l0;

    /* renamed from: i0, reason: collision with root package name */
    public final a f3372i0 = new a(0);

    /* renamed from: k0, reason: collision with root package name */
    public long f3374k0 = 0;

    public i(n1 n1Var, q2 q2Var, boolean z3, d dVar, f2 f2Var) {
        this.f3367d0 = n1Var;
        this.f3368e0 = q2Var;
        this.f3369f0 = z3;
        this.f3370g0 = dVar;
        this.f3371h0 = f2Var;
    }

    public static final float O0(i iVar, d dVar, long j7) {
        e3.c cVar;
        int compare;
        if (!u4.l.a(iVar.f3374k0, 0L)) {
            m2.e eVar = iVar.f3372i0.f3319a;
            int i10 = eVar.R - 1;
            Object[] objArr = eVar.P;
            e3.c cVar2 = null;
            if (i10 < objArr.length) {
                cVar = null;
                while (true) {
                    if (i10 < 0) {
                        break;
                    }
                    e3.c cVar3 = (e3.c) ((g) objArr[i10]).f3362a.a();
                    if (cVar3 != null) {
                        long d10 = cVar3.d();
                        long G = f2.b.G(iVar.f3374k0);
                        int ordinal = iVar.f3367d0.ordinal();
                        if (ordinal != 0) {
                            if (ordinal == 1) {
                                compare = Float.compare(Float.intBitsToFloat((int) (d10 >> 32)), Float.intBitsToFloat((int) (G >> 32)));
                            } else {
                                throw new RuntimeException();
                            }
                        } else {
                            compare = Float.compare(Float.intBitsToFloat((int) (d10 & 4294967295L)), Float.intBitsToFloat((int) (G & 4294967295L)));
                        }
                        if (compare <= 0) {
                            cVar = cVar3;
                        } else if (cVar == null) {
                            cVar = cVar3;
                        }
                    }
                    i10--;
                }
            } else {
                cVar = null;
            }
            if (cVar == null) {
                if (iVar.f3373j0) {
                    cVar2 = (e3.c) iVar.f3371h0.a();
                }
                if (cVar2 == null) {
                    return 0.0f;
                }
                cVar = cVar2;
            }
            long G2 = f2.b.G(iVar.f3374k0);
            int ordinal2 = iVar.f3367d0.ordinal();
            if (ordinal2 != 0) {
                if (ordinal2 == 1) {
                    float f10 = cVar.f3042a;
                    return dVar.a(f10 - ((int) (j7 >> 32)), cVar.f3044c - f10, Float.intBitsToFloat((int) (G2 >> 32)));
                }
                throw new RuntimeException();
            }
            float f11 = cVar.f3043b;
            return dVar.a(f11 - ((int) (j7 & 4294967295L)), cVar.f3045d - f11, Float.intBitsToFloat((int) (G2 & 4294967295L)));
        }
        return 0.0f;
    }

    public static boolean P0(i iVar, e3.c cVar, long j7, long j9, int i10) {
        if ((i10 & 1) != 0) {
            j7 = iVar.f3374k0;
        }
        long j10 = j7;
        if ((i10 & 2) != 0) {
            j9 = 0;
        }
        long R0 = iVar.R0(j10, j9, cVar);
        if (Math.abs(Float.intBitsToFloat((int) (R0 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (R0 & 4294967295L))) <= 0.5f) {
            return true;
        }
        return false;
    }

    @Override // y2.q
    public final boolean D0() {
        return false;
    }

    public final void Q0(long j7) {
        d dVar = this.f3370g0;
        if (dVar == null) {
            dVar = (d) x3.l.h(this, f.f3359a);
        }
        d dVar2 = dVar;
        if (this.f3375l0) {
            i1.b.c("launchAnimation called when previous animation was running");
        }
        d dVar3 = this.f3370g0;
        if (dVar3 == null) {
            dVar3 = (d) x3.l.h(this, f.f3359a);
        }
        dVar3.getClass();
        d.f3343a.getClass();
        d9.z.r(C0(), null, d9.y.S, new h(this, new e3(c.f3335b), dVar2, j7, null), 1);
    }

    public final long R0(long j7, long j9, e3.c cVar) {
        long j10;
        long j11;
        long G = f2.b.G(j7);
        int ordinal = this.f3367d0.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                d dVar = this.f3370g0;
                if (dVar == null) {
                    dVar = (d) x3.l.h(this, f.f3359a);
                }
                float f10 = cVar.f3042a;
                j10 = Float.floatToRawIntBits(dVar.a(f10 - ((int) (j9 >> 32)), cVar.f3044c - f10, Float.intBitsToFloat((int) (G >> 32)))) << 32;
                j11 = Float.floatToRawIntBits(0.0f) & 4294967295L;
            } else {
                throw new RuntimeException();
            }
        } else {
            d dVar2 = this.f3370g0;
            if (dVar2 == null) {
                dVar2 = (d) x3.l.h(this, f.f3359a);
            }
            float f11 = cVar.f3043b;
            float a10 = dVar2.a(f11 - ((int) (j9 & 4294967295L)), cVar.f3045d - f11, Float.intBitsToFloat((int) (G & 4294967295L)));
            long floatToRawIntBits = Float.floatToRawIntBits(0.0f);
            long floatToRawIntBits2 = Float.floatToRawIntBits(a10);
            j10 = floatToRawIntBits << 32;
            j11 = floatToRawIntBits2 & 4294967295L;
        }
        return j10 | j11;
    }

    @Override // x3.v
    public final void n(long j7) {
        int g5;
        long j9;
        long j10;
        long j11;
        long j12 = this.f3374k0;
        this.f3374k0 = j7;
        int ordinal = this.f3367d0.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                g5 = s8.j.g((int) (j7 >> 32), (int) (j12 >> 32));
            } else {
                throw new RuntimeException();
            }
        } else {
            g5 = s8.j.g((int) (j7 & 4294967295L), (int) (j12 & 4294967295L));
        }
        if (g5 < 0) {
            if (!this.f3369f0) {
                if (this.f3367d0 == n1.P) {
                    j10 = 0 << 32;
                    j11 = ((int) (j12 & 4294967295L)) - ((int) (j7 & 4294967295L));
                } else {
                    j10 = (((int) (j12 >> 32)) - ((int) (j7 >> 32))) << 32;
                    j11 = 0;
                }
                j9 = j10 | (j11 & 4294967295L);
            } else {
                j9 = 0;
            }
            long j13 = j9;
            e3.c cVar = (e3.c) this.f3371h0.a();
            if (cVar != null && !this.f3375l0 && !this.f3373j0 && P0(this, cVar, j12, 0L, 2) && !P0(this, cVar, 0L, j13, 1)) {
                this.f3373j0 = true;
                Q0(j13);
            }
        }
    }
}
