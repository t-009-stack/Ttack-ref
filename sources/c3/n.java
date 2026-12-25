package c3;

import a1.g0;
import v3.c1;
import v3.m0;
import v3.o0;
import v3.p0;
import v3.t0;
import v3.x;
import x3.h0;
import x3.n0;
import x3.w;
import y2.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends q implements w, x3.n {

    /* renamed from: d0, reason: collision with root package name */
    public j3.b f1323d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f1324e0;

    /* renamed from: f0, reason: collision with root package name */
    public y2.e f1325f0;

    /* renamed from: g0, reason: collision with root package name */
    public t0 f1326g0;

    /* renamed from: h0, reason: collision with root package name */
    public float f1327h0;

    /* renamed from: i0, reason: collision with root package name */
    public f3.m f1328i0;

    public static boolean P0(long j7) {
        if (!e3.e.a(j7, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j7 & 4294967295L))) & Integer.MAX_VALUE) < 2139095040) {
            return true;
        }
        return false;
    }

    public static boolean Q0(long j7) {
        if (!e3.e.a(j7, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j7 >> 32))) & Integer.MAX_VALUE) < 2139095040) {
            return true;
        }
        return false;
    }

    @Override // x3.w
    public final int C(n0 n0Var, m0 m0Var, int i10) {
        if (O0()) {
            long R0 = R0(u4.b.b(i10, 0, 13));
            return Math.max(u4.a.i(R0), m0Var.f(i10));
        }
        return m0Var.f(i10);
    }

    @Override // y2.q
    public final boolean D0() {
        return false;
    }

    public final boolean O0() {
        if (this.f1324e0 && this.f1323d0.d() != 9205357640488583168L) {
            return true;
        }
        return false;
    }

    public final long R0(long j7) {
        boolean z3;
        int j9;
        int i10;
        float intBitsToFloat;
        float intBitsToFloat2;
        boolean z10 = false;
        if (u4.a.d(j7) && u4.a.c(j7)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (u4.a.f(j7) && u4.a.e(j7)) {
            z10 = true;
        }
        if ((!O0() && z3) || z10) {
            return u4.a.a(j7, u4.a.h(j7), 0, u4.a.g(j7), 0, 10);
        }
        long d10 = this.f1323d0.d();
        if (Q0(d10)) {
            j9 = Math.round(Float.intBitsToFloat((int) (d10 >> 32)));
        } else {
            j9 = u4.a.j(j7);
        }
        if (P0(d10)) {
            i10 = Math.round(Float.intBitsToFloat((int) (d10 & 4294967295L)));
        } else {
            i10 = u4.a.i(j7);
        }
        int g5 = u4.b.g(j7, j9);
        float f10 = u4.b.f(j7, i10);
        long floatToRawIntBits = (Float.floatToRawIntBits(f10) & 4294967295L) | (Float.floatToRawIntBits(g5) << 32);
        if (O0()) {
            if (!Q0(this.f1323d0.d())) {
                intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
            } else {
                intBitsToFloat = Float.intBitsToFloat((int) (this.f1323d0.d() >> 32));
            }
            if (!P0(this.f1323d0.d())) {
                intBitsToFloat2 = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
            } else {
                intBitsToFloat2 = Float.intBitsToFloat((int) (this.f1323d0.d() & 4294967295L));
            }
            long floatToRawIntBits2 = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
            if (Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) == 0.0f || Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) == 0.0f) {
                floatToRawIntBits = 0;
            } else {
                floatToRawIntBits = x.o(floatToRawIntBits2, this.f1326g0.a(floatToRawIntBits2, floatToRawIntBits));
            }
        }
        return u4.a.a(j7, u4.b.g(j7, Math.round(Float.intBitsToFloat((int) (floatToRawIntBits >> 32)))), 0, u4.b.f(j7, Math.round(Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)))), 0, 10);
    }

    @Override // x3.w
    public final o0 d(p0 p0Var, m0 m0Var, long j7) {
        c1 e = m0Var.e(R0(j7));
        return p0Var.x0(e.P, e.Q, d8.w.P, new g0(e, 3));
    }

    @Override // x3.w
    public final int o0(n0 n0Var, m0 m0Var, int i10) {
        if (O0()) {
            long R0 = R0(u4.b.b(i10, 0, 13));
            return Math.max(u4.a.i(R0), m0Var.a0(i10));
        }
        return m0Var.a0(i10);
    }

    @Override // x3.n
    public final void t(h0 h0Var) {
        float intBitsToFloat;
        float intBitsToFloat2;
        long j7;
        h3.b bVar = h0Var.P;
        long d10 = this.f1323d0.d();
        if (Q0(d10)) {
            intBitsToFloat = Float.intBitsToFloat((int) (d10 >> 32));
        } else {
            intBitsToFloat = Float.intBitsToFloat((int) (bVar.c() >> 32));
        }
        if (P0(d10)) {
            intBitsToFloat2 = Float.intBitsToFloat((int) (d10 & 4294967295L));
        } else {
            intBitsToFloat2 = Float.intBitsToFloat((int) (bVar.c() & 4294967295L));
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
        if (Float.intBitsToFloat((int) (bVar.c() >> 32)) == 0.0f || Float.intBitsToFloat((int) (bVar.c() & 4294967295L)) == 0.0f) {
            j7 = 0;
        } else {
            j7 = x.o(floatToRawIntBits, this.f1326g0.a(floatToRawIntBits, bVar.c()));
        }
        long a10 = this.f1325f0.a((Math.round(Float.intBitsToFloat((int) (j7 >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (j7 & 4294967295L))) & 4294967295L), (Math.round(Float.intBitsToFloat((int) (bVar.c() >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (bVar.c() & 4294967295L))) & 4294967295L), h0Var.getLayoutDirection());
        float f10 = (int) (a10 >> 32);
        float f11 = (int) (a10 & 4294967295L);
        ((h3.c) bVar.Q.R).x(f10, f11);
        try {
            this.f1323d0.c(h0Var, j7, this.f1327h0, this.f1328i0);
            ((h3.c) bVar.Q.R).x(-f10, -f11);
            h0Var.a();
        } catch (Throwable th) {
            ((h3.c) bVar.Q.R).x(-f10, -f11);
            throw th;
        }
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.f1323d0 + ", sizeToIntrinsics=" + this.f1324e0 + ", alignment=" + this.f1325f0 + ", alpha=" + this.f1327h0 + ", colorFilter=" + this.f1328i0 + ')';
    }

    @Override // x3.w
    public final int u0(n0 n0Var, m0 m0Var, int i10) {
        if (O0()) {
            long R0 = R0(u4.b.b(0, i10, 7));
            return Math.max(u4.a.j(R0), m0Var.O(i10));
        }
        return m0Var.O(i10);
    }

    @Override // x3.w
    public final int w(n0 n0Var, m0 m0Var, int i10) {
        if (O0()) {
            long R0 = R0(u4.b.b(0, i10, 7));
            return Math.max(u4.a.j(R0), m0Var.Z(i10));
        }
        return m0Var.Z(i10);
    }
}
