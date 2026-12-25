package x3;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class o0 extends n0 implements v3.m0 {

    /* renamed from: d0, reason: collision with root package name */
    public final c1 f9366d0;

    /* renamed from: f0, reason: collision with root package name */
    public LinkedHashMap f9368f0;

    /* renamed from: h0, reason: collision with root package name */
    public v3.o0 f9370h0;

    /* renamed from: i0, reason: collision with root package name */
    public final y0.c0 f9371i0;

    /* renamed from: e0, reason: collision with root package name */
    public long f9367e0 = 0;

    /* renamed from: g0, reason: collision with root package name */
    public final v3.l0 f9369g0 = new v3.l0(this);

    public o0(c1 c1Var) {
        this.f9366d0 = c1Var;
        y0.c0 c0Var = y0.l0.f9589a;
        this.f9371i0 = new y0.c0();
    }

    public static final void M0(o0 o0Var, v3.o0 o0Var2) {
        LinkedHashMap linkedHashMap;
        if (o0Var2 != null) {
            o0Var.q0((o0Var2.a() & 4294967295L) | (o0Var2.b() << 32));
        } else {
            o0Var.q0(0L);
        }
        if (!s8.j.b(o0Var.f9370h0, o0Var2) && o0Var2 != null && ((((linkedHashMap = o0Var.f9368f0) != null && !linkedHashMap.isEmpty()) || !o0Var2.d().isEmpty()) && !s8.j.b(o0Var2.d(), o0Var.f9368f0))) {
            r0 r0Var = o0Var.f9366d0.f9264d0.f9312w0.f9348q;
            s8.j.c(r0Var);
            r0Var.f9385g0.f();
            LinkedHashMap linkedHashMap2 = o0Var.f9368f0;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                o0Var.f9368f0 = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(o0Var2.d());
        }
        o0Var.f9370h0 = o0Var2;
    }

    @Override // x3.n0
    public final v3.u C0() {
        return this.f9369g0;
    }

    @Override // x3.n0
    public final boolean D0() {
        if (this.f9370h0 != null) {
            return true;
        }
        return false;
    }

    @Override // x3.n0
    public final f0 E0() {
        return this.f9366d0.f9264d0;
    }

    @Override // x3.n0
    public final v3.o0 F0() {
        v3.o0 o0Var = this.f9370h0;
        if (o0Var != null) {
            return o0Var;
        }
        throw e2.a.c("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // x3.n0
    public final n0 G0() {
        c1 c1Var = this.f9366d0.f9266f0;
        if (c1Var != null) {
            return c1Var.V0();
        }
        return null;
    }

    @Override // x3.n0
    public final long H0() {
        return this.f9367e0;
    }

    @Override // x3.n0
    public final void L0() {
        o0(this.f9367e0, 0.0f, null);
    }

    public void N0() {
        F0().e();
    }

    public final void O0(long j7) {
        if (!u4.j.a(this.f9367e0, j7)) {
            this.f9367e0 = j7;
            c1 c1Var = this.f9366d0;
            r0 r0Var = c1Var.f9264d0.f9312w0.f9348q;
            if (r0Var != null) {
                r0Var.w0();
            }
            n0.J0(c1Var);
        }
        if (!this.Z) {
            w0(F0());
        }
    }

    public final long P0(o0 o0Var, boolean z3) {
        long j7 = 0;
        while (!this.equals(o0Var)) {
            if (!this.X || !z3) {
                j7 = u4.j.c(j7, this.f9367e0);
            }
            c1 c1Var = this.f9366d0.f9266f0;
            s8.j.c(c1Var);
            this = c1Var.V0();
            s8.j.c(this);
        }
        return j7;
    }

    @Override // u4.c
    public final float b() {
        return this.f9366d0.b();
    }

    @Override // v3.p
    public final u4.m getLayoutDirection() {
        return this.f9366d0.f9264d0.f9306p0;
    }

    @Override // v3.c1, v3.m0
    public final Object i() {
        return this.f9366d0.i();
    }

    @Override // u4.c
    public final float j() {
        return this.f9366d0.j();
    }

    @Override // x3.n0, v3.p
    public final boolean o() {
        return true;
    }

    @Override // v3.c1
    public final void o0(long j7, float f10, r8.c cVar) {
        O0(j7);
        if (this.Y) {
            return;
        }
        N0();
    }

    @Override // x3.n0
    public final n0 y0() {
        c1 c1Var = this.f9366d0.f9265e0;
        if (c1Var != null) {
            return c1Var.V0();
        }
        return null;
    }
}
