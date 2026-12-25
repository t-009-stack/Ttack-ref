package z;

import android.view.Surface;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f10479a;

    /* renamed from: b, reason: collision with root package name */
    public final Surface f10480b;

    public i(int i10, Surface surface) {
        this.f10479a = i10;
        if (surface != null) {
            this.f10480b = surface;
            return;
        }
        throw new NullPointerException("Null surface");
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof i) {
                i iVar = (i) obj;
                if (this.f10479a == iVar.f10479a && this.f10480b.equals(iVar.f10480b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f10480b.hashCode() ^ ((this.f10479a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "Result{resultCode=" + this.f10479a + ", surface=" + this.f10480b + "}";
    }
}
