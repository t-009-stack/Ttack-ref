package u4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface c {
    default float J(long j7) {
        if (!p.a(o.b(j7), 4294967296L)) {
            i.b("Only Sp can convert to Px");
        }
        float[] fArr = v4.b.f9089a;
        if (j() >= 1.03f) {
            v4.a a10 = v4.b.a(j());
            if (a10 == null) {
                return j() * o.c(j7);
            }
            return a10.b(o.c(j7));
        }
        return j() * o.c(j7);
    }

    default int P(float f10) {
        float z3 = z(f10);
        if (Float.isInfinite(z3)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(z3);
    }

    default long Y(long j7) {
        if (j7 == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float z3 = z(h.b(j7));
        float z10 = z(h.a(j7));
        return (Float.floatToRawIntBits(z3) << 32) | (Float.floatToRawIntBits(z10) & 4294967295L);
    }

    float b();

    default float b0(long j7) {
        if (!p.a(o.b(j7), 4294967296L)) {
            i.b("Only Sp can convert to Px");
        }
        return z(J(j7));
    }

    float j();

    default long l0(float f10) {
        return v(z0(f10));
    }

    default float t0(int i10) {
        return i10 / b();
    }

    default long v(float f10) {
        float j7;
        float[] fArr = v4.b.f9089a;
        if (j() >= 1.03f) {
            v4.a a10 = v4.b.a(j());
            if (a10 != null) {
                j7 = a10.a(f10);
            } else {
                j7 = f10 / j();
            }
            return f2.c.L(j7, 4294967296L);
        }
        return f2.c.L(f10 / j(), 4294967296L);
    }

    default long x(long j7) {
        if (j7 == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        return f2.g.b(z0(Float.intBitsToFloat((int) (j7 >> 32))), z0(Float.intBitsToFloat((int) (j7 & 4294967295L))));
    }

    default float z(float f10) {
        return b() * f10;
    }

    default float z0(float f10) {
        return f10 / b();
    }
}
