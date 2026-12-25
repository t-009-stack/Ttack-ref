package v3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k0 extends b1 {
    public final /* synthetic */ int Q;
    public final Object R;

    public /* synthetic */ k0(int i10, Object obj) {
        this.Q = i10;
        this.R = obj;
    }

    @Override // u4.c
    public final float b() {
        switch (this.Q) {
            case 0:
                return ((x3.n0) this.R).b();
            default:
                return ((y3.t) this.R).getDensity().b();
        }
    }

    @Override // v3.b1
    public float d(m mVar) {
        float f10;
        float intBitsToFloat;
        int j02;
        switch (this.Q) {
            case 0:
                r8.e eVar = mVar.f9038a;
                if (eVar != null) {
                    return ((Number) eVar.e(this, Float.valueOf(Float.NaN))).floatValue();
                }
                x3.n0 n0Var = (x3.n0) this.R;
                if (n0Var.Z) {
                    return Float.NaN;
                }
                x3.n0 n0Var2 = n0Var;
                while (true) {
                    m.n nVar = n0Var2.f9364b0;
                    if (nVar != null && (j02 = d8.l.j0((m[]) nVar.f6398b, mVar)) >= 0) {
                        f10 = ((float[]) nVar.f6399c)[j02];
                    } else {
                        f10 = Float.NaN;
                    }
                    if (!Float.isNaN(f10)) {
                        n0Var2.s0(n0Var.E0(), mVar);
                        u C0 = n0Var2.C0();
                        u C02 = n0Var.C0();
                        switch (mVar.f9039b) {
                            case 0:
                                intBitsToFloat = Float.intBitsToFloat((int) (C02.t(C0, (Float.floatToRawIntBits(f10) & 4294967295L) | (Float.floatToRawIntBits(((int) (C0.M() >> 32)) / 2.0f) << 32)) & 4294967295L));
                                break;
                            default:
                                intBitsToFloat = Float.intBitsToFloat((int) (C02.t(C0, (Float.floatToRawIntBits(f10) << 32) | (Float.floatToRawIntBits(((int) (C0.M() & 4294967295L)) / 2.0f) & 4294967295L)) >> 32));
                                break;
                        }
                        return intBitsToFloat;
                    }
                    x3.n0 G0 = n0Var2.G0();
                    if (G0 == null) {
                        n0Var2.s0(n0Var.E0(), mVar);
                        return Float.NaN;
                    }
                    n0Var2 = G0;
                }
                break;
            default:
                return super.d(mVar);
        }
    }

    @Override // v3.b1
    public final u4.m e() {
        switch (this.Q) {
            case 0:
                return ((x3.n0) this.R).getLayoutDirection();
            default:
                return ((y3.t) this.R).getLayoutDirection();
        }
    }

    @Override // v3.b1
    public final int f() {
        switch (this.Q) {
            case 0:
                return ((x3.n0) this.R).h0();
            default:
                return ((y3.t) this.R).getRoot().f9312w0.f9347p.P;
        }
    }

    @Override // u4.c
    public final float j() {
        switch (this.Q) {
            case 0:
                return ((x3.n0) this.R).j();
            default:
                return ((y3.t) this.R).getDensity().j();
        }
    }
}
