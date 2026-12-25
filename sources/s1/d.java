package s1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final long f8295a;

    /* renamed from: b, reason: collision with root package name */
    public final long f8296b;

    /* renamed from: c, reason: collision with root package name */
    public final long f8297c;

    public d(long j7, long j9, long j10) {
        this.f8295a = j7;
        this.f8296b = j9;
        this.f8297c = j10;
        long j11 = u4.o.f8681c;
        if (!u4.o.a(j7, j11)) {
            if (!u4.o.a(j9, j11)) {
                if (!u4.o.a(j10, j11)) {
                    if (u4.p.a(u4.o.b(j7), u4.o.b(j9))) {
                        f2.c.h(j7, j9);
                        if (Float.compare(u4.o.c(j7), u4.o.c(j9)) > 0) {
                            this.f8295a = j9;
                        }
                    }
                    if (u4.p.a(u4.o.b(j10), 4294967296L)) {
                        long L = f2.c.L(1.0E-4f, 4294967296L);
                        f2.c.h(j10, L);
                        if (Float.compare(u4.o.c(j10), u4.o.c(L)) < 0) {
                            throw new IllegalArgumentException("AutoSize.StepBased: stepSize must be greater than or equal to 0.0001f.sp");
                        }
                    }
                    if (u4.o.c(this.f8295a) >= 0.0f) {
                        if (u4.o.c(j9) >= 0.0f) {
                            return;
                        } else {
                            throw new IllegalArgumentException("AutoSize.StepBased: maxFontSize must not be negative");
                        }
                    }
                    throw new IllegalArgumentException("AutoSize.StepBased: minFontSize must not be negative");
                }
                throw new IllegalArgumentException("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for stepSize. Try using other values e.g. 0.25.sp");
            }
            throw new IllegalArgumentException("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for maxFontSize. Try using other values e.g. 100.sp");
        }
        throw new IllegalArgumentException("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for minFontSize. Try using other values e.g. 10.sp");
    }

    public static boolean a(i4.l0 l0Var) {
        i4.p pVar = l0Var.f4762b;
        long j7 = l0Var.f4763c;
        i4.k0 k0Var = l0Var.f4761a;
        int i10 = k0Var.f4754f;
        if (i10 == 1 || i10 == 3) {
            if (((int) (j7 >> 32)) >= pVar.f4782d && !l0Var.d()) {
                return false;
            }
            return true;
        }
        if (i10 == 4 || i10 == 5 || i10 == 2) {
            int i11 = pVar.f4783f;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i10 == 4 || i10 == 5) {
                        if (((int) (j7 >> 32)) >= pVar.f4782d && !l0Var.d()) {
                            return false;
                        }
                        return true;
                    }
                    if (i10 == 2) {
                        return l0Var.l(i11 - 1);
                    }
                } else {
                    return l0Var.l(0);
                }
            }
            return false;
        }
        throw new IllegalArgumentException("TextOverflow type " + ((Object) f2.c.S(k0Var.f4754f)) + " is not supported.");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (u4.o.a(dVar.f8295a, this.f8295a) && u4.o.a(dVar.f8296b, this.f8296b) && u4.o.a(dVar.f8297c, this.f8297c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        u4.p[] pVarArr = u4.o.f8680b;
        return Long.hashCode(this.f8297c) + a1.a.g(this.f8296b, Long.hashCode(this.f8295a) * 31, 31);
    }
}
