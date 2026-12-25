package cb;

import java.util.Arrays;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.maps.v;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements b {

    /* renamed from: a, reason: collision with root package name */
    public final double f1392a;

    /* renamed from: b, reason: collision with root package name */
    public final LatLng f1393b;

    /* renamed from: c, reason: collision with root package name */
    public final double f1394c;

    /* renamed from: d, reason: collision with root package name */
    public final double f1395d;
    public final double e;

    /* renamed from: f, reason: collision with root package name */
    public final double f1396f;

    /* renamed from: g, reason: collision with root package name */
    public final double f1397g;

    /* renamed from: h, reason: collision with root package name */
    public final double[] f1398h;

    public d(LatLng latLng, double d10, double d11, double d12, double d13, double d14, double d15, double[] dArr) {
        this.f1392a = d10;
        this.f1393b = latLng;
        this.f1394c = d11;
        this.f1395d = d12;
        this.e = d13;
        this.f1396f = d14;
        this.f1397g = d15;
        this.f1398h = dArr;
    }

    @Override // cb.b
    public final CameraPosition a(v vVar) {
        j.f("maplibreMap", vVar);
        if (this.f1393b == null) {
            CameraPosition b10 = vVar.b();
            j.e("getCameraPosition(...)", b10);
            return new CameraPosition(b10.target, this.f1397g, this.f1395d, this.f1392a, this.f1398h);
        }
        return new CameraPosition(this.f1393b, this.f1397g, this.f1395d, this.f1392a, this.f1398h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !d.class.equals(obj.getClass())) {
            return false;
        }
        d dVar = (d) obj;
        LatLng latLng = dVar.f1393b;
        if (Double.compare(dVar.f1392a, this.f1392a) != 0 || Double.compare(dVar.f1395d, this.f1395d) != 0 || Double.compare(dVar.e, this.e) != 0 || Double.compare(dVar.f1396f, this.f1396f) != 0 || Double.compare(dVar.f1397g, this.f1397g) != 0 || Double.compare(dVar.f1394c, this.f1394c) != 0) {
            return false;
        }
        LatLng latLng2 = this.f1393b;
        if (latLng2 == null ? latLng != null : !j.b(latLng2, latLng)) {
            return false;
        }
        return Arrays.equals(this.f1398h, dVar.f1398h);
    }

    public final int hashCode() {
        int i10;
        long doubleToLongBits = Double.doubleToLongBits(this.f1392a);
        int i11 = ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31;
        LatLng latLng = this.f1393b;
        if (latLng != null) {
            i10 = latLng.hashCode();
        } else {
            i10 = 0;
        }
        long doubleToLongBits2 = Double.doubleToLongBits(this.f1394c);
        int i12 = ((i11 + i10) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
        long doubleToLongBits3 = Double.doubleToLongBits(this.f1395d);
        int i13 = (i12 * 31) + ((int) (doubleToLongBits3 ^ (doubleToLongBits3 >>> 32)));
        long doubleToLongBits4 = Double.doubleToLongBits(this.e);
        int i14 = (i13 * 31) + ((int) (doubleToLongBits4 ^ (doubleToLongBits4 >>> 32)));
        long doubleToLongBits5 = Double.doubleToLongBits(this.f1396f);
        int i15 = (i14 * 31) + ((int) (doubleToLongBits5 ^ (doubleToLongBits5 >>> 32)));
        long doubleToLongBits6 = Double.doubleToLongBits(this.f1397g);
        return Arrays.hashCode(this.f1398h) + (((i15 * 31) + ((int) ((doubleToLongBits6 >>> 32) ^ doubleToLongBits6))) * 31);
    }

    public final String toString() {
        String arrays = Arrays.toString(this.f1398h);
        StringBuilder sb2 = new StringBuilder("CameraPositionUpdate{bearing=");
        sb2.append(this.f1392a);
        sb2.append(", target=");
        sb2.append(this.f1393b);
        sb2.append(", centerAltitude=");
        sb2.append(this.f1394c);
        sb2.append(", tilt=");
        sb2.append(this.f1395d);
        sb2.append(", roll=");
        sb2.append(this.e);
        sb2.append(", fov=");
        sb2.append(this.f1396f);
        sb2.append(", zoom=");
        sb2.append(this.f1397g);
        sb2.append(", padding=");
        return a1.a.p(sb2, arrays, "}");
    }
}
