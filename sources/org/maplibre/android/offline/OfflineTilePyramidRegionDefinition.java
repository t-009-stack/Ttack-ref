package org.maplibre.android.offline;

import android.os.Parcel;
import android.os.Parcelable;
import cb.a;
import com.oxprobabillity.hardtack.i1;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.geometry.LatLngBounds;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class OfflineTilePyramidRegionDefinition implements OfflineRegionDefinition {
    public static final Parcelable.Creator<?> CREATOR = new a(12);

    @h.a
    private final LatLngBounds bounds;

    @h.a
    private boolean includeIdeographs;

    @h.a
    private double maxZoom;

    @h.a
    private double minZoom;

    @h.a
    private float pixelRatio;

    @h.a
    private String styleURL;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @h.a
    public OfflineTilePyramidRegionDefinition(String str, LatLngBounds latLngBounds, double d10, double d11, float f10) {
        this(str, latLngBounds, d10, d11, f10, false);
        j.f("bounds", latLngBounds);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // org.maplibre.android.offline.OfflineRegionDefinition
    public final LatLngBounds getBounds() {
        return this.bounds;
    }

    @Override // org.maplibre.android.offline.OfflineRegionDefinition
    public final boolean getIncludeIdeographs() {
        return this.includeIdeographs;
    }

    @Override // org.maplibre.android.offline.OfflineRegionDefinition
    public final double getMaxZoom() {
        return this.maxZoom;
    }

    @Override // org.maplibre.android.offline.OfflineRegionDefinition
    public final double getMinZoom() {
        return this.minZoom;
    }

    @Override // org.maplibre.android.offline.OfflineRegionDefinition
    public final float getPixelRatio() {
        return this.pixelRatio;
    }

    @Override // org.maplibre.android.offline.OfflineRegionDefinition
    public final String getStyleURL() {
        return this.styleURL;
    }

    @Override // org.maplibre.android.offline.OfflineRegionDefinition
    public final String getType() {
        return "tileregion";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        j.f("dest", parcel);
        parcel.writeString(this.styleURL);
        LatLngBounds latLngBounds = this.bounds;
        if (latLngBounds != null) {
            parcel.writeDouble(latLngBounds.latitudeNorth);
            parcel.writeDouble(this.bounds.longitudeEast);
            parcel.writeDouble(this.bounds.latitudeSouth);
            parcel.writeDouble(this.bounds.longitudeWest);
        }
        parcel.writeDouble(this.minZoom);
        parcel.writeDouble(this.maxZoom);
        parcel.writeFloat(this.pixelRatio);
        parcel.writeByte(this.includeIdeographs ? (byte) 1 : (byte) 0);
    }

    @h.a
    public OfflineTilePyramidRegionDefinition(String str, LatLngBounds latLngBounds, double d10, double d11, float f10, boolean z3) {
        j.f("bounds", latLngBounds);
        this.styleURL = str;
        this.bounds = latLngBounds;
        this.minZoom = d10;
        this.maxZoom = d11;
        this.pixelRatio = f10;
        this.includeIdeographs = z3;
    }

    public OfflineTilePyramidRegionDefinition(Parcel parcel) {
        this.styleURL = parcel.readString();
        i1 i1Var = new i1(2);
        i1Var.n(new LatLng(parcel.readDouble(), parcel.readDouble()));
        i1Var.n(new LatLng(parcel.readDouble(), parcel.readDouble()));
        this.bounds = i1Var.c();
        this.minZoom = parcel.readDouble();
        this.maxZoom = parcel.readDouble();
        this.pixelRatio = parcel.readFloat();
        this.includeIdeographs = parcel.readByte() != 0;
    }
}
