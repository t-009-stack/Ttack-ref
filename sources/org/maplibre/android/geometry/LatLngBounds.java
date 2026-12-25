package org.maplibre.android.geometry;

import android.os.Parcel;
import android.os.Parcelable;
import com.oxprobabillity.hardtack.i1;
import fb.b;
import h.a;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class LatLngBounds implements Parcelable {

    @a
    public final double latitudeNorth;

    @a
    public final double latitudeSouth;

    @a
    public final double longitudeEast;

    @a
    public final double longitudeWest;
    public static final fb.a Companion = new Object();
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new cb.a(4);

    @a
    public LatLngBounds(double d10, double d11, double d12, double d13) {
        this.latitudeNorth = d10;
        this.longitudeEast = d11;
        this.latitudeSouth = d12;
        this.longitudeWest = d13;
    }

    private final boolean containsLatitude(double d10) {
        if (d10 <= this.latitudeNorth && d10 >= this.latitudeSouth) {
            return true;
        }
        return false;
    }

    private final boolean containsLongitude(double d10) {
        if (d10 <= this.longitudeEast && d10 >= this.longitudeWest) {
            return true;
        }
        return false;
    }

    public static final LatLngBounds from(double d10, double d11, double d12, double d13) {
        Companion.getClass();
        fb.a.a(d10, d11, d12, d13);
        return new LatLngBounds(d10, d11, d12, d13);
    }

    private final LatLngBounds intersectNoParamCheck(double d10, double d11, double d12, double d13) {
        double max = Math.max(this.longitudeWest, d13);
        double min = Math.min(this.longitudeEast, d11);
        if (min >= max) {
            double max2 = Math.max(this.latitudeSouth, d12);
            double min2 = Math.min(this.latitudeNorth, d10);
            if (min2 >= max2) {
                return new LatLngBounds(min2, min, max2, max);
            }
            return null;
        }
        return null;
    }

    private final LatLngBounds unionNoParamCheck(double d10, double d11, double d12, double d13) {
        double d14 = this.latitudeNorth;
        if (d14 >= d10) {
            d10 = d14;
        }
        double d15 = this.longitudeEast;
        if (d15 >= d11) {
            d11 = d15;
        }
        double d16 = this.latitudeSouth;
        if (d16 <= d12) {
            d12 = d16;
        }
        double d17 = this.longitudeWest;
        if (d17 <= d13) {
            d13 = d17;
        }
        return new LatLngBounds(d10, d11, d12, d13);
    }

    public static final LatLngBounds world() {
        Companion.getClass();
        fb.a.a(90.0d, 180.0d, -90.0d, -180.0d);
        return new LatLngBounds(90.0d, 180.0d, -90.0d, -180.0d);
    }

    public final boolean contains(LatLng latLng) {
        j.f("latLng", latLng);
        return containsLatitude(latLng.b()) && containsLongitude(latLng.c());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LatLngBounds) {
            LatLngBounds latLngBounds = (LatLngBounds) obj;
            if (this.latitudeNorth == latLngBounds.latitudeNorth && this.latitudeSouth == latLngBounds.latitudeSouth && this.longitudeEast == latLngBounds.longitudeEast && this.longitudeWest == latLngBounds.longitudeWest) {
                return true;
            }
        }
        return false;
    }

    public final LatLng getCenter() {
        return new LatLng((this.latitudeNorth + this.latitudeSouth) / 2.0d, (this.longitudeEast + this.longitudeWest) / 2.0d);
    }

    public final double getLatNorth() {
        return this.latitudeNorth;
    }

    public final double getLatSouth() {
        return this.latitudeSouth;
    }

    public final double getLatitudeSpan() {
        return Math.abs(this.latitudeNorth - this.latitudeSouth);
    }

    public final double getLonEast() {
        return this.longitudeEast;
    }

    public final double getLonWest() {
        return this.longitudeWest;
    }

    public final double getLongitudeSpan() {
        return Math.abs(this.longitudeEast - this.longitudeWest);
    }

    public final LatLng getNorthEast() {
        return new LatLng(this.latitudeNorth, this.longitudeEast);
    }

    public final LatLng getNorthWest() {
        return new LatLng(this.latitudeNorth, this.longitudeWest);
    }

    public final LatLng getSouthEast() {
        return new LatLng(this.latitudeSouth, this.longitudeEast);
    }

    public final LatLng getSouthWest() {
        return new LatLng(this.latitudeSouth, this.longitudeWest);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, fb.b] */
    public final b getSpan() {
        double latitudeSpan = getLatitudeSpan();
        double longitudeSpan = getLongitudeSpan();
        ?? obj = new Object();
        obj.P = latitudeSpan;
        obj.Q = longitudeSpan;
        return obj;
    }

    public int hashCode() {
        double d10 = 90;
        double d11 = ((this.latitudeSouth + d10) * 1000) + this.latitudeNorth + d10;
        double d12 = 180;
        return (int) (((this.longitudeWest + d12) * 1000000000) + ((this.longitudeEast + d12) * 1000000) + d11);
    }

    public final LatLngBounds include(LatLng latLng) {
        j.f("latLng", latLng);
        i1 i1Var = new i1(2);
        i1Var.n(getNorthEast());
        i1Var.n(getSouthWest());
        i1Var.n(latLng);
        return i1Var.c();
    }

    public final LatLngBounds intersect(LatLngBounds latLngBounds) {
        j.f("box", latLngBounds);
        return intersectNoParamCheck(latLngBounds.latitudeNorth, latLngBounds.longitudeEast, latLngBounds.latitudeSouth, latLngBounds.longitudeWest);
    }

    public final boolean isEmptySpan() {
        if (getLongitudeSpan() == 0.0d || getLatitudeSpan() == 0.0d) {
            return true;
        }
        return false;
    }

    public final LatLng[] toLatLngs() {
        return new LatLng[]{getNorthEast(), getSouthWest()};
    }

    public String toString() {
        return "N:" + this.latitudeNorth + "; E:" + this.longitudeEast + "; S:" + this.latitudeSouth + "; W:" + this.longitudeWest;
    }

    public final LatLngBounds union(LatLngBounds latLngBounds) {
        j.f("bounds", latLngBounds);
        return unionNoParamCheck(latLngBounds.latitudeNorth, latLngBounds.longitudeEast, latLngBounds.latitudeSouth, latLngBounds.longitudeWest);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        j.f("out", parcel);
        parcel.writeDouble(this.latitudeNorth);
        parcel.writeDouble(this.longitudeEast);
        parcel.writeDouble(this.latitudeSouth);
        parcel.writeDouble(this.longitudeWest);
    }

    public final boolean contains(LatLngBounds latLngBounds) {
        j.f("other", latLngBounds);
        return contains(latLngBounds.getNorthEast()) && contains(latLngBounds.getSouthWest());
    }

    public final LatLngBounds intersect(double d10, double d11, double d12, double d13) {
        Companion.getClass();
        fb.a.a(d10, d11, d12, d13);
        LatLngBounds intersectNoParamCheck = intersectNoParamCheck(d10, d11, d12, d13);
        j.c(intersectNoParamCheck);
        return intersectNoParamCheck;
    }

    public final LatLngBounds union(double d10, double d11, double d12, double d13) {
        Companion.getClass();
        fb.a.a(d10, d11, d12, d13);
        return unionNoParamCheck(d10, d11, d12, d13);
    }

    public static final LatLngBounds from(int i10, int i11, int i12) {
        Companion.getClass();
        double d10 = i10;
        return new LatLngBounds(fb.a.b(i10, i12), (((i11 + 1) / Math.pow(2.0d, d10)) * 360.0d) - 180.0d, fb.a.b(i10, i12 + 1), ((i11 / Math.pow(2.0d, d10)) * 360.0d) - 180.0d);
    }
}
