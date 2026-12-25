package v4;

import java.util.Arrays;
import s8.j;
import t6.e;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements a {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f9092a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f9093b;

    public c(float[] fArr, float[] fArr2) {
        if (fArr.length == fArr2.length && fArr.length != 0) {
            this.f9092a = fArr;
            this.f9093b = fArr2;
            return;
        }
        throw new IllegalArgumentException("Array lengths must match and be nonzero");
    }

    @Override // v4.a
    public final float a(float f10) {
        return e.a(f10, this.f9093b, this.f9092a);
    }

    @Override // v4.a
    public final float b(float f10) {
        return e.a(f10, this.f9092a, this.f9093b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Arrays.equals(this.f9092a, cVar.f9092a) && Arrays.equals(this.f9093b, cVar.f9093b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f9093b) + (Arrays.hashCode(this.f9092a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FontScaleConverter{fromSpValues=");
        String arrays = Arrays.toString(this.f9092a);
        j.e("toString(...)", arrays);
        sb2.append(arrays);
        sb2.append(", toDpValues=");
        String arrays2 = Arrays.toString(this.f9093b);
        j.e("toString(...)", arrays2);
        sb2.append(arrays2);
        sb2.append('}');
        return sb2.toString();
    }
}
