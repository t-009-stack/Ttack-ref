package z;

import android.graphics.Matrix;
import android.graphics.Rect;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f10491a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10492b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10493c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10494d;
    public final Matrix e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f10495f;

    public j(Rect rect, int i10, int i11, boolean z3, Matrix matrix, boolean z10) {
        if (rect != null) {
            this.f10491a = rect;
            this.f10492b = i10;
            this.f10493c = i11;
            this.f10494d = z3;
            if (matrix != null) {
                this.e = matrix;
                this.f10495f = z10;
                return;
            }
            throw new NullPointerException("Null getSensorToBufferTransform");
        }
        throw new NullPointerException("Null getCropRect");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f10491a.equals(jVar.f10491a) && this.f10492b == jVar.f10492b && this.f10493c == jVar.f10493c && this.f10494d == jVar.f10494d && this.e.equals(jVar.e) && this.f10495f == jVar.f10495f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = (((((this.f10491a.hashCode() ^ 1000003) * 1000003) ^ this.f10492b) * 1000003) ^ this.f10493c) * 1000003;
        int i11 = 1237;
        if (this.f10494d) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        int hashCode2 = (((hashCode ^ i10) * 1000003) ^ this.e.hashCode()) * 1000003;
        if (this.f10495f) {
            i11 = 1231;
        }
        return hashCode2 ^ i11;
    }

    public final String toString() {
        return "TransformationInfo{getCropRect=" + this.f10491a + ", getRotationDegrees=" + this.f10492b + ", getTargetRotation=" + this.f10493c + ", hasCameraTransform=" + this.f10494d + ", getSensorToBufferTransform=" + this.e + ", isMirroring=" + this.f10495f + "}";
    }
}
