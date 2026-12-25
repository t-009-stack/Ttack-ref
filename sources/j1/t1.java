package j1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t1 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f5055a;

    /* renamed from: b, reason: collision with root package name */
    public final float f5056b;

    /* renamed from: c, reason: collision with root package name */
    public final float f5057c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5058d;
    public final boolean e;

    public t1(float f10, float f11, float f12, float f13, boolean z3) {
        this.f5055a = f10;
        this.f5056b = f11;
        this.f5057c = f12;
        this.f5058d = f13;
        this.e = z3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof t1) {
                t1 t1Var = (t1) obj;
                if (!u4.f.b(this.f5055a, t1Var.f5055a) || !u4.f.b(this.f5056b, t1Var.f5056b) || !u4.f.b(this.f5057c, t1Var.f5057c) || !u4.f.b(this.f5058d, t1Var.f5058d) || this.e != t1Var.e) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y2.q, j1.v1] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f5073d0 = this.f5055a;
        qVar.f5074e0 = this.f5056b;
        qVar.f5075f0 = this.f5057c;
        qVar.f5076g0 = this.f5058d;
        qVar.f5077h0 = this.e;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        v1 v1Var = (v1) qVar;
        v1Var.f5073d0 = this.f5055a;
        v1Var.f5074e0 = this.f5056b;
        v1Var.f5075f0 = this.f5057c;
        v1Var.f5076g0 = this.f5058d;
        v1Var.f5077h0 = this.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + a1.a.b(this.f5058d, a1.a.b(this.f5057c, a1.a.b(this.f5056b, Float.hashCode(this.f5055a) * 31, 31), 31), 31);
    }

    public /* synthetic */ t1(float f10, float f11, float f12, float f13, boolean z3, int i10) {
        this((i10 & 1) != 0 ? Float.NaN : f10, (i10 & 2) != 0 ? Float.NaN : f11, (i10 & 4) != 0 ? Float.NaN : f12, (i10 & 8) != 0 ? Float.NaN : f13, z3);
    }
}
