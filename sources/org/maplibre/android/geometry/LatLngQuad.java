package org.maplibre.android.geometry;

import android.os.Parcel;
import android.os.Parcelable;
import cb.a;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class LatLngQuad implements Parcelable {
    public static final Parcelable.Creator<LatLngQuad> CREATOR = new a(5);

    @h.a
    private final LatLng bottomLeft;

    @h.a
    private final LatLng bottomRight;

    @h.a
    private final LatLng topLeft;

    @h.a
    private final LatLng topRight;

    @h.a
    public LatLngQuad(LatLng latLng, LatLng latLng2, LatLng latLng3, LatLng latLng4) {
        j.f("topLeft", latLng);
        j.f("topRight", latLng2);
        j.f("bottomRight", latLng3);
        j.f("bottomLeft", latLng4);
        this.topLeft = latLng;
        this.topRight = latLng2;
        this.bottomRight = latLng3;
        this.bottomLeft = latLng4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!LatLngQuad.class.equals(cls)) {
            return false;
        }
        j.d("null cannot be cast to non-null type org.maplibre.android.geometry.LatLngQuad", obj);
        LatLngQuad latLngQuad = (LatLngQuad) obj;
        if (j.b(this.topLeft, latLngQuad.topLeft) && j.b(this.topRight, latLngQuad.topRight) && j.b(this.bottomRight, latLngQuad.bottomRight) && j.b(this.bottomLeft, latLngQuad.bottomLeft)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.bottomLeft.hashCode() + ((this.bottomRight.hashCode() + ((this.topRight.hashCode() + (this.topLeft.hashCode() * 31)) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        j.f("out", parcel);
        this.topLeft.writeToParcel(parcel, i10);
        this.topRight.writeToParcel(parcel, i10);
        this.bottomRight.writeToParcel(parcel, i10);
        this.bottomLeft.writeToParcel(parcel, i10);
    }
}
