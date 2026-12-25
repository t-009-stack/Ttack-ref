package j1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g1 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f4993a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4994b;

    /* renamed from: c, reason: collision with root package name */
    public final float f4995c;

    /* renamed from: d, reason: collision with root package name */
    public final float f4996d;

    public g1(float f10, float f11, float f12, float f13) {
        boolean z3;
        boolean z10;
        boolean z11;
        this.f4993a = f10;
        this.f4994b = f11;
        this.f4995c = f12;
        this.f4996d = f13;
        boolean z12 = true;
        if (f10 < 0.0f && !Float.isNaN(f10)) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (f11 < 0.0f && !Float.isNaN(f11)) {
            z10 = false;
        } else {
            z10 = true;
        }
        boolean z13 = z3 & z10;
        if (f12 < 0.0f && !Float.isNaN(f12)) {
            z11 = false;
        } else {
            z11 = true;
        }
        boolean z14 = z13 & z11;
        if (f13 < 0.0f && !Float.isNaN(f13)) {
            z12 = false;
        }
        if (!(z14 & z12)) {
            k1.a.a("Padding must be non-negative");
        }
    }

    public final boolean equals(Object obj) {
        g1 g1Var;
        if (obj instanceof g1) {
            g1Var = (g1) obj;
        } else {
            g1Var = null;
        }
        if (g1Var != null && u4.f.b(this.f4993a, g1Var.f4993a) && u4.f.b(this.f4994b, g1Var.f4994b) && u4.f.b(this.f4995c, g1Var.f4995c) && u4.f.b(this.f4996d, g1Var.f4996d)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y2.q, j1.h1] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f5001d0 = this.f4993a;
        qVar.f5002e0 = this.f4994b;
        qVar.f5003f0 = this.f4995c;
        qVar.f5004g0 = this.f4996d;
        qVar.f5005h0 = true;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        h1 h1Var = (h1) qVar;
        h1Var.f5001d0 = this.f4993a;
        h1Var.f5002e0 = this.f4994b;
        h1Var.f5003f0 = this.f4995c;
        h1Var.f5004g0 = this.f4996d;
        h1Var.f5005h0 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + a1.a.b(this.f4996d, a1.a.b(this.f4995c, a1.a.b(this.f4994b, Float.hashCode(this.f4993a) * 31, 31), 31), 31);
    }
}
