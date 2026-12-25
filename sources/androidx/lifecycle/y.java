package androidx.lifecycle;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f504a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f505b;

    /* renamed from: c, reason: collision with root package name */
    public int f506c = -1;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f507d;

    public y(z zVar, c0 c0Var) {
        this.f507d = zVar;
        this.f504a = c0Var;
    }

    public final void a(boolean z3) {
        int i10;
        boolean z10;
        boolean z11;
        if (z3 != this.f505b) {
            this.f505b = z3;
            if (z3) {
                i10 = 1;
            } else {
                i10 = -1;
            }
            z zVar = this.f507d;
            int i11 = zVar.f511c;
            zVar.f511c = i10 + i11;
            if (!zVar.f512d) {
                zVar.f512d = true;
                while (true) {
                    try {
                        int i12 = zVar.f511c;
                        if (i11 == i12) {
                            break;
                        }
                        if (i11 == 0 && i12 > 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (i11 > 0 && i12 == 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z10) {
                            zVar.e();
                        } else if (z11) {
                            zVar.f();
                        }
                        i11 = i12;
                    } catch (Throwable th) {
                        zVar.f512d = false;
                        throw th;
                    }
                }
                zVar.f512d = false;
            }
            if (this.f505b) {
                zVar.b(this);
            }
        }
    }
}
