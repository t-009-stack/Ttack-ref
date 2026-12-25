package org.maplibre.android.geometry;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import cb.a;
import org.maplibre.geojson.Point;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class LatLng implements Parcelable {
    public static final Parcelable.Creator<LatLng> CREATOR = new a(3);
    public final double P;

    @h.a
    private double latitude;

    @h.a
    private double longitude;

    public LatLng() {
        d(0.0d);
        e(0.0d);
    }

    public final double a(LatLng latLng) {
        j.f("other", latLng);
        Point fromLngLat = Point.fromLngLat(this.longitude, this.latitude);
        Point fromLngLat2 = Point.fromLngLat(latLng.longitude, latLng.latitude);
        double a10 = vb.a.a(fromLngLat2.latitude() - fromLngLat.latitude());
        double a11 = vb.a.a(fromLngLat2.longitude() - fromLngLat.longitude());
        double a12 = vb.a.a(fromLngLat.latitude());
        double a13 = vb.a.a(fromLngLat2.latitude());
        double cos = (Math.cos(a13) * Math.cos(a12) * Math.pow(Math.sin(a11 / 2.0d), 2.0d)) + Math.pow(Math.sin(a10 / 2.0d), 2.0d);
        return ((Double) vb.a.f9113a.get("metres")).doubleValue() * Math.atan2(Math.sqrt(cos), Math.sqrt(1.0d - cos)) * 2.0d;
    }

    public final double b() {
        return this.latitude;
    }

    public final double c() {
        return this.longitude;
    }

    public final void d(double d10) {
        if (!Double.isNaN(d10)) {
            if (Math.abs(d10) <= 90.0d) {
                this.latitude = d10;
                return;
            }
            throw new IllegalArgumentException("latitude must be between -90 and 90");
        }
        throw new IllegalArgumentException("latitude must not be NaN");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void e(double d10) {
        if (!Double.isNaN(d10)) {
            if (!Double.isInfinite(d10)) {
                this.longitude = d10;
                return;
            }
            throw new IllegalArgumentException("longitude must not be infinite");
        }
        throw new IllegalArgumentException("longitude must not be NaN");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && LatLng.class.equals(obj.getClass())) {
            LatLng latLng = (LatLng) obj;
            if (Double.compare(latLng.P, this.P) == 0 && Double.compare(latLng.latitude, this.latitude) == 0 && Double.compare(latLng.longitude, this.longitude) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.latitude);
        long doubleToLongBits2 = Double.doubleToLongBits(this.longitude);
        int i10 = (((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
        long doubleToLongBits3 = Double.doubleToLongBits(this.P);
        return (i10 * 31) + ((int) ((doubleToLongBits3 >>> 32) ^ doubleToLongBits3));
    }

    public final String toString() {
        return "LatLng [latitude=" + this.latitude + ", longitude=" + this.longitude + ", altitude=" + this.P + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        j.f("out", parcel);
        parcel.writeDouble(this.latitude);
        parcel.writeDouble(this.longitude);
        parcel.writeDouble(this.P);
    }

    @h.a
    public LatLng(double d10, double d11) {
        d(d10);
        e(d11);
    }

    public LatLng(Location location) {
        j.f("location", location);
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        double altitude = location.getAltitude();
        d(latitude);
        e(longitude);
        this.P = altitude;
    }

    public LatLng(Parcel parcel) {
        d(parcel.readDouble());
        e(parcel.readDouble());
        this.P = parcel.readDouble();
    }
}
