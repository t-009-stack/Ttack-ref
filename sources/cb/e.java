package cb;

import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.maps.v;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements b {

    /* renamed from: a, reason: collision with root package name */
    public final double f1399a;

    public e(double d10) {
        this.f1399a = d10;
    }

    @Override // cb.b
    public final CameraPosition a(v vVar) {
        j.f("maplibreMap", vVar);
        CameraPosition b10 = vVar.b();
        j.e("getCameraPosition(...)", b10);
        double d10 = b10.bearing;
        return new CameraPosition(b10.target, this.f1399a, b10.tilt, d10, b10.padding);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && e.class.equals(obj.getClass()) && Double.compare(((e) obj).f1399a, this.f1399a) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f1399a);
        return (93 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 961;
    }

    public final String toString() {
        return "ZoomUpdate{type=3, zoom=" + this.f1399a + ", x=0.0, y=0.0}";
    }
}
