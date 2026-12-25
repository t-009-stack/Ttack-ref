package a2;

import x3.w0;
import y2.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.a f106a;

    public a(r8.a aVar) {
        this.f106a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        if (this.f106a == ((a) obj).f106a) {
            return true;
        }
        return false;
    }

    @Override // x3.w0
    public final q g() {
        return new e(this.f106a);
    }

    @Override // x3.w0
    public final void h(q qVar) {
        ((e) qVar).f110f0 = this.f106a;
    }

    public final int hashCode() {
        return this.f106a.hashCode();
    }
}
