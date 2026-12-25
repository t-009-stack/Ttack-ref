package cb;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.versionedparcelable.ParcelImpl;
import com.github.luben.zstd.BuildConfig;
import f.h;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.geometry.LatLngBounds;
import org.maplibre.android.geometry.LatLngQuad;
import org.maplibre.android.geometry.ProjectedMeters;
import org.maplibre.android.location.x;
import org.maplibre.android.log.Logger;
import org.maplibre.android.maps.w;
import org.maplibre.android.offline.OfflineGeometryRegionDefinition;
import org.maplibre.android.offline.OfflineTilePyramidRegionDefinition;
import org.maplibre.android.util.DefaultStyle;
import org.maplibre.android.util.TileServerOptions;
import q5.g;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1389a;

    public /* synthetic */ a(int i10) {
        this.f1389a = i10;
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Object, fb.b] */
    /* JADX WARN: Type inference failed for: r0v25, types: [org.maplibre.android.geometry.ProjectedMeters, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.lang.Object, org.maplibre.android.location.x] */
    /* JADX WARN: Type inference failed for: r0v28, types: [org.maplibre.android.maps.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v33, types: [android.view.View$BaseSavedState, q5.g, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        LatLng latLng;
        double[] dArr;
        Object readParcelable;
        Intent intent;
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        boolean z30;
        boolean z31;
        boolean z32;
        boolean z33;
        switch (this.f1389a) {
            case 0:
                j.f("parcel", parcel);
                double readDouble = parcel.readDouble();
                if (Build.VERSION.SDK_INT > 33) {
                    readParcelable = parcel.readParcelable(LatLng.class.getClassLoader(), LatLng.class);
                    latLng = (LatLng) readParcelable;
                } else {
                    latLng = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
                }
                LatLng latLng2 = latLng;
                double readDouble2 = parcel.readDouble();
                double readDouble3 = parcel.readDouble();
                double readDouble4 = parcel.readDouble();
                double readDouble5 = parcel.readDouble();
                double readDouble6 = parcel.readDouble();
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    dArr = new double[readInt];
                    for (int i10 = 0; i10 < readInt; i10++) {
                        dArr[i10] = parcel.readDouble();
                    }
                } else {
                    dArr = null;
                }
                return new CameraPosition(latLng2, readDouble2, readDouble6, readDouble3, readDouble, readDouble4, readDouble5, dArr);
            case BuildConfig.VERSION_CODE /* 1 */:
                j.f("parcel", parcel);
                int readInt2 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    intent = null;
                } else {
                    intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
                }
                return new f.a(intent, readInt2);
            case Logger.VERBOSE /* 2 */:
                j.f("inParcel", parcel);
                return new h(parcel);
            case Logger.DEBUG /* 3 */:
                j.f("parcel", parcel);
                return new LatLng(parcel);
            case Logger.INFO /* 4 */:
                j.f("parcel", parcel);
                LatLngBounds.Companion.getClass();
                return new LatLngBounds(parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble());
            case 5:
                j.f("parcel", parcel);
                return new LatLngQuad(new LatLng(parcel), new LatLng(parcel), new LatLng(parcel), new LatLng(parcel));
            case 6:
                j.f("parcel", parcel);
                ?? obj = new Object();
                obj.P = parcel.readDouble();
                obj.Q = parcel.readDouble();
                return obj;
            case 7:
                j.f("parcel", parcel);
                ?? obj2 = new Object();
                obj2.P = parcel.readDouble();
                obj2.Q = parcel.readDouble();
                return obj2;
            case 8:
                return new ParcelImpl(parcel);
            case j1.d.f4947d /* 9 */:
                ?? obj3 = new Object();
                obj3.P = parcel.readFloat();
                obj3.Q = parcel.readInt();
                obj3.R = parcel.readInt();
                obj3.S = parcel.readString();
                obj3.T = parcel.readInt();
                obj3.U = parcel.readString();
                obj3.V = parcel.readInt();
                obj3.W = parcel.readString();
                obj3.X = parcel.readInt();
                obj3.Y = parcel.readString();
                obj3.Z = parcel.readInt();
                obj3.f7267a0 = parcel.readString();
                obj3.f7268b0 = parcel.readInt();
                obj3.f7269c0 = parcel.readString();
                obj3.f7270d0 = (Integer) parcel.readValue(Integer.class.getClassLoader());
                obj3.f7271e0 = (Integer) parcel.readValue(Integer.class.getClassLoader());
                obj3.f7272f0 = (Integer) parcel.readValue(Integer.class.getClassLoader());
                obj3.f7273g0 = (Integer) parcel.readValue(Integer.class.getClassLoader());
                obj3.f7274h0 = (Integer) parcel.readValue(Integer.class.getClassLoader());
                obj3.f7275i0 = parcel.readFloat();
                boolean z34 = false;
                if (parcel.readByte() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                obj3.f7276j0 = z3;
                obj3.f7277k0 = parcel.readLong();
                obj3.f7278l0 = parcel.createIntArray();
                obj3.f7279m0 = parcel.readFloat();
                obj3.f7280n0 = parcel.readFloat();
                if (parcel.readByte() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                obj3.f7281o0 = z10;
                obj3.f7282p0 = parcel.readFloat();
                obj3.f7283q0 = parcel.readFloat();
                obj3.f7284r0 = (RectF) parcel.readParcelable(RectF.class.getClassLoader());
                obj3.f7285s0 = parcel.readString();
                obj3.f7286t0 = parcel.readString();
                if (parcel.readByte() != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                obj3.f7287u0 = z11;
                obj3.v0 = parcel.readFloat();
                if (parcel.readByte() != 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                obj3.f7288w0 = z12;
                if (parcel.readByte() != 0) {
                    z34 = true;
                }
                obj3.f7289x0 = z34;
                obj3.f7290y0 = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
                obj3.f7291z0 = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
                obj3.A0 = (Integer) parcel.readValue(Integer.class.getClassLoader());
                obj3.B0 = parcel.readFloat();
                obj3.C0 = parcel.readFloat();
                obj3.D0 = parcel.readFloat();
                return obj3;
            case j1.d.f4948f /* 10 */:
                ?? obj4 = new Object();
                boolean z35 = true;
                obj4.R = true;
                obj4.S = true;
                obj4.T = 8388661;
                obj4.W = true;
                obj4.X = 8388691;
                obj4.Z = -1;
                obj4.f7467a0 = true;
                obj4.f7468b0 = 8388691;
                obj4.f7470d0 = 0.0d;
                obj4.f7471e0 = 25.5d;
                obj4.f7472f0 = 0.0d;
                obj4.f7473g0 = 60.0d;
                obj4.f7474h0 = true;
                obj4.f7475i0 = true;
                obj4.f7476j0 = true;
                obj4.f7477k0 = true;
                obj4.f7478l0 = true;
                obj4.f7479m0 = true;
                obj4.f7480n0 = true;
                obj4.f7481o0 = true;
                obj4.f7482p0 = 4;
                obj4.f7483q0 = false;
                obj4.f7484r0 = true;
                obj4.f7491z0 = true;
                obj4.A0 = false;
                obj4.B0 = BuildConfig.FLAVOR;
                obj4.C0 = 1048576L;
                obj4.D0 = 5L;
                obj4.E0 = 60;
                obj4.F0 = false;
                obj4.G0 = false;
                obj4.H0 = false;
                obj4.P = (CameraPosition) parcel.readParcelable(CameraPosition.class.getClassLoader());
                if (parcel.readByte() != 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                obj4.Q = z13;
                if (parcel.readByte() != 0) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                obj4.R = z14;
                obj4.T = parcel.readInt();
                obj4.U = parcel.createIntArray();
                if (parcel.readByte() != 0) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                obj4.S = z15;
                Bitmap bitmap = (Bitmap) parcel.readParcelable(w.class.getClassLoader());
                if (bitmap != null) {
                    obj4.V = new BitmapDrawable(bitmap);
                }
                if (parcel.readByte() != 0) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                obj4.W = z16;
                obj4.X = parcel.readInt();
                obj4.Y = parcel.createIntArray();
                if (parcel.readByte() != 0) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                obj4.f7467a0 = z17;
                obj4.f7468b0 = parcel.readInt();
                obj4.f7469c0 = parcel.createIntArray();
                obj4.Z = parcel.readInt();
                obj4.f7470d0 = parcel.readDouble();
                obj4.f7471e0 = parcel.readDouble();
                obj4.f7472f0 = parcel.readDouble();
                obj4.f7473g0 = parcel.readDouble();
                if (parcel.readByte() != 0) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                obj4.f7474h0 = z18;
                if (parcel.readByte() != 0) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                obj4.f7475i0 = z19;
                if (parcel.readByte() != 0) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                obj4.f7476j0 = z20;
                if (parcel.readByte() != 0) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                obj4.f7477k0 = z21;
                if (parcel.readByte() != 0) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                obj4.f7478l0 = z22;
                if (parcel.readByte() != 0) {
                    z23 = true;
                } else {
                    z23 = false;
                }
                obj4.f7479m0 = z23;
                if (parcel.readByte() != 0) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                obj4.f7480n0 = z24;
                obj4.f7487u0 = parcel.readString();
                if (parcel.readByte() != 0) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                obj4.v0 = z25;
                if (parcel.readByte() != 0) {
                    z26 = true;
                } else {
                    z26 = false;
                }
                obj4.f7488w0 = z26;
                if (parcel.readByte() != 0) {
                    z27 = true;
                } else {
                    z27 = false;
                }
                obj4.f7481o0 = z27;
                obj4.f7482p0 = parcel.readInt();
                if (parcel.readByte() != 0) {
                    z28 = true;
                } else {
                    z28 = false;
                }
                obj4.f7483q0 = z28;
                if (parcel.readByte() != 0) {
                    z29 = true;
                } else {
                    z29 = false;
                }
                obj4.f7484r0 = z29;
                obj4.f7485s0 = parcel.readString();
                obj4.f7486t0 = parcel.createStringArray();
                obj4.f7490y0 = parcel.readFloat();
                obj4.f7489x0 = parcel.readInt();
                if (parcel.readByte() != 0) {
                    z30 = true;
                } else {
                    z30 = false;
                }
                obj4.f7491z0 = z30;
                if (parcel.readByte() != 0) {
                    z31 = true;
                } else {
                    z31 = false;
                }
                obj4.A0 = z31;
                obj4.B0 = parcel.readString();
                obj4.C0 = parcel.readLong();
                obj4.D0 = parcel.readLong();
                obj4.E0 = parcel.readInt();
                if (parcel.readByte() != 0) {
                    z32 = true;
                } else {
                    z32 = false;
                }
                obj4.F0 = z32;
                if (parcel.readByte() != 0) {
                    z33 = true;
                } else {
                    z33 = false;
                }
                obj4.G0 = z33;
                if (parcel.readByte() == 0) {
                    z35 = false;
                }
                obj4.H0 = z35;
                return obj4;
            case 11:
                j.f("in", parcel);
                return new OfflineGeometryRegionDefinition(parcel);
            case 12:
                j.f("in", parcel);
                return new OfflineTilePyramidRegionDefinition(parcel);
            case 13:
                ?? baseSavedState = new View.BaseSavedState(parcel);
                baseSavedState.P = parcel.readInt();
                return baseSavedState;
            case 14:
                return new DefaultStyle(parcel);
            default:
                return new TileServerOptions(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        switch (this.f1389a) {
            case 0:
                return new CameraPosition[i10];
            case BuildConfig.VERSION_CODE /* 1 */:
                return new f.a[i10];
            case Logger.VERBOSE /* 2 */:
                return new h[i10];
            case Logger.DEBUG /* 3 */:
                return new LatLng[i10];
            case Logger.INFO /* 4 */:
                return new LatLngBounds[i10];
            case 5:
                return new LatLngQuad[i10];
            case 6:
                return new fb.b[i10];
            case 7:
                return new ProjectedMeters[i10];
            case 8:
                return new ParcelImpl[i10];
            case j1.d.f4947d /* 9 */:
                return new x[i10];
            case j1.d.f4948f /* 10 */:
                return new w[i10];
            case 11:
                return new OfflineGeometryRegionDefinition[i10];
            case 12:
                return new OfflineTilePyramidRegionDefinition[i10];
            case 13:
                return new g[i10];
            case 14:
                return new DefaultStyle[i10];
            default:
                return new TileServerOptions[i10];
        }
    }
}
