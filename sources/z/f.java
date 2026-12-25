package z;

import android.graphics.Matrix;
import f0.q2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public final q2 f10454a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10455b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10456c;

    /* renamed from: d, reason: collision with root package name */
    public final Matrix f10457d;
    public final int e;

    public f(q2 q2Var, long j7, int i10, Matrix matrix, int i11) {
        if (q2Var != null) {
            this.f10454a = q2Var;
            this.f10455b = j7;
            this.f10456c = i10;
            this.f10457d = matrix;
            this.e = i11;
            return;
        }
        throw new NullPointerException("Null tagBundle");
    }

    @Override // z.s0
    public final q2 a() {
        return this.f10454a;
    }

    @Override // z.s0
    public final int b() {
        return this.e;
    }

    @Override // z.s0
    public final long c() {
        return this.f10455b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f10454a.equals(fVar.f10454a) && this.f10455b == fVar.f10455b && this.f10456c == fVar.f10456c && this.f10457d.equals(fVar.f10457d) && this.e == fVar.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f10454a.hashCode() ^ 1000003) * 1000003;
        long j7 = this.f10455b;
        return this.e ^ ((((((hashCode ^ ((int) ((j7 >>> 32) ^ j7))) * 1000003) ^ this.f10456c) * 1000003) ^ this.f10457d.hashCode()) * 1000003);
    }

    public final String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.f10454a + ", timestamp=" + this.f10455b + ", rotationDegrees=" + this.f10456c + ", sensorToBufferTransformMatrix=" + this.f10457d + ", flashState=" + this.e + "}";
    }
}
