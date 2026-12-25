package s1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h1 {

    /* renamed from: a, reason: collision with root package name */
    public final i4.l0 f8323a;

    /* renamed from: b, reason: collision with root package name */
    public v3.u f8324b = null;

    /* renamed from: c, reason: collision with root package name */
    public v3.u f8325c;

    public h1(i4.l0 l0Var, v3.u uVar) {
        this.f8323a = l0Var;
        this.f8325c = uVar;
    }

    public final long a(long j7) {
        e3.c cVar;
        v3.u uVar = this.f8324b;
        e3.c cVar2 = e3.c.e;
        if (uVar != null) {
            if (uVar.F()) {
                v3.u uVar2 = this.f8325c;
                if (uVar2 != null) {
                    cVar = uVar2.K(uVar, true);
                } else {
                    cVar = null;
                }
            } else {
                cVar = cVar2;
            }
            if (cVar != null) {
                cVar2 = cVar;
            }
        }
        int i10 = (int) (j7 >> 32);
        float intBitsToFloat = Float.intBitsToFloat(i10);
        float f10 = cVar2.f3042a;
        if (intBitsToFloat >= f10) {
            float intBitsToFloat2 = Float.intBitsToFloat(i10);
            f10 = cVar2.f3044c;
            if (intBitsToFloat2 <= f10) {
                f10 = Float.intBitsToFloat(i10);
            }
        }
        int i11 = (int) (j7 & 4294967295L);
        float intBitsToFloat3 = Float.intBitsToFloat(i11);
        float f11 = cVar2.f3043b;
        if (intBitsToFloat3 >= f11) {
            float intBitsToFloat4 = Float.intBitsToFloat(i11);
            f11 = cVar2.f3045d;
            if (intBitsToFloat4 <= f11) {
                f11 = Float.intBitsToFloat(i11);
            }
        }
        return (Float.floatToRawIntBits(f10) << 32) | (Float.floatToRawIntBits(f11) & 4294967295L);
    }

    public final int b(long j7, boolean z3) {
        if (z3) {
            j7 = a(j7);
        }
        return this.f8323a.f4762b.g(d(j7));
    }

    public final boolean c(long j7) {
        long d10 = d(a(j7));
        float intBitsToFloat = Float.intBitsToFloat((int) (4294967295L & d10));
        i4.l0 l0Var = this.f8323a;
        int e = l0Var.f4762b.e(intBitsToFloat);
        int i10 = (int) (d10 >> 32);
        if (Float.intBitsToFloat(i10) >= l0Var.f(e) && Float.intBitsToFloat(i10) <= l0Var.g(e)) {
            return true;
        }
        return false;
    }

    public final long d(long j7) {
        v3.u uVar;
        v3.u uVar2 = this.f8324b;
        if (uVar2 != null) {
            v3.u uVar3 = null;
            if (!uVar2.F()) {
                uVar2 = null;
            }
            if (uVar2 != null && (uVar = this.f8325c) != null) {
                if (uVar.F()) {
                    uVar3 = uVar;
                }
                if (uVar3 != null) {
                    return uVar2.t(uVar3, j7);
                }
            }
        }
        return j7;
    }

    public final long e(long j7) {
        v3.u uVar;
        v3.u uVar2 = this.f8324b;
        if (uVar2 != null) {
            v3.u uVar3 = null;
            if (!uVar2.F()) {
                uVar2 = null;
            }
            if (uVar2 != null && (uVar = this.f8325c) != null) {
                if (uVar.F()) {
                    uVar3 = uVar;
                }
                if (uVar3 != null) {
                    return uVar3.t(uVar2, j7);
                }
            }
        }
        return j7;
    }
}
