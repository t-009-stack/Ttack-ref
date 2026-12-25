package x4;

import r3.b0;
import x3.w0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final b0 f9472a;

    public n(b0 b0Var) {
        this.f9472a = b0Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof n) {
                if (this.f9472a != ((n) obj).f9472a) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new o(this.f9472a);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        o oVar = (o) qVar;
        b0 b0Var = this.f9472a;
        oVar.f9473d0 = b0Var;
        if (oVar.f9666c0) {
            b0Var.g(oVar.f9474e0);
        }
    }

    public final int hashCode() {
        return this.f9472a.hashCode();
    }
}
