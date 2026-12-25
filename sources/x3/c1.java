package x3;

import android.graphics.Paint;
import android.graphics.RenderNode;
import android.os.Build;
import android.view.ViewParent;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c1 extends n0 implements v3.m0, v3.u, n1 {
    public static final f3.l0 B0 = new f3.l0();
    public static final u C0 = new u();
    public static final float[] D0 = f3.d0.a();
    public static final a1 E0 = new a1(0);
    public static final a1 F0 = new a1(1);
    public l1 A0;

    /* renamed from: d0, reason: collision with root package name */
    public final f0 f9264d0;

    /* renamed from: e0, reason: collision with root package name */
    public c1 f9265e0;

    /* renamed from: f0, reason: collision with root package name */
    public c1 f9266f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f9267g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f9268h0;

    /* renamed from: i0, reason: collision with root package name */
    public r8.c f9269i0;

    /* renamed from: j0, reason: collision with root package name */
    public u4.c f9270j0;

    /* renamed from: k0, reason: collision with root package name */
    public u4.m f9271k0;

    /* renamed from: m0, reason: collision with root package name */
    public v3.o0 f9273m0;

    /* renamed from: n0, reason: collision with root package name */
    public y0.c0 f9274n0;

    /* renamed from: p0, reason: collision with root package name */
    public float f9276p0;

    /* renamed from: q0, reason: collision with root package name */
    public e3.a f9277q0;

    /* renamed from: r0, reason: collision with root package name */
    public u f9278r0;

    /* renamed from: t0, reason: collision with root package name */
    public boolean f9280t0;

    /* renamed from: u0, reason: collision with root package name */
    public boolean f9281u0;
    public i3.b v0;

    /* renamed from: w0, reason: collision with root package name */
    public f3.r f9282w0;

    /* renamed from: x0, reason: collision with root package name */
    public a3.g f9283x0;

    /* renamed from: z0, reason: collision with root package name */
    public boolean f9285z0;

    /* renamed from: l0, reason: collision with root package name */
    public float f9272l0 = 0.8f;

    /* renamed from: o0, reason: collision with root package name */
    public long f9275o0 = 0;

    /* renamed from: s0, reason: collision with root package name */
    public f3.o0 f9279s0 = f3.y.f3602b;

    /* renamed from: y0, reason: collision with root package name */
    public final b1 f9284y0 = new b1(this, 1);

    public c1(f0 f0Var) {
        this.f9264d0 = f0Var;
        this.f9270j0 = f0Var.f9305o0;
        this.f9271k0 = f0Var.f9306p0;
    }

    public static c1 r1(v3.u uVar) {
        v3.l0 l0Var;
        c1 c1Var;
        if (uVar instanceof v3.l0) {
            l0Var = (v3.l0) uVar;
        } else {
            l0Var = null;
        }
        if (l0Var != null && (c1Var = l0Var.P.f9366d0) != null) {
            return c1Var;
        }
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator", uVar);
        return (c1) uVar;
    }

    @Override // x3.n1
    public final boolean A() {
        if (this.A0 != null && !this.f9267g0 && this.f9264d0.H()) {
            return true;
        }
        return false;
    }

    @Override // v3.u
    public final long C(long j7) {
        if (!X0().f9666c0) {
            u3.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return D(v3.x.h(this), ((y3.t) i0.a(this.f9264d0)).D(j7));
    }

    @Override // v3.u
    public final long D(v3.u uVar, long j7) {
        if (uVar instanceof v3.l0) {
            v3.l0 l0Var = (v3.l0) uVar;
            l0Var.P.f9366d0.g1();
            return l0Var.D(this, j7 ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        c1 r12 = r1(uVar);
        r12.g1();
        c1 T0 = T0(r12);
        while (r12 != T0) {
            l1 l1Var = r12.A0;
            if (l1Var != null) {
                j7 = ((y3.l1) l1Var).d(j7, false);
            }
            j7 = f2.h.f0(j7, r12.f9275o0);
            r12 = r12.f9266f0;
            s8.j.c(r12);
        }
        return N0(T0, j7);
    }

    @Override // x3.n0
    public final boolean D0() {
        if (this.f9273m0 != null) {
            return true;
        }
        return false;
    }

    @Override // x3.n0
    public final f0 E0() {
        return this.f9264d0;
    }

    @Override // v3.u
    public final boolean F() {
        return X0().f9666c0;
    }

    @Override // x3.n0
    public final v3.o0 F0() {
        v3.o0 o0Var = this.f9273m0;
        if (o0Var != null) {
            return o0Var;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    @Override // x3.n0
    public final n0 G0() {
        return this.f9266f0;
    }

    @Override // v3.u
    public final void H(float[] fArr) {
        m1 a10 = i0.a(this.f9264d0);
        c1 r12 = r1(v3.x.h(this));
        u1(r12, fArr);
        if (a10 instanceof r3.g) {
            ((y3.t) ((r3.g) a10)).o(fArr);
            return;
        }
        long a11 = r12.a(0L);
        if ((9223372034707292159L & a11) != 9205357640488583168L) {
            f3.d0.f(fArr, Float.intBitsToFloat((int) (a11 >> 32)), Float.intBitsToFloat((int) (a11 & 4294967295L)));
        }
    }

    @Override // x3.n0
    public final long H0() {
        return this.f9275o0;
    }

    @Override // v3.u
    public final e3.c K(v3.u uVar, boolean z3) {
        if (!X0().f9666c0) {
            u3.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!uVar.F()) {
            u3.a.b("LayoutCoordinates " + uVar + " is not attached!");
        }
        c1 r12 = r1(uVar);
        r12.g1();
        c1 T0 = T0(r12);
        e3.a aVar = this.f9277q0;
        if (aVar == null) {
            aVar = new e3.a();
            this.f9277q0 = aVar;
        }
        aVar.f3038b = 0.0f;
        aVar.f3039c = 0.0f;
        aVar.f3040d = (int) (uVar.M() >> 32);
        aVar.e = (int) (uVar.M() & 4294967295L);
        while (r12 != T0) {
            r12.o1(aVar, z3, false);
            if (aVar.f()) {
                return e3.c.e;
            }
            r12 = r12.f9266f0;
            s8.j.c(r12);
        }
        M0(T0, aVar, z3);
        return new e3.c(aVar.f3038b, aVar.f3039c, aVar.f3040d, aVar.e);
    }

    @Override // x3.n0
    public final void L0() {
        o0(this.f9275o0, this.f9276p0, this.f9269i0);
    }

    @Override // v3.u
    public final long M() {
        return this.R;
    }

    public final void M0(c1 c1Var, e3.a aVar, boolean z3) {
        if (c1Var != this) {
            c1 c1Var2 = this.f9266f0;
            if (c1Var2 != null) {
                c1Var2.M0(c1Var, aVar, z3);
            }
            long j7 = this.f9275o0;
            float f10 = (int) (j7 >> 32);
            aVar.f3038b -= f10;
            aVar.f3040d -= f10;
            float f11 = (int) (j7 & 4294967295L);
            aVar.f3039c -= f11;
            aVar.e -= f11;
            l1 l1Var = this.A0;
            if (l1Var != null) {
                ((y3.l1) l1Var).c(aVar, true);
                if (this.f9268h0 && z3) {
                    long j9 = this.R;
                    aVar.e(0.0f, 0.0f, (int) (j9 >> 32), (int) (j9 & 4294967295L));
                }
            }
        }
    }

    @Override // v3.u
    public final long N(long j7) {
        if (!X0().f9666c0) {
            u3.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        g1();
        while (this != null) {
            f0 f0Var = this.f9264d0;
            if (this == f0Var.v0.f9445d && !f0Var.R) {
                long b10 = ((y3.t) i0.a(f0Var)).getRectManager().b(f0Var);
                if (!u4.j.a(b10, 9223372034707292159L)) {
                    return f2.h.f0(j7, b10);
                }
            }
            l1 l1Var = this.A0;
            if (l1Var != null) {
                j7 = ((y3.l1) l1Var).d(j7, false);
            }
            j7 = f2.h.f0(j7, this.f9275o0);
            this = this.f9266f0;
        }
        return j7;
    }

    public final long N0(c1 c1Var, long j7) {
        if (c1Var == this) {
            return j7;
        }
        c1 c1Var2 = this.f9266f0;
        if (c1Var2 != null && !s8.j.b(c1Var, c1Var2)) {
            return U0(c1Var2.N0(c1Var, j7));
        }
        return U0(j7);
    }

    public final long O0(long j7) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32)) - h0();
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L)) - e0();
        float max = Math.max(0.0f, intBitsToFloat / 2.0f);
        float max2 = Math.max(0.0f, intBitsToFloat2 / 2.0f);
        return (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max2) & 4294967295L);
    }

    public final float P0(long j7, long j9) {
        float h02;
        float e02;
        if (h0() >= Float.intBitsToFloat((int) (j9 >> 32)) && e0() >= Float.intBitsToFloat((int) (j9 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long O0 = O0(j9);
        float intBitsToFloat = Float.intBitsToFloat((int) (O0 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (O0 & 4294967295L));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j7 >> 32));
        if (intBitsToFloat3 < 0.0f) {
            h02 = -intBitsToFloat3;
        } else {
            h02 = intBitsToFloat3 - h0();
        }
        float max = Math.max(0.0f, h02);
        float intBitsToFloat4 = Float.intBitsToFloat((int) (j7 & 4294967295L));
        if (intBitsToFloat4 < 0.0f) {
            e02 = -intBitsToFloat4;
        } else {
            e02 = intBitsToFloat4 - e0();
        }
        float max2 = Math.max(0.0f, e02);
        long floatToRawIntBits = (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max2) & 4294967295L);
        if (intBitsToFloat > 0.0f || intBitsToFloat2 > 0.0f) {
            int i10 = (int) (floatToRawIntBits >> 32);
            if (Float.intBitsToFloat(i10) <= intBitsToFloat) {
                int i11 = (int) (floatToRawIntBits & 4294967295L);
                if (Float.intBitsToFloat(i11) <= intBitsToFloat2) {
                    float intBitsToFloat5 = Float.intBitsToFloat(i10);
                    float intBitsToFloat6 = Float.intBitsToFloat(i11);
                    return (intBitsToFloat6 * intBitsToFloat6) + (intBitsToFloat5 * intBitsToFloat5);
                }
            }
        }
        return Float.POSITIVE_INFINITY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b  */
    /* JADX WARN: Type inference failed for: r25v0, types: [x3.c1] */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4, types: [float] */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q0(f3.r r26, i3.b r27) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.c1.Q0(f3.r, i3.b):void");
    }

    @Override // v3.u
    public final void R(v3.u uVar, float[] fArr) {
        c1 r12 = r1(uVar);
        r12.g1();
        c1 T0 = T0(r12);
        f3.d0.d(fArr);
        r12.u1(T0, fArr);
        t1(T0, fArr);
    }

    public final void R0(f3.r rVar, i3.b bVar) {
        c1 c1Var;
        f3.r rVar2;
        i3.b bVar2;
        y2.q Y0 = Y0(4);
        if (Y0 == null) {
            m1(rVar, bVar);
            return;
        }
        f0 f0Var = this.f9264d0;
        f0Var.getClass();
        h0 sharedDrawScope = ((y3.t) i0.a(f0Var)).getSharedDrawScope();
        long G = f2.b.G(this.R);
        sharedDrawScope.getClass();
        m2.e eVar = null;
        while (Y0 != null) {
            if (Y0 instanceof n) {
                c1Var = this;
                rVar2 = rVar;
                bVar2 = bVar;
                sharedDrawScope.d(rVar2, G, c1Var, (n) Y0, bVar2);
            } else {
                c1Var = this;
                rVar2 = rVar;
                bVar2 = bVar;
                if ((Y0.R & 4) != 0 && (Y0 instanceof k)) {
                    int i10 = 0;
                    for (y2.q qVar = ((k) Y0).f9352e0; qVar != null; qVar = qVar.U) {
                        if ((qVar.R & 4) != 0) {
                            i10++;
                            if (i10 == 1) {
                                Y0 = qVar;
                            } else {
                                if (eVar == null) {
                                    eVar = new m2.e(new y2.q[16]);
                                }
                                if (Y0 != null) {
                                    eVar.b(Y0);
                                    Y0 = null;
                                }
                                eVar.b(qVar);
                            }
                        }
                    }
                    if (i10 == 1) {
                        rVar = rVar2;
                        this = c1Var;
                        bVar = bVar2;
                    }
                }
            }
            Y0 = l.e(eVar);
            rVar = rVar2;
            this = c1Var;
            bVar = bVar2;
        }
    }

    public abstract void S0();

    public final c1 T0(c1 c1Var) {
        f0 f0Var = c1Var.f9264d0;
        f0 f0Var2 = this.f9264d0;
        if (f0Var == f0Var2) {
            y2.q X0 = c1Var.X0();
            y2.q X02 = X0();
            if (!X02.P.f9666c0) {
                u3.a.b("visitLocalAncestors called on an unattached node");
            }
            for (y2.q qVar = X02.P.T; qVar != null; qVar = qVar.T) {
                if ((qVar.R & 2) != 0 && qVar == X0) {
                    return c1Var;
                }
            }
            return this;
        }
        while (f0Var.f9296f0 > f0Var2.f9296f0) {
            f0Var = f0Var.u();
            s8.j.c(f0Var);
        }
        f0 f0Var3 = f0Var2;
        while (f0Var3.f9296f0 > f0Var.f9296f0) {
            f0Var3 = f0Var3.u();
            s8.j.c(f0Var3);
        }
        while (f0Var != f0Var3) {
            f0Var = f0Var.u();
            f0Var3 = f0Var3.u();
            if (f0Var == null || f0Var3 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (f0Var3 != f0Var2) {
            if (f0Var != c1Var.f9264d0) {
                return f0Var.v0.f9444c;
            }
            return c1Var;
        }
        return this;
    }

    public final long U0(long j7) {
        long j9 = this.f9275o0;
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32)) - ((int) (j9 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L)) - ((int) (j9 & 4294967295L));
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
        l1 l1Var = this.A0;
        if (l1Var != null) {
            return ((y3.l1) l1Var).d(floatToRawIntBits, true);
        }
        return floatToRawIntBits;
    }

    public abstract o0 V0();

    public final long W0() {
        return this.f9270j0.Y(this.f9264d0.f9307q0.g());
    }

    public abstract y2.q X0();

    public final y2.q Y0(int i10) {
        boolean g5 = d1.g(i10);
        y2.q X0 = X0();
        if (g5 || (X0 = X0.T) != null) {
            for (y2.q Z0 = Z0(g5); Z0 != null && (Z0.S & i10) != 0; Z0 = Z0.U) {
                if ((Z0.R & i10) != 0) {
                    return Z0;
                }
                if (Z0 == X0) {
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public final y2.q Z0(boolean z3) {
        y2.q X0;
        z0 z0Var = this.f9264d0.v0;
        if (z0Var.f9445d == this) {
            return z0Var.f9446f;
        }
        if (z3) {
            c1 c1Var = this.f9266f0;
            if (c1Var == null || (X0 = c1Var.X0()) == null) {
                return null;
            }
            return X0.U;
        }
        c1 c1Var2 = this.f9266f0;
        if (c1Var2 == null) {
            return null;
        }
        return c1Var2.X0();
    }

    @Override // v3.u
    public final long a(long j7) {
        if (!X0().f9666c0) {
            u3.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return ((y3.t) i0.a(this.f9264d0)).p(N(j7));
    }

    public final void a1(y2.q qVar, a1 a1Var, long j7, q qVar2, int i10, boolean z3) {
        if (qVar == null) {
            d1(a1Var, j7, qVar2, i10, z3);
            return;
        }
        int i11 = qVar2.R;
        y0.d0 d0Var = qVar2.P;
        qVar2.b(i11 + 1, d0Var.f9560b);
        qVar2.R++;
        d0Var.a(qVar);
        qVar2.Q.a(l.a(-1.0f, z3, false));
        a1(l.d(qVar, a1Var.b()), a1Var, j7, qVar2, i10, z3);
        qVar2.R = i11;
    }

    @Override // u4.c
    public final float b() {
        return this.f9264d0.f9305o0.b();
    }

    public final void b1(y2.q qVar, a1 a1Var, long j7, q qVar2, int i10, boolean z3, float f10) {
        if (qVar == null) {
            d1(a1Var, j7, qVar2, i10, z3);
            return;
        }
        int i11 = qVar2.R;
        y0.d0 d0Var = qVar2.P;
        qVar2.b(i11 + 1, d0Var.f9560b);
        qVar2.R++;
        d0Var.a(qVar);
        qVar2.Q.a(l.a(f10, z3, false));
        l1(l.d(qVar, a1Var.b()), a1Var, j7, qVar2, i10, z3, f10, true);
        qVar2.R = i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c2, code lost:
    
        if (x3.l.g(r18.a(), x3.l.a(r2, r7, false)) > 0) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c1(x3.a1 r15, long r16, x3.q r18, int r19, boolean r20) {
        /*
            r14 = this;
            r3 = r16
            r5 = r18
            r6 = r19
            int r0 = r15.b()
            y2.q r1 = r14.Y0(r0)
            boolean r0 = r14.x1(r3)
            r8 = 0
            r9 = 2139095040(0x7f800000, float:Infinity)
            r10 = 2147483647(0x7fffffff, float:NaN)
            r11 = 1
            if (r0 != 0) goto L4b
            if (r6 != r11) goto L4a
            long r11 = r14.W0()
            float r0 = r14.P0(r3, r11)
            int r2 = java.lang.Float.floatToRawIntBits(r0)
            r2 = r2 & r10
            if (r2 >= r9) goto L4a
            int r2 = r5.R
            int r7 = z.c.v(r5)
            if (r2 != r7) goto L35
            goto L43
        L35:
            long r7 = x3.l.a(r0, r8, r8)
            long r9 = r5.a()
            int r2 = x3.l.g(r9, r7)
            if (r2 <= 0) goto L4a
        L43:
            r7 = 0
            r2 = r15
            r8 = r0
            r0 = r14
            r0.b1(r1, r2, r3, r5, r6, r7, r8)
        L4a:
            return
        L4b:
            if (r1 != 0) goto L51
            r14.d1(r15, r16, r18, r19, r20)
            return
        L51:
            r0 = 32
            long r2 = r16 >> r0
            int r0 = (int) r2
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r16 & r2
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            r3 = 0
            int r4 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r4 < 0) goto L8f
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 < 0) goto L8f
            int r3 = r14.h0()
            float r3 = (float) r3
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L8f
            int r0 = r14.e0()
            float r0 = (float) r0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L8f
            r0 = r14
            r2 = r15
            r3 = r16
            r5 = r18
            r6 = r19
            r7 = r20
            r0.a1(r1, r2, r3, r5, r6, r7)
            return
        L8f:
            r3 = r16
            r5 = r18
            r6 = r19
            if (r6 != r11) goto La0
            long r12 = r14.W0()
            float r2 = r14.P0(r3, r12)
            goto La2
        La0:
            r2 = 2139095040(0x7f800000, float:Infinity)
        La2:
            int r7 = java.lang.Float.floatToRawIntBits(r2)
            r7 = r7 & r10
            if (r7 >= r9) goto Lc9
            int r7 = r5.R
            int r9 = z.c.v(r5)
            if (r7 != r9) goto Lb4
            r7 = r20
            goto Lc4
        Lb4:
            r7 = r20
            long r9 = x3.l.a(r2, r7, r8)
            long r12 = r5.a()
            int r9 = x3.l.g(r12, r9)
            if (r9 <= 0) goto Lcb
        Lc4:
            r9 = r11
        Lc5:
            r0 = r14
            r8 = r2
            r2 = r15
            goto Lcd
        Lc9:
            r7 = r20
        Lcb:
            r9 = r8
            goto Lc5
        Lcd:
            r0.l1(r1, r2, r3, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.c1.c1(x3.a1, long, x3.q, int, boolean):void");
    }

    public void d1(a1 a1Var, long j7, q qVar, int i10, boolean z3) {
        c1 c1Var = this.f9265e0;
        if (c1Var != null) {
            c1Var.c1(a1Var, c1Var.U0(j7), qVar, i10, z3);
        }
    }

    public final void e1() {
        l1 l1Var = this.A0;
        if (l1Var != null) {
            l1Var.invalidate();
            return;
        }
        c1 c1Var = this.f9266f0;
        if (c1Var != null) {
            c1Var.e1();
        }
    }

    public final boolean f1() {
        if (this.A0 != null && this.f9272l0 <= 0.0f) {
            return true;
        }
        c1 c1Var = this.f9266f0;
        if (c1Var != null) {
            return c1Var.f1();
        }
        return false;
    }

    @Override // v3.u
    public final long g(long j7) {
        if (!X0().f9666c0) {
            u3.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        v3.u h6 = v3.x.h(this);
        y3.t tVar = (y3.t) i0.a(this.f9264d0);
        tVar.z();
        return D(h6, e3.b.e(f3.d0.b(j7, tVar.R0), h6.N(0L)));
    }

    public final void g1() {
        this.f9264d0.f9312w0.b();
    }

    @Override // v3.p
    public final u4.m getLayoutDirection() {
        return this.f9264d0.f9306p0;
    }

    @Override // v3.u
    public final long h(long j7) {
        long N = N(j7);
        y3.t tVar = (y3.t) i0.a(this.f9264d0);
        tVar.z();
        return f3.d0.b(N, tVar.Q0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r7v7, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void h1() {
        r8.c cVar;
        y2.q qVar;
        boolean g5 = d1.g(128);
        y2.q Z0 = Z0(g5);
        if (Z0 != null && (Z0.P.S & 128) != 0) {
            w2.f e = w2.q.e();
            if (e != null) {
                cVar = e.e();
            } else {
                cVar = null;
            }
            w2.f h6 = w2.q.h(e);
            try {
                if (g5) {
                    qVar = X0();
                } else {
                    qVar = X0().T;
                    if (qVar == null) {
                    }
                }
                for (y2.q Z02 = Z0(g5); Z02 != null; Z02 = Z02.U) {
                    if ((Z02.S & 128) == 0) {
                        break;
                    }
                    if ((Z02.R & 128) != 0) {
                        k kVar = Z02;
                        ?? r82 = 0;
                        while (kVar != 0) {
                            if (kVar instanceof v) {
                                ((v) kVar).n(this.R);
                            } else if ((kVar.R & 128) != 0 && (kVar instanceof k)) {
                                y2.q qVar2 = kVar.f9352e0;
                                int i10 = 0;
                                kVar = kVar;
                                r82 = r82;
                                while (qVar2 != null) {
                                    if ((qVar2.R & 128) != 0) {
                                        i10++;
                                        r82 = r82;
                                        if (i10 == 1) {
                                            kVar = qVar2;
                                        } else {
                                            if (r82 == 0) {
                                                r82 = new m2.e(new y2.q[16]);
                                            }
                                            if (kVar != 0) {
                                                r82.b(kVar);
                                                kVar = 0;
                                            }
                                            r82.b(qVar2);
                                        }
                                    }
                                    qVar2 = qVar2.U;
                                    kVar = kVar;
                                    r82 = r82;
                                }
                                if (i10 == 1) {
                                }
                            }
                            kVar = l.e(r82);
                        }
                    }
                    if (Z02 == qVar) {
                        break;
                    }
                }
            } finally {
                w2.q.k(e, h6, cVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // v3.c1, v3.m0
    public final Object i() {
        f0 f0Var = this.f9264d0;
        if (!f0Var.v0.d(64)) {
            return null;
        }
        X0();
        Object obj = null;
        for (y2.q qVar = f0Var.v0.e; qVar != null; qVar = qVar.T) {
            if ((qVar.R & 64) != 0) {
                k kVar = qVar;
                ?? r52 = 0;
                while (kVar != 0) {
                    if (kVar instanceof p1) {
                        obj = ((p1) kVar).s0(f0Var.f9305o0, obj);
                    } else if ((kVar.R & 64) != 0 && (kVar instanceof k)) {
                        y2.q qVar2 = kVar.f9352e0;
                        int i10 = 0;
                        kVar = kVar;
                        r52 = r52;
                        while (qVar2 != null) {
                            if ((qVar2.R & 64) != 0) {
                                i10++;
                                r52 = r52;
                                if (i10 == 1) {
                                    kVar = qVar2;
                                } else {
                                    if (r52 == 0) {
                                        r52 = new m2.e(new y2.q[16]);
                                    }
                                    if (kVar != 0) {
                                        r52.b(kVar);
                                        kVar = 0;
                                    }
                                    r52.b(qVar2);
                                }
                            }
                            qVar2 = qVar2.U;
                            kVar = kVar;
                            r52 = r52;
                        }
                        if (i10 == 1) {
                        }
                    }
                    kVar = l.e(r52);
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void i1() {
        boolean g5 = d1.g(4194304);
        y2.q X0 = X0();
        if (g5 || (X0 = X0.T) != null) {
            for (y2.q Z0 = Z0(g5); Z0 != null && (Z0.S & 4194304) != 0; Z0 = Z0.U) {
                if ((Z0.R & 4194304) != 0) {
                    k kVar = Z0;
                    ?? r52 = 0;
                    while (kVar != 0) {
                        if (kVar instanceof v) {
                            ((v) kVar).w0(this);
                        } else if ((kVar.R & 4194304) != 0 && (kVar instanceof k)) {
                            y2.q qVar = kVar.f9352e0;
                            int i10 = 0;
                            kVar = kVar;
                            r52 = r52;
                            while (qVar != null) {
                                if ((qVar.R & 4194304) != 0) {
                                    i10++;
                                    r52 = r52;
                                    if (i10 == 1) {
                                        kVar = qVar;
                                    } else {
                                        if (r52 == 0) {
                                            r52 = new m2.e(new y2.q[16]);
                                        }
                                        if (kVar != 0) {
                                            r52.b(kVar);
                                            kVar = 0;
                                        }
                                        r52.b(qVar);
                                    }
                                }
                                qVar = qVar.U;
                                kVar = kVar;
                                r52 = r52;
                            }
                            if (i10 == 1) {
                            }
                        }
                        kVar = l.e(r52);
                    }
                }
                if (Z0 == X0) {
                    return;
                }
            }
        }
    }

    @Override // u4.c
    public final float j() {
        return this.f9264d0.f9305o0.j();
    }

    public final void j1() {
        this.f9267g0 = true;
        this.f9284y0.a();
        p1();
        if (!u4.j.a(this.f9275o0, 0L)) {
            this.f9264d0.N();
        }
    }

    public final void k1() {
        boolean g5 = d1.g(1048576);
        y2.q Z0 = Z0(g5);
        if (Z0 != null && (Z0.P.S & 1048576) != 0) {
            y2.q X0 = X0();
            if (g5 || (X0 = X0.T) != null) {
                for (y2.q Z02 = Z0(g5); Z02 != null && (Z02.S & 1048576) != 0; Z02 = Z02.U) {
                    if ((Z02.R & 1048576) != 0) {
                        y2.q qVar = Z02;
                        m2.e eVar = null;
                        while (qVar != null) {
                            if ((qVar.R & 1048576) != 0 && (qVar instanceof k)) {
                                int i10 = 0;
                                for (y2.q qVar2 = ((k) qVar).f9352e0; qVar2 != null; qVar2 = qVar2.U) {
                                    if ((qVar2.R & 1048576) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            qVar = qVar2;
                                        } else {
                                            if (eVar == null) {
                                                eVar = new m2.e(new y2.q[16]);
                                            }
                                            if (qVar != null) {
                                                eVar.b(qVar);
                                                qVar = null;
                                            }
                                            eVar.b(qVar2);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            qVar = l.e(eVar);
                        }
                    }
                    if (Z02 == X0) {
                        return;
                    }
                }
            }
        }
    }

    @Override // v3.u
    public final v3.u l() {
        boolean z3 = X0().f9666c0;
        f0 f0Var = this.f9264d0;
        if (!z3) {
            StringBuilder sb2 = new StringBuilder("LayoutCoordinate operations are only valid when isAttached is true");
            for (f0 f0Var2 = f0Var; f0Var2 != null; f0Var2 = f0Var2.u()) {
                sb2.append("\n|");
                sb2.append(f0Var2);
                sb2.append(" isAttached=");
                sb2.append(f0Var2.H());
                sb2.append(" modifier=");
                sb2.append(f0Var2.A0);
                sb2.append(" tail=");
                sb2.append(X0());
            }
            u3.a.b(sb2.toString());
        }
        g1();
        return f0Var.v0.f9445d.f9266f0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0065  */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r3v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r4v10, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l1(y2.q r21, x3.a1 r22, long r23, x3.q r25, int r26, boolean r27, float r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.c1.l1(y2.q, x3.a1, long, x3.q, int, boolean, float, boolean):void");
    }

    public abstract void m1(f3.r rVar, i3.b bVar);

    public final void n1(long j7, float f10, r8.c cVar) {
        v1(cVar, false);
        boolean a10 = u4.j.a(this.f9275o0, j7);
        f0 f0Var = this.f9264d0;
        if (!a10) {
            ((y3.t) i0.a(f0Var)).J(-4.0f);
            this.f9275o0 = j7;
            f0Var.f9312w0.f9347p.w0();
            l1 l1Var = this.A0;
            if (l1Var != null) {
                ((y3.l1) l1Var).e(j7);
            } else {
                c1 c1Var = this.f9266f0;
                if (c1Var != null) {
                    c1Var.e1();
                }
            }
            f0Var.N();
            n0.J0(this);
            m1 m1Var = f0Var.f9294d0;
            if (m1Var != null) {
                ((y3.t) m1Var).v(f0Var);
            }
        }
        this.f9276p0 = f10;
        if (this == f0Var.v0.f9445d) {
            ((y3.t) i0.a(f0Var)).getRectManager().e(f0Var, false);
        }
        if (!this.Z) {
            w0(F0());
        }
    }

    public final void o1(e3.a aVar, boolean z3, boolean z10) {
        l1 l1Var = this.A0;
        if (l1Var != null) {
            if (this.f9268h0) {
                if (z10) {
                    long W0 = W0();
                    float intBitsToFloat = Float.intBitsToFloat((int) (W0 >> 32)) / 2.0f;
                    float intBitsToFloat2 = Float.intBitsToFloat((int) (W0 & 4294967295L)) / 2.0f;
                    long j7 = this.R;
                    aVar.e(-intBitsToFloat, -intBitsToFloat2, ((int) (j7 >> 32)) + intBitsToFloat, ((int) (j7 & 4294967295L)) + intBitsToFloat2);
                } else if (z3) {
                    long j9 = this.R;
                    aVar.e(0.0f, 0.0f, (int) (j9 >> 32), (int) (j9 & 4294967295L));
                }
                if (aVar.f()) {
                    return;
                }
            }
            ((y3.l1) l1Var).c(aVar, false);
        }
        long j10 = this.f9275o0;
        float f10 = (int) (j10 >> 32);
        aVar.f3038b += f10;
        aVar.f3040d += f10;
        float f11 = (int) (j10 & 4294967295L);
        aVar.f3039c += f11;
        aVar.e += f11;
    }

    public final void p1() {
        if (this.A0 != null) {
            v1(null, false);
            this.f9264d0.W(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [m2.e] */
    public final void q1(v3.o0 o0Var) {
        c1 c1Var;
        v3.o0 o0Var2 = this.f9273m0;
        if (o0Var != o0Var2) {
            this.f9273m0 = o0Var;
            f0 f0Var = this.f9264d0;
            int i10 = 0;
            if (o0Var2 == null || o0Var.b() != o0Var2.b() || o0Var.a() != o0Var2.a()) {
                int b10 = o0Var.b();
                int a10 = o0Var.a();
                l1 l1Var = this.A0;
                if (l1Var != null) {
                    ((y3.l1) l1Var).f((b10 << 32) | (a10 & 4294967295L));
                } else if (f0Var.I() && (c1Var = this.f9266f0) != null) {
                    c1Var.e1();
                }
                q0((a10 & 4294967295L) | (b10 << 32));
                if (this.f9269i0 != null) {
                    w1(false);
                }
                boolean g5 = d1.g(4);
                y2.q X0 = X0();
                if (g5 || (X0 = X0.T) != null) {
                    for (y2.q Z0 = Z0(g5); Z0 != null && (Z0.S & 4) != 0; Z0 = Z0.U) {
                        if ((Z0.R & 4) != 0) {
                            k kVar = Z0;
                            ?? r92 = 0;
                            while (kVar != 0) {
                                if (kVar instanceof n) {
                                    ((n) kVar).q0();
                                } else if ((kVar.R & 4) != 0 && (kVar instanceof k)) {
                                    y2.q qVar = kVar.f9352e0;
                                    int i11 = 0;
                                    kVar = kVar;
                                    r92 = r92;
                                    while (qVar != null) {
                                        if ((qVar.R & 4) != 0) {
                                            i11++;
                                            r92 = r92;
                                            if (i11 == 1) {
                                                kVar = qVar;
                                            } else {
                                                if (r92 == 0) {
                                                    r92 = new m2.e(new y2.q[16]);
                                                }
                                                if (kVar != 0) {
                                                    r92.b(kVar);
                                                    kVar = 0;
                                                }
                                                r92.b(qVar);
                                            }
                                        }
                                        qVar = qVar.U;
                                        kVar = kVar;
                                        r92 = r92;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                kVar = l.e(r92);
                            }
                        }
                        if (Z0 == X0) {
                            break;
                        }
                    }
                }
                m1 m1Var = f0Var.f9294d0;
                if (m1Var != null) {
                    ((y3.t) m1Var).v(f0Var);
                }
            }
            y0.c0 c0Var = this.f9274n0;
            if ((c0Var != null && c0Var.e != 0) || !o0Var.d().isEmpty()) {
                y0.c0 c0Var2 = this.f9274n0;
                Map d10 = o0Var.d();
                if (c0Var2 != null && c0Var2.e == d10.size()) {
                    Object[] objArr = c0Var2.f9555b;
                    int[] iArr = c0Var2.f9556c;
                    long[] jArr = c0Var2.f9554a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i12 = 0;
                        loop0: while (true) {
                            long j7 = jArr[i12];
                            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i13 = 8 - ((~(i12 - length)) >>> 31);
                                for (int i14 = i10; i14 < i13; i14++) {
                                    if ((255 & j7) < 128) {
                                        int i15 = (i12 << 3) + i14;
                                        Object obj = objArr[i15];
                                        int i16 = iArr[i15];
                                        Integer num = (Integer) d10.get((v3.a) obj);
                                        if (num == null || num.intValue() != i16) {
                                            break loop0;
                                        }
                                    }
                                    j7 >>= 8;
                                }
                                if (i13 != 8) {
                                    return;
                                }
                            }
                            if (i12 != length) {
                                i12++;
                                i10 = 0;
                            } else {
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                }
                f0Var.f9312w0.f9347p.f9425m0.f();
                y0.c0 c0Var3 = this.f9274n0;
                if (c0Var3 == null) {
                    y0.c0 c0Var4 = y0.l0.f9589a;
                    c0Var3 = new y0.c0();
                    this.f9274n0 = c0Var3;
                }
                c0Var3.a();
                for (Map.Entry entry : o0Var.d().entrySet()) {
                    c0Var3.g(((Number) entry.getValue()).intValue(), entry.getKey());
                }
            }
        }
    }

    public final e3.c s1() {
        if (X0().f9666c0) {
            v3.u h6 = v3.x.h(this);
            e3.a aVar = this.f9277q0;
            if (aVar == null) {
                aVar = new e3.a();
                this.f9277q0 = aVar;
            }
            long O0 = O0(W0());
            int i10 = (int) (O0 >> 32);
            aVar.f3038b = -Float.intBitsToFloat(i10);
            int i11 = (int) (O0 & 4294967295L);
            aVar.f3039c = -Float.intBitsToFloat(i11);
            aVar.f3040d = Float.intBitsToFloat(i10) + h0();
            aVar.e = Float.intBitsToFloat(i11) + e0();
            while (this != h6) {
                this.o1(aVar, false, true);
                if (!aVar.f()) {
                    this = this.f9266f0;
                    s8.j.c(this);
                }
            }
            return new e3.c(aVar.f3038b, aVar.f3039c, aVar.f3040d, aVar.e);
        }
        return e3.c.e;
    }

    @Override // v3.u
    public final long t(v3.u uVar, long j7) {
        return D(uVar, j7);
    }

    public final void t1(c1 c1Var, float[] fArr) {
        float[] a10;
        if (!s8.j.b(c1Var, this)) {
            c1 c1Var2 = this.f9266f0;
            s8.j.c(c1Var2);
            c1Var2.t1(c1Var, fArr);
            if (!u4.j.a(this.f9275o0, 0L)) {
                float[] fArr2 = D0;
                f3.d0.d(fArr2);
                long j7 = this.f9275o0;
                f3.d0.f(fArr2, -((int) (j7 >> 32)), -((int) (j7 & 4294967295L)));
                f3.d0.e(fArr, fArr2);
            }
            l1 l1Var = this.A0;
            if (l1Var != null && (a10 = ((y3.l1) l1Var).a()) != null) {
                f3.d0.e(fArr, a10);
            }
        }
    }

    @Override // v3.u
    public final v3.u u() {
        if (!X0().f9666c0) {
            u3.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        g1();
        return this.f9266f0;
    }

    public final void u1(c1 c1Var, float[] fArr) {
        while (!this.equals(c1Var)) {
            l1 l1Var = this.A0;
            if (l1Var != null) {
                f3.d0.e(fArr, ((y3.l1) l1Var).b());
            }
            if (!u4.j.a(this.f9275o0, 0L)) {
                float[] fArr2 = D0;
                f3.d0.d(fArr2);
                f3.d0.f(fArr2, (int) (r0 >> 32), (int) (r0 & 4294967295L));
                f3.d0.e(fArr, fArr2);
            }
            this = this.f9266f0;
            s8.j.c(this);
        }
    }

    public final void v1(r8.c cVar, boolean z3) {
        boolean z10;
        m1 m1Var;
        m2.e eVar;
        Reference poll;
        a3.g gVar;
        m2.e eVar2;
        Reference poll2;
        Object obj;
        f0 f0Var = this.f9264d0;
        if (!z3 && this.f9269i0 == cVar && s8.j.b(this.f9270j0, f0Var.f9305o0) && this.f9271k0 == f0Var.f9306p0) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.f9270j0 = f0Var.f9305o0;
        this.f9271k0 = f0Var.f9306p0;
        boolean H = f0Var.H();
        b1 b1Var = this.f9284y0;
        if (H && cVar != null) {
            this.f9269i0 = cVar;
            if (this.A0 == null) {
                m1 a10 = i0.a(f0Var);
                a3.g gVar2 = this.f9283x0;
                if (gVar2 == null) {
                    a3.g gVar3 = new a3.g(2, this, new b1(this, 0));
                    this.f9283x0 = gVar3;
                    gVar = gVar3;
                } else {
                    gVar = gVar2;
                }
                y3.t tVar = (y3.t) a10;
                j1 j1Var = tVar.f9811l1;
                do {
                    ReferenceQueue referenceQueue = (ReferenceQueue) j1Var.f9350b;
                    eVar2 = (m2.e) j1Var.f9349a;
                    poll2 = referenceQueue.poll();
                    if (poll2 != null) {
                        eVar2.j(poll2);
                    }
                } while (poll2 != null);
                while (true) {
                    int i10 = eVar2.R;
                    if (i10 != 0) {
                        obj = ((Reference) eVar2.k(i10 - 1)).get();
                        if (obj != null) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                l1 l1Var = (l1) obj;
                if (l1Var != null) {
                    y3.l1 l1Var2 = (y3.l1) l1Var;
                    f3.w wVar = l1Var2.Q;
                    if (wVar != null) {
                        if (!l1Var2.P.f4657s) {
                            u3.a.a("layer should have been released before reuse");
                        }
                        l1Var2.P = wVar.b();
                        l1Var2.V = false;
                        l1Var2.S = gVar;
                        l1Var2.T = b1Var;
                        l1Var2.f9760f0 = false;
                        l1Var2.f9761g0 = false;
                        l1Var2.f9762h0 = true;
                        f3.d0.d(l1Var2.W);
                        float[] fArr = l1Var2.X;
                        if (fArr != null) {
                            f3.d0.d(fArr);
                        }
                        l1Var2.f9758d0 = f3.r0.f3579b;
                        l1Var2.f9763i0 = false;
                        long j7 = Integer.MAX_VALUE;
                        l1Var2.U = (j7 & 4294967295L) | (j7 << 32);
                        l1Var2.f9759e0 = null;
                        l1Var2.f9757c0 = 0;
                    } else {
                        throw e2.a.c("currently reuse is only supported when we manage the layer lifecycle");
                    }
                } else {
                    l1Var = new y3.l1(tVar.getGraphicsContext().b(), tVar.getGraphicsContext(), tVar, gVar, b1Var);
                }
                y3.l1 l1Var3 = (y3.l1) l1Var;
                l1Var3.f(this.R);
                l1Var3.e(this.f9275o0);
                this.A0 = l1Var;
                w1(true);
                f0Var.f9315z0 = true;
                b1Var.a();
                return;
            }
            if (z10) {
                w1(true);
                return;
            }
            return;
        }
        this.f9269i0 = null;
        l1 l1Var4 = this.A0;
        if (l1Var4 != null) {
            y3.l1 l1Var5 = (y3.l1) l1Var4;
            y3.t tVar2 = l1Var5.R;
            if (!f3.y.q(l1Var5.b())) {
                f0Var.N();
            }
            l1Var5.S = null;
            l1Var5.T = null;
            l1Var5.V = true;
            if (l1Var5.Y) {
                l1Var5.Y = false;
                tVar2.t(l1Var5, false);
            }
            f3.w wVar2 = l1Var5.Q;
            if (wVar2 != null) {
                wVar2.a(l1Var5.P);
                j1 j1Var2 = tVar2.f9811l1;
                do {
                    ReferenceQueue referenceQueue2 = (ReferenceQueue) j1Var2.f9350b;
                    eVar = (m2.e) j1Var2.f9349a;
                    poll = referenceQueue2.poll();
                    if (poll != null) {
                        eVar.j(poll);
                    }
                } while (poll != null);
                eVar.b(new WeakReference(l1Var5, (ReferenceQueue) j1Var2.f9350b));
                tVar2.v0.j(l1Var5);
            }
            f0Var.f9315z0 = true;
            b1Var.a();
            if (X0().f9666c0 && f0Var.I() && (m1Var = f0Var.f9294d0) != null) {
                ((y3.t) m1Var).v(f0Var);
            }
        }
        this.A0 = null;
        this.f9285z0 = false;
    }

    public final void w1(boolean z3) {
        long j7;
        long j9;
        char c10;
        y3.t tVar;
        int i10;
        boolean z10;
        y3.t tVar2;
        boolean z11;
        m1 m1Var;
        r8.a aVar;
        int i11;
        r8.a aVar2;
        l1 l1Var = this.A0;
        if (l1Var != null) {
            r8.c cVar = this.f9269i0;
            if (cVar != null) {
                f3.l0 l0Var = B0;
                l0Var.a();
                f0 f0Var = this.f9264d0;
                l0Var.f3549e0 = f0Var.f9305o0;
                l0Var.f3550f0 = f0Var.f9306p0;
                l0Var.f3548d0 = f2.b.G(this.R);
                ((y3.t) i0.a(f0Var)).getSnapshotObserver().f9372a.c(this, d.U, new c3.b(5, cVar, this));
                u uVar = this.f9278r0;
                if (uVar == null) {
                    uVar = new u();
                    this.f9278r0 = uVar;
                }
                u uVar2 = C0;
                uVar2.getClass();
                uVar2.f9408a = uVar.f9408a;
                uVar2.f9409b = uVar.f9409b;
                uVar2.f9410c = uVar.f9410c;
                uVar2.f9411d = uVar.f9411d;
                uVar2.e = uVar.e;
                uVar2.f9412f = uVar.f9412f;
                float f10 = l0Var.Q;
                uVar.f9408a = f10;
                uVar.f9409b = l0Var.R;
                uVar.f9410c = l0Var.T;
                uVar.f9411d = l0Var.X;
                uVar.e = l0Var.Y;
                long j10 = l0Var.Z;
                uVar.f9412f = j10;
                y3.l1 l1Var2 = (y3.l1) l1Var;
                y3.t tVar3 = l1Var2.R;
                int i12 = l0Var.P | l1Var2.f9757c0;
                l1Var2.f9755a0 = l0Var.f3550f0;
                l1Var2.Z = l0Var.f3549e0;
                int i13 = i12 & 4096;
                if (i13 != 0) {
                    l1Var2.f9758d0 = j10;
                }
                if ((i12 & 1) != 0) {
                    i3.c cVar2 = l1Var2.P.f4640a;
                    if (cVar2.f4671j != f10) {
                        cVar2.f4671j = f10;
                        cVar2.f4665c.setScaleX(f10);
                    }
                }
                if ((i12 & 2) != 0) {
                    i3.b bVar = l1Var2.P;
                    float f11 = l0Var.R;
                    i3.c cVar3 = bVar.f4640a;
                    if (cVar3.f4672k != f11) {
                        cVar3.f4672k = f11;
                        cVar3.f4665c.setScaleY(f11);
                    }
                }
                if ((i12 & 4) != 0) {
                    i3.b bVar2 = l1Var2.P;
                    float f12 = l0Var.S;
                    i3.c cVar4 = bVar2.f4640a;
                    if (cVar4.f4669h != f12) {
                        cVar4.f4669h = f12;
                        cVar4.f4665c.setAlpha(f12);
                    }
                }
                if ((i12 & 8) != 0) {
                    i3.b bVar3 = l1Var2.P;
                    float f13 = l0Var.T;
                    i3.c cVar5 = bVar3.f4640a;
                    if (cVar5.f4673l != f13) {
                        cVar5.f4673l = f13;
                        cVar5.f4665c.setTranslationX(f13);
                    }
                }
                if ((i12 & 16) != 0) {
                    i3.c cVar6 = l1Var2.P.f4640a;
                }
                if ((i12 & 32) != 0) {
                    i3.b bVar4 = l1Var2.P;
                    float f14 = l0Var.U;
                    i3.c cVar7 = bVar4.f4640a;
                    if (cVar7.f4674m != f14) {
                        cVar7.f4674m = f14;
                        cVar7.f4665c.setElevation(f14);
                        bVar4.f4645g = true;
                        bVar4.a();
                    }
                    if (l0Var.U > 0.0f && !l1Var2.f9763i0 && (aVar2 = l1Var2.T) != null) {
                        aVar2.a();
                    }
                }
                if ((i12 & 64) != 0) {
                    i3.b bVar5 = l1Var2.P;
                    long j11 = l0Var.V;
                    i3.c cVar8 = bVar5.f4640a;
                    if (!f3.s.c(j11, cVar8.f4675n)) {
                        cVar8.f4675n = j11;
                        cVar8.f4665c.setAmbientShadowColor(f3.y.x(j11));
                    }
                }
                if ((i12 & 128) != 0) {
                    i3.b bVar6 = l1Var2.P;
                    long j12 = l0Var.W;
                    i3.c cVar9 = bVar6.f4640a;
                    if (!f3.s.c(j12, cVar9.f4676o)) {
                        cVar9.f4676o = j12;
                        cVar9.f4665c.setSpotShadowColor(f3.y.x(j12));
                    }
                }
                if ((i12 & 1024) != 0) {
                    i3.b bVar7 = l1Var2.P;
                    float f15 = l0Var.X;
                    i3.c cVar10 = bVar7.f4640a;
                    if (cVar10.f4677p != f15) {
                        cVar10.f4677p = f15;
                        cVar10.f4665c.setRotationZ(f15);
                    }
                }
                if ((i12 & 256) != 0) {
                    i3.c cVar11 = l1Var2.P.f4640a;
                }
                if ((i12 & 512) != 0) {
                    i3.c cVar12 = l1Var2.P.f4640a;
                }
                if ((i12 & 2048) != 0) {
                    i3.b bVar8 = l1Var2.P;
                    float f16 = l0Var.Y;
                    i3.c cVar13 = bVar8.f4640a;
                    if (cVar13.f4678q != f16) {
                        cVar13.f4678q = f16;
                        cVar13.f4665c.setCameraDistance(f16);
                    }
                }
                if (i13 != 0) {
                    j9 = 9223372034707292159L;
                    c10 = ' ';
                    if (f3.r0.a(l1Var2.f9758d0, f3.r0.f3579b)) {
                        i3.b bVar9 = l1Var2.P;
                        if (!e3.b.c(bVar9.f4660v, 9205357640488583168L)) {
                            bVar9.f4660v = 9205357640488583168L;
                            bVar9.f4640a.f4665c.resetPivot();
                        }
                        j7 = 9205357640488583168L;
                    } else {
                        i3.b bVar10 = l1Var2.P;
                        float b10 = f3.r0.b(l1Var2.f9758d0) * ((int) (l1Var2.U >> 32));
                        j7 = 9205357640488583168L;
                        long floatToRawIntBits = (Float.floatToRawIntBits(f3.r0.c(l1Var2.f9758d0) * ((int) (l1Var2.U & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(b10) << 32);
                        if (!e3.b.c(bVar10.f4660v, floatToRawIntBits)) {
                            bVar10.f4660v = floatToRawIntBits;
                            RenderNode renderNode = bVar10.f4640a.f4665c;
                            if ((floatToRawIntBits & 9223372034707292159L) == 9205357640488583168L) {
                                renderNode.resetPivot();
                            } else {
                                renderNode.setPivotX(Float.intBitsToFloat((int) (floatToRawIntBits >> 32)));
                                renderNode.setPivotY(Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)));
                            }
                        }
                    }
                } else {
                    j7 = 9205357640488583168L;
                    j9 = 9223372034707292159L;
                    c10 = ' ';
                }
                if ((i12 & 16384) != 0) {
                    i3.b bVar11 = l1Var2.P;
                    boolean z12 = l0Var.f3546b0;
                    if (bVar11.f4661w != z12) {
                        bVar11.f4661w = z12;
                        bVar11.f4645g = true;
                        bVar11.a();
                    }
                }
                if ((131072 & i12) != 0) {
                    i3.c cVar14 = l1Var2.P.f4640a;
                }
                if ((262144 & i12) != 0) {
                    i3.c cVar15 = l1Var2.P.f4640a;
                }
                if ((524288 & i12) != 0) {
                    i3.b bVar12 = l1Var2.P;
                    int i14 = l0Var.f3551g0;
                    i3.c cVar16 = bVar12.f4640a;
                    if (cVar16.f4670i != i14) {
                        cVar16.f4670i = i14;
                        Paint paint = cVar16.e;
                        if (paint == null) {
                            paint = new Paint();
                            cVar16.e = paint;
                        }
                        paint.setBlendMode(f3.y.u(i14));
                        cVar16.d();
                    }
                }
                if ((32768 & i12) != 0) {
                    i3.b bVar13 = l1Var2.P;
                    int i15 = l0Var.f3547c0;
                    if (i15 == 0) {
                        i11 = 0;
                    } else if (i15 == 1) {
                        i11 = 1;
                    } else {
                        i11 = 2;
                        if (i15 != 2) {
                            throw new IllegalStateException("Not supported composition strategy");
                        }
                    }
                    i3.c cVar17 = bVar13.f4640a;
                    if (cVar17.f4682u != i11) {
                        cVar17.f4682u = i11;
                        cVar17.d();
                    }
                }
                if ((i12 & 7963) != 0) {
                    l1Var2.f9760f0 = true;
                    l1Var2.f9761g0 = true;
                }
                if (!s8.j.b(l1Var2.f9759e0, l0Var.f3552h0)) {
                    f3.y yVar = l0Var.f3552h0;
                    l1Var2.f9759e0 = yVar;
                    if (yVar == null) {
                        tVar = tVar3;
                        i10 = i12;
                    } else {
                        i3.b bVar14 = l1Var2.P;
                        if (yVar instanceof f3.f0) {
                            e3.c cVar18 = ((f3.f0) yVar).f3527c;
                            float f17 = cVar18.f3042a;
                            float f18 = cVar18.f3043b;
                            tVar = tVar3;
                            bVar14.f((Float.floatToRawIntBits(f17) << c10) | (Float.floatToRawIntBits(f18) & 4294967295L), (Float.floatToRawIntBits(cVar18.f3044c - f17) << c10) | (Float.floatToRawIntBits(cVar18.f3045d - f18) & 4294967295L), 0.0f);
                        } else {
                            tVar = tVar3;
                            if (yVar instanceof f3.e0) {
                                f3.i iVar = ((f3.e0) yVar).f3525c;
                                bVar14.f4649k = null;
                                bVar14.f4647i = j7;
                                bVar14.f4646h = 0L;
                                bVar14.f4648j = 0.0f;
                                bVar14.f4645g = true;
                                bVar14.f4652n = false;
                                bVar14.f4650l = iVar;
                                bVar14.a();
                            } else if (yVar instanceof f3.g0) {
                                f3.g0 g0Var = (f3.g0) yVar;
                                f3.i iVar2 = g0Var.f3534d;
                                if (iVar2 != null) {
                                    bVar14.f4649k = null;
                                    bVar14.f4647i = 9205357640488583168L;
                                    bVar14.f4646h = 0L;
                                    bVar14.f4648j = 0.0f;
                                    bVar14.f4645g = true;
                                    bVar14.f4652n = false;
                                    bVar14.f4650l = iVar2;
                                    bVar14.a();
                                } else {
                                    e3.d dVar = g0Var.f3533c;
                                    float b11 = dVar.b();
                                    float a10 = dVar.a();
                                    long floatToRawIntBits2 = Float.floatToRawIntBits(b11);
                                    int floatToRawIntBits3 = Float.floatToRawIntBits(a10);
                                    i10 = i12;
                                    bVar14.f((Float.floatToRawIntBits(dVar.f3046a) << c10) | (Float.floatToRawIntBits(dVar.f3047b) & 4294967295L), (floatToRawIntBits2 << c10) | (floatToRawIntBits3 & 4294967295L), Float.intBitsToFloat((int) (dVar.f3052h >> c10)));
                                    if ((yVar instanceof f3.e0) && Build.VERSION.SDK_INT < 33 && (aVar = l1Var2.T) != null) {
                                        aVar.a();
                                    }
                                }
                            } else {
                                throw new RuntimeException();
                            }
                        }
                        i10 = i12;
                        if (yVar instanceof f3.e0) {
                            aVar.a();
                        }
                    }
                    z10 = true;
                } else {
                    tVar = tVar3;
                    i10 = i12;
                    z10 = false;
                }
                l1Var2.f9757c0 = l0Var.P;
                if (i10 != 0 || z10) {
                    ViewParent parent = tVar.getParent();
                    if (parent != null) {
                        tVar2 = tVar;
                        parent.onDescendantInvalidated(tVar2, tVar2);
                    } else {
                        tVar2 = tVar;
                    }
                    if (tVar2.f9794d0) {
                        tVar2.J(0.0f);
                    }
                }
                boolean z13 = this.f9268h0;
                this.f9268h0 = l0Var.f3546b0;
                this.f9272l0 = l0Var.S;
                if (uVar2.f9408a == uVar.f9408a && uVar2.f9409b == uVar.f9409b && uVar2.f9410c == uVar.f9410c && uVar2.f9411d == uVar.f9411d && uVar2.e == uVar.e && f3.r0.a(uVar2.f9412f, uVar.f9412f)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z3 && ((!z11 || z13 != this.f9268h0) && (m1Var = f0Var.f9294d0) != null)) {
                    ((y3.t) m1Var).v(f0Var);
                }
                if (!z11) {
                    j0 j0Var = f0Var.f9312w0;
                    if (j0Var.f9343l > 0) {
                        if (j0Var.f9342k || j0Var.f9341j) {
                            f0Var.W(false);
                        }
                        j0Var.f9347p.w0();
                    }
                    f0Var.N();
                    y3.t tVar4 = (y3.t) i0.a(f0Var);
                    g4.b rectManager = tVar4.getRectManager();
                    if (this == f0Var.v0.f9445d) {
                        rectManager.e(f0Var, false);
                    } else {
                        rectManager.getClass();
                        if (f0Var.I()) {
                            long f19 = g4.b.f(f0Var);
                            if (!u4.j.a(f19, j9)) {
                                f0Var.U = f19;
                                f0Var.V = false;
                                m2.e y5 = f0Var.y();
                                Object[] objArr = y5.P;
                                int i16 = y5.R;
                                for (int i17 = 0; i17 < i16; i17++) {
                                    rectManager.e((f0) objArr[i17], false);
                                }
                                rectManager.d(f0Var);
                            } else {
                                rectManager.c(f0Var);
                            }
                        }
                    }
                    if (f0Var.F0 > 0) {
                        j1 j1Var = tVar4.M0.e;
                        j1Var.getClass();
                        if (f0Var.F0 > 0) {
                            ((m2.e) j1Var.f9349a).b(f0Var);
                            f0Var.E0 = true;
                        }
                        tVar4.C(null);
                        return;
                    }
                    return;
                }
                return;
            }
            throw e2.a.c("updateLayerParameters requires a non-null layerBlock");
        }
        if (this.f9269i0 == null) {
            return;
        }
        u3.a.b("null layer with a non-null layerBlock");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean x1(long r24) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.c1.x1(long):boolean");
    }

    @Override // x3.n0
    public final n0 y0() {
        return this.f9265e0;
    }

    @Override // x3.n0
    public final v3.u C0() {
        return this;
    }
}
