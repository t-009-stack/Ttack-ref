package org.maplibre.android.camera;

import android.os.Parcel;
import android.os.Parcelable;
import h.a;
import java.util.Arrays;
import org.maplibre.android.geometry.LatLng;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class CameraPosition implements Parcelable {

    @a
    public final double bearing;

    @a
    public final double centerAltitude;

    @a
    public final double fov;

    @a
    public final double[] padding;

    @a
    public final double roll;

    @a
    public final LatLng target;

    @a
    public final double tilt;

    @a
    public final double zoom;
    public static final CameraPosition P = new CameraPosition(new LatLng(), 0.0d, 0.0d, 0.0d, new double[]{0.0d, 0.0d, 0.0d, 0.0d});
    public static final Parcelable.Creator<CameraPosition> CREATOR = new cb.a(0);

    @a
    public CameraPosition(LatLng latLng, double d10, double d11, double d12, double d13, double d14, double d15, double[] dArr) {
        this.target = latLng;
        this.centerAltitude = d10;
        this.zoom = d11;
        this.tilt = d12;
        this.bearing = d13;
        this.roll = d14;
        this.fov = d15;
        this.padding = dArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && CameraPosition.class.equals(obj.getClass())) {
            CameraPosition cameraPosition = (CameraPosition) obj;
            LatLng latLng = this.target;
            if ((latLng == null || j.b(latLng, cameraPosition.target)) && this.centerAltitude == cameraPosition.centerAltitude && this.zoom == cameraPosition.zoom && this.tilt == cameraPosition.tilt && this.roll == cameraPosition.roll && this.fov == cameraPosition.fov && this.bearing == cameraPosition.bearing && Arrays.equals(this.padding, cameraPosition.padding)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        long doubleToLongBits = Double.doubleToLongBits(this.bearing);
        int i11 = ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31;
        LatLng latLng = this.target;
        if (latLng != null) {
            i10 = latLng.hashCode();
        } else {
            i10 = 0;
        }
        long doubleToLongBits2 = Double.doubleToLongBits(this.centerAltitude);
        int i12 = ((i11 + i10) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
        long doubleToLongBits3 = Double.doubleToLongBits(this.tilt);
        int i13 = (i12 * 31) + ((int) (doubleToLongBits3 ^ (doubleToLongBits3 >>> 32)));
        long doubleToLongBits4 = Double.doubleToLongBits(this.roll);
        int i14 = (i13 * 31) + ((int) (doubleToLongBits4 ^ (doubleToLongBits4 >>> 32)));
        long doubleToLongBits5 = Double.doubleToLongBits(this.fov);
        int i15 = (i14 * 31) + ((int) (doubleToLongBits5 ^ (doubleToLongBits5 >>> 32)));
        long doubleToLongBits6 = Double.doubleToLongBits(this.zoom);
        return Arrays.hashCode(this.padding) + (((i15 * 31) + ((int) ((doubleToLongBits6 >>> 32) ^ doubleToLongBits6))) * 31);
    }

    public final String toString() {
        return "Target: " + this.target + ", Center Altitude:" + this.centerAltitude + ", Zoom:" + this.zoom + ", Bearing:" + this.bearing + ", Tilt:" + this.tilt + ", Roll:" + this.roll + ", FOV:" + this.fov + ", Padding:" + Arrays.toString(this.padding);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        j.f("out", parcel);
        parcel.writeDouble(this.bearing);
        parcel.writeParcelable(this.target, i10);
        parcel.writeDouble(this.centerAltitude);
        parcel.writeDouble(this.tilt);
        parcel.writeDouble(this.roll);
        parcel.writeDouble(this.fov);
        parcel.writeDouble(this.zoom);
        double[] dArr = this.padding;
        if (dArr != null) {
            parcel.writeInt(dArr.length);
            for (double d10 : this.padding) {
                parcel.writeDouble(d10);
            }
            return;
        }
        parcel.writeInt(-1);
    }

    @a
    public CameraPosition(LatLng latLng, double d10, double d11, double d12, double[] dArr) {
        this(latLng, 0.0d, d10, d11, d12, 0.0d, 36.86989764584402d, dArr);
    }
}
