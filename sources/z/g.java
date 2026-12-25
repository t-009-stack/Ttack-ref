package z;

import android.graphics.Rect;
import android.util.Size;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Size f10473a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f10474b;

    /* renamed from: c, reason: collision with root package name */
    public final f0.c0 f10475c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10476d;
    public final boolean e;

    public g(Size size, Rect rect, f0.c0 c0Var, int i10, boolean z3) {
        if (size != null) {
            this.f10473a = size;
            if (rect != null) {
                this.f10474b = rect;
                this.f10475c = c0Var;
                this.f10476d = i10;
                this.e = z3;
                return;
            }
            throw new NullPointerException("Null inputCropRect");
        }
        throw new NullPointerException("Null inputSize");
    }

    public final boolean equals(Object obj) {
        f0.c0 c0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            f0.c0 c0Var2 = gVar.f10475c;
            if (this.f10473a.equals(gVar.f10473a) && this.f10474b.equals(gVar.f10474b) && ((c0Var = this.f10475c) != null ? c0Var.equals(c0Var2) : c0Var2 == null) && this.f10476d == gVar.f10476d && this.e == gVar.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10;
        int hashCode2 = (((this.f10473a.hashCode() ^ 1000003) * 1000003) ^ this.f10474b.hashCode()) * 1000003;
        f0.c0 c0Var = this.f10475c;
        if (c0Var == null) {
            hashCode = 0;
        } else {
            hashCode = c0Var.hashCode();
        }
        int i11 = (((hashCode2 ^ hashCode) * 1000003) ^ this.f10476d) * 1000003;
        if (this.e) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        return i10 ^ i11;
    }

    public final String toString() {
        return "CameraInputInfo{inputSize=" + this.f10473a + ", inputCropRect=" + this.f10474b + ", cameraInternal=" + this.f10475c + ", rotationDegrees=" + this.f10476d + ", mirroring=" + this.e + "}";
    }
}
