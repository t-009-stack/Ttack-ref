package org.maplibre.android.maps;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.maplibre.android.camera.CameraPosition;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w implements Parcelable {
    public static final Parcelable.Creator<w> CREATOR = new cb.a(10);
    public boolean A0;
    public String B0;
    public long C0;
    public long D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public CameraPosition P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public int T;
    public int[] U;
    public Drawable V;
    public boolean W;
    public int X;
    public int[] Y;
    public int Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f7467a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f7468b0;

    /* renamed from: c0, reason: collision with root package name */
    public int[] f7469c0;

    /* renamed from: d0, reason: collision with root package name */
    public double f7470d0;

    /* renamed from: e0, reason: collision with root package name */
    public double f7471e0;

    /* renamed from: f0, reason: collision with root package name */
    public double f7472f0;

    /* renamed from: g0, reason: collision with root package name */
    public double f7473g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f7474h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f7475i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f7476j0;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f7477k0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f7478l0;

    /* renamed from: m0, reason: collision with root package name */
    public boolean f7479m0;

    /* renamed from: n0, reason: collision with root package name */
    public boolean f7480n0;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f7481o0;

    /* renamed from: p0, reason: collision with root package name */
    public int f7482p0;

    /* renamed from: q0, reason: collision with root package name */
    public boolean f7483q0;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f7484r0;

    /* renamed from: s0, reason: collision with root package name */
    public String f7485s0;

    /* renamed from: t0, reason: collision with root package name */
    public String[] f7486t0;

    /* renamed from: u0, reason: collision with root package name */
    public String f7487u0;
    public boolean v0;

    /* renamed from: w0, reason: collision with root package name */
    public boolean f7488w0;

    /* renamed from: x0, reason: collision with root package name */
    public int f7489x0;

    /* renamed from: y0, reason: collision with root package name */
    public float f7490y0;

    /* renamed from: z0, reason: collision with root package name */
    public boolean f7491z0;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w.class == obj.getClass()) {
            w wVar = (w) obj;
            if (this.Q != wVar.Q || this.R != wVar.R || this.S != wVar.S) {
                return false;
            }
            Drawable drawable = this.V;
            if (drawable == null ? wVar.V != null : !drawable.equals(wVar.V)) {
                return false;
            }
            if (this.T != wVar.T || this.W != wVar.W || this.X != wVar.X || this.Z != wVar.Z || this.f7467a0 != wVar.f7467a0 || this.f7468b0 != wVar.f7468b0 || Double.compare(wVar.f7470d0, this.f7470d0) != 0 || Double.compare(wVar.f7471e0, this.f7471e0) != 0 || Double.compare(wVar.f7472f0, this.f7472f0) != 0 || Double.compare(wVar.f7473g0, this.f7473g0) != 0 || this.f7474h0 != wVar.f7474h0 || this.f7475i0 != wVar.f7475i0 || this.f7476j0 != wVar.f7476j0 || this.f7477k0 != wVar.f7477k0 || this.f7478l0 != wVar.f7478l0 || this.f7479m0 != wVar.f7479m0 || this.f7480n0 != wVar.f7480n0) {
                return false;
            }
            CameraPosition cameraPosition = this.P;
            if (cameraPosition == null ? wVar.P != null : !cameraPosition.equals(wVar.P)) {
                return false;
            }
            if (!Arrays.equals(this.U, wVar.U) || !Arrays.equals(this.Y, wVar.Y) || !Arrays.equals(this.f7469c0, wVar.f7469c0)) {
                return false;
            }
            String str = this.f7487u0;
            if (str == null ? wVar.f7487u0 != null : !str.equals(wVar.f7487u0)) {
                return false;
            }
            if (this.f7481o0 != wVar.f7481o0 || this.f7482p0 != wVar.f7482p0 || this.f7483q0 != wVar.f7483q0 || this.f7484r0 != wVar.f7484r0 || !this.f7485s0.equals(wVar.f7485s0) || !Arrays.equals(this.f7486t0, wVar.f7486t0) || this.f7490y0 != wVar.f7490y0 || this.f7491z0 != wVar.f7491z0 || this.A0 != wVar.A0) {
                return false;
            }
            this.B0.equals(wVar.B0);
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        CameraPosition cameraPosition = this.P;
        int i14 = 0;
        if (cameraPosition != null) {
            i10 = cameraPosition.hashCode();
        } else {
            i10 = 0;
        }
        int i15 = ((((((((i10 * 31) + (this.Q ? 1 : 0)) * 31) + (this.R ? 1 : 0)) * 31) + (this.S ? 1 : 0)) * 31) + this.T) * 31;
        Drawable drawable = this.V;
        if (drawable != null) {
            i11 = drawable.hashCode();
        } else {
            i11 = 0;
        }
        int hashCode = Arrays.hashCode(this.f7469c0) + ((((((((Arrays.hashCode(this.Y) + ((((((Arrays.hashCode(this.U) + ((i15 + i11) * 31)) * 31) + (this.W ? 1 : 0)) * 31) + this.X) * 31)) * 31) + this.Z) * 31) + (this.f7467a0 ? 1 : 0)) * 31) + this.f7468b0) * 31);
        long doubleToLongBits = Double.doubleToLongBits(this.f7470d0);
        int i16 = (hashCode * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
        long doubleToLongBits2 = Double.doubleToLongBits(this.f7471e0);
        int i17 = (i16 * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
        long doubleToLongBits3 = Double.doubleToLongBits(this.f7472f0);
        int i18 = (i17 * 31) + ((int) (doubleToLongBits3 ^ (doubleToLongBits3 >>> 32)));
        long doubleToLongBits4 = Double.doubleToLongBits(this.f7473g0);
        int i19 = ((((((((((((((((i18 * 31) + ((int) (doubleToLongBits4 ^ (doubleToLongBits4 >>> 32)))) * 31) + (this.f7474h0 ? 1 : 0)) * 31) + (this.f7475i0 ? 1 : 0)) * 31) + (this.f7476j0 ? 1 : 0)) * 31) + (this.f7477k0 ? 1 : 0)) * 31) + (this.f7478l0 ? 1 : 0)) * 31) + (this.f7479m0 ? 1 : 0)) * 31) + (this.f7480n0 ? 1 : 0)) * 31;
        String str = this.f7487u0;
        if (str != null) {
            i12 = str.hashCode();
        } else {
            i12 = 0;
        }
        int i20 = (((((((((((((i19 + i12) * 31) + (this.v0 ? 1 : 0)) * 31) + (this.f7488w0 ? 1 : 0)) * 31) + (this.f7481o0 ? 1 : 0)) * 31) + this.f7482p0) * 31) + (this.f7483q0 ? 1 : 0)) * 31) + (this.f7484r0 ? 1 : 0)) * 31;
        String str2 = this.f7485s0;
        if (str2 != null) {
            i13 = str2.hashCode();
        } else {
            i13 = 0;
        }
        int hashCode2 = (((((((((i20 + i13) * 31) + Arrays.hashCode(this.f7486t0)) * 31) + ((int) this.f7490y0)) * 31) + (this.f7491z0 ? 1 : 0)) * 31) + (this.A0 ? 1 : 0)) * 31;
        String str3 = this.B0;
        if (str3 != null) {
            i14 = str3.hashCode();
        }
        return ((((((((((hashCode2 + i14) * 31) + ((int) this.C0)) * 31) + ((int) this.D0)) * 31) + this.E0) * 31) + (this.F0 ? 1 : 0)) * 31) + (this.G0 ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Bitmap bitmap;
        parcel.writeParcelable(this.P, i10);
        parcel.writeByte(this.Q ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.R ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.T);
        parcel.writeIntArray(this.U);
        parcel.writeByte(this.S ? (byte) 1 : (byte) 0);
        Drawable drawable = this.V;
        if (drawable != null) {
            bitmap = f2.b.g(drawable);
        } else {
            bitmap = null;
        }
        parcel.writeParcelable(bitmap, i10);
        parcel.writeByte(this.W ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.X);
        parcel.writeIntArray(this.Y);
        parcel.writeByte(this.f7467a0 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f7468b0);
        parcel.writeIntArray(this.f7469c0);
        parcel.writeInt(this.Z);
        parcel.writeDouble(this.f7470d0);
        parcel.writeDouble(this.f7471e0);
        parcel.writeDouble(this.f7472f0);
        parcel.writeDouble(this.f7473g0);
        parcel.writeByte(this.f7474h0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f7475i0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f7476j0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f7477k0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f7478l0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f7479m0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f7480n0 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f7487u0);
        parcel.writeByte(this.v0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f7488w0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f7481o0 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f7482p0);
        parcel.writeByte(this.f7483q0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f7484r0 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f7485s0);
        parcel.writeStringArray(this.f7486t0);
        parcel.writeFloat(this.f7490y0);
        parcel.writeInt(this.f7489x0);
        parcel.writeByte(this.f7491z0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A0 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.B0);
        parcel.writeLong(this.C0);
        parcel.writeLong(this.D0);
        parcel.writeInt(this.E0);
        parcel.writeByte(this.F0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.G0 ? (byte) 1 : (byte) 0);
    }
}
