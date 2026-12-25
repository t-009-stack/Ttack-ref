package org.maplibre.android.style.light;

import h.a;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class Position {

    @a
    private float azimuthalAngle;

    @a
    private float polarAngle;

    @a
    private float radialCoordinate;

    /* JADX WARN: Type inference failed for: r0v0, types: [org.maplibre.android.style.light.Position, java.lang.Object] */
    @a
    public static Position fromPosition(float f10, float f11, float f12) {
        ?? obj = new Object();
        ((Position) obj).radialCoordinate = f10;
        ((Position) obj).azimuthalAngle = f11;
        ((Position) obj).polarAngle = f12;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Position position = (Position) obj;
            if (Float.compare(position.radialCoordinate, this.radialCoordinate) == 0 && Float.compare(position.azimuthalAngle, this.azimuthalAngle) == 0 && Float.compare(position.polarAngle, this.polarAngle) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11;
        float f10 = this.radialCoordinate;
        int i12 = 0;
        if (f10 != 0.0f) {
            i10 = Float.floatToIntBits(f10);
        } else {
            i10 = 0;
        }
        int i13 = i10 * 31;
        float f11 = this.azimuthalAngle;
        if (f11 != 0.0f) {
            i11 = Float.floatToIntBits(f11);
        } else {
            i11 = 0;
        }
        int i14 = (i13 + i11) * 31;
        float f12 = this.polarAngle;
        if (f12 != 0.0f) {
            i12 = Float.floatToIntBits(f12);
        }
        return i14 + i12;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Position{radialCoordinate=");
        sb2.append(this.radialCoordinate);
        sb2.append(", azimuthalAngle=");
        sb2.append(this.azimuthalAngle);
        sb2.append(", polarAngle=");
        return a1.a.n(sb2, this.polarAngle, '}');
    }
}
