package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public final float f5017a;

    /* renamed from: b, reason: collision with root package name */
    public final float f5018b;

    /* renamed from: c, reason: collision with root package name */
    public final float f5019c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5020d;

    public j1(float f10, float f11, float f12, float f13) {
        boolean z3;
        boolean z10;
        boolean z11;
        this.f5017a = f10;
        this.f5018b = f11;
        this.f5019c = f12;
        this.f5020d = f13;
        if (f10 >= 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (f11 >= 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z12 = z3 & z10;
        if (f12 >= 0.0f) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!(z12 & z11 & (f13 >= 0.0f))) {
            k1.a.a("Padding must be non-negative");
        }
    }

    public final float a() {
        return this.f5020d;
    }

    public final float b(u4.m mVar) {
        if (mVar == u4.m.P) {
            return this.f5017a;
        }
        return this.f5019c;
    }

    public final float c(u4.m mVar) {
        if (mVar == u4.m.P) {
            return this.f5019c;
        }
        return this.f5017a;
    }

    public final float d() {
        return this.f5018b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j1) {
            j1 j1Var = (j1) obj;
            if (u4.f.b(this.f5017a, j1Var.f5017a) && u4.f.b(this.f5018b, j1Var.f5018b) && u4.f.b(this.f5019c, j1Var.f5019c) && u4.f.b(this.f5020d, j1Var.f5020d)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5020d) + a1.a.b(this.f5019c, a1.a.b(this.f5018b, Float.hashCode(this.f5017a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) u4.f.c(this.f5017a)) + ", top=" + ((Object) u4.f.c(this.f5018b)) + ", end=" + ((Object) u4.f.c(this.f5019c)) + ", bottom=" + ((Object) u4.f.c(this.f5020d)) + ')';
    }
}
