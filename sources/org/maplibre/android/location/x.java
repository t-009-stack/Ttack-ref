package org.maplibre.android.location;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x implements Parcelable {
    public Integer A0;
    public float B0;
    public float C0;
    public float D0;
    public float P;
    public int Q;
    public int R;
    public String S;
    public int T;
    public String U;
    public int V;
    public String W;
    public int X;
    public String Y;
    public int Z;

    /* renamed from: a0, reason: collision with root package name */
    public String f7267a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f7268b0;

    /* renamed from: c0, reason: collision with root package name */
    public String f7269c0;

    /* renamed from: d0, reason: collision with root package name */
    public Integer f7270d0;

    /* renamed from: e0, reason: collision with root package name */
    public Integer f7271e0;

    /* renamed from: f0, reason: collision with root package name */
    public Integer f7272f0;

    /* renamed from: g0, reason: collision with root package name */
    public Integer f7273g0;

    /* renamed from: h0, reason: collision with root package name */
    public Integer f7274h0;

    /* renamed from: i0, reason: collision with root package name */
    public float f7275i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f7276j0;

    /* renamed from: k0, reason: collision with root package name */
    public long f7277k0;

    /* renamed from: l0, reason: collision with root package name */
    public int[] f7278l0;

    /* renamed from: m0, reason: collision with root package name */
    public float f7279m0;

    /* renamed from: n0, reason: collision with root package name */
    public float f7280n0;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f7281o0;

    /* renamed from: p0, reason: collision with root package name */
    public float f7282p0;

    /* renamed from: q0, reason: collision with root package name */
    public float f7283q0;

    /* renamed from: r0, reason: collision with root package name */
    public RectF f7284r0;

    /* renamed from: s0, reason: collision with root package name */
    public String f7285s0;

    /* renamed from: t0, reason: collision with root package name */
    public String f7286t0;

    /* renamed from: u0, reason: collision with root package name */
    public boolean f7287u0;
    public float v0;

    /* renamed from: w0, reason: collision with root package name */
    public boolean f7288w0;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f7289x0;

    /* renamed from: y0, reason: collision with root package name */
    public Boolean f7290y0;

    /* renamed from: z0, reason: collision with root package name */
    public Boolean f7291z0;
    public static final int[] E0 = {0, 0, 0, 0};
    public static final Parcelable.Creator<x> CREATOR = new cb.a(9);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x.class != obj.getClass()) {
            return false;
        }
        x xVar = (x) obj;
        String str = xVar.f7286t0;
        Integer num = xVar.A0;
        String str2 = xVar.f7285s0;
        Integer num2 = xVar.f7274h0;
        Integer num3 = xVar.f7273g0;
        Integer num4 = xVar.f7272f0;
        Integer num5 = xVar.f7271e0;
        Integer num6 = xVar.f7270d0;
        String str3 = xVar.f7269c0;
        String str4 = xVar.f7267a0;
        String str5 = xVar.Y;
        String str6 = xVar.W;
        String str7 = xVar.U;
        String str8 = xVar.S;
        RectF rectF = xVar.f7284r0;
        if (Float.compare(xVar.P, this.P) != 0 || this.Q != xVar.Q || this.R != xVar.R || this.T != xVar.T || this.V != xVar.V || this.X != xVar.X || this.Z != xVar.Z || this.f7268b0 != xVar.f7268b0 || Float.compare(xVar.f7275i0, this.f7275i0) != 0 || this.f7276j0 != xVar.f7276j0 || this.f7277k0 != xVar.f7277k0 || Float.compare(xVar.f7279m0, this.f7279m0) != 0 || Float.compare(xVar.f7280n0, this.f7280n0) != 0 || this.f7281o0 != xVar.f7281o0 || Float.compare(xVar.f7282p0, this.f7282p0) != 0 || Float.compare(xVar.f7283q0, this.f7283q0) != 0 || Float.compare(xVar.v0, this.v0) != 0) {
            return false;
        }
        RectF rectF2 = this.f7284r0;
        if (rectF2 == null ? rectF != null : !rectF2.equals(rectF)) {
            return false;
        }
        if (this.f7288w0 != xVar.f7288w0 || this.f7289x0 != xVar.f7289x0) {
            return false;
        }
        String str9 = this.S;
        if (str9 == null ? str8 != null : !str9.equals(str8)) {
            return false;
        }
        String str10 = this.U;
        if (str10 == null ? str7 != null : !str10.equals(str7)) {
            return false;
        }
        String str11 = this.W;
        if (str11 == null ? str6 != null : !str11.equals(str6)) {
            return false;
        }
        String str12 = this.Y;
        if (str12 == null ? str5 != null : !str12.equals(str5)) {
            return false;
        }
        String str13 = this.f7267a0;
        if (str13 == null ? str4 != null : !str13.equals(str4)) {
            return false;
        }
        String str14 = this.f7269c0;
        if (str14 == null ? str3 != null : !str14.equals(str3)) {
            return false;
        }
        Integer num7 = this.f7270d0;
        if (num7 == null ? num6 != null : !num7.equals(num6)) {
            return false;
        }
        Integer num8 = this.f7271e0;
        if (num8 == null ? num5 != null : !num8.equals(num5)) {
            return false;
        }
        Integer num9 = this.f7272f0;
        if (num9 == null ? num4 != null : !num9.equals(num4)) {
            return false;
        }
        Integer num10 = this.f7273g0;
        if (num10 == null ? num3 != null : !num10.equals(num3)) {
            return false;
        }
        Integer num11 = this.f7274h0;
        if (num11 == null ? num2 != null : !num11.equals(num2)) {
            return false;
        }
        if (!Arrays.equals(this.f7278l0, xVar.f7278l0)) {
            return false;
        }
        String str15 = this.f7285s0;
        if (str15 == null ? str2 != null : !str15.equals(str2)) {
            return false;
        }
        if (this.f7287u0 != xVar.f7287u0 || this.f7290y0 != xVar.f7290y0 || this.f7291z0 != xVar.f7291z0) {
            return false;
        }
        Integer num12 = this.A0;
        if (num12 == null ? num != null : !num12.equals(num)) {
            return false;
        }
        if (Float.compare(xVar.B0, this.B0) != 0 || Float.compare(xVar.C0, this.C0) != 0 || Float.compare(xVar.D0, this.D0) != 0) {
            return false;
        }
        String str16 = this.f7286t0;
        if (str16 != null) {
            return str16.equals(str);
        }
        if (str == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        float f10 = this.P;
        int i34 = 0;
        if (f10 != 0.0f) {
            i10 = Float.floatToIntBits(f10);
        } else {
            i10 = 0;
        }
        int i35 = ((((i10 * 31) + this.Q) * 31) + this.R) * 31;
        String str = this.S;
        if (str != null) {
            i11 = str.hashCode();
        } else {
            i11 = 0;
        }
        int i36 = (((i35 + i11) * 31) + this.T) * 31;
        String str2 = this.U;
        if (str2 != null) {
            i12 = str2.hashCode();
        } else {
            i12 = 0;
        }
        int i37 = (((i36 + i12) * 31) + this.V) * 31;
        String str3 = this.W;
        if (str3 != null) {
            i13 = str3.hashCode();
        } else {
            i13 = 0;
        }
        int i38 = (((i37 + i13) * 31) + this.X) * 31;
        String str4 = this.Y;
        if (str4 != null) {
            i14 = str4.hashCode();
        } else {
            i14 = 0;
        }
        int i39 = (((i38 + i14) * 31) + this.Z) * 31;
        String str5 = this.f7267a0;
        if (str5 != null) {
            i15 = str5.hashCode();
        } else {
            i15 = 0;
        }
        int i40 = (((i39 + i15) * 31) + this.f7268b0) * 31;
        String str6 = this.f7269c0;
        if (str6 != null) {
            i16 = str6.hashCode();
        } else {
            i16 = 0;
        }
        int i41 = (i40 + i16) * 31;
        Integer num = this.f7270d0;
        if (num != null) {
            i17 = num.hashCode();
        } else {
            i17 = 0;
        }
        int i42 = (i41 + i17) * 31;
        Integer num2 = this.f7271e0;
        if (num2 != null) {
            i18 = num2.hashCode();
        } else {
            i18 = 0;
        }
        int i43 = (i42 + i18) * 31;
        Integer num3 = this.f7272f0;
        if (num3 != null) {
            i19 = num3.hashCode();
        } else {
            i19 = 0;
        }
        int i44 = (i43 + i19) * 31;
        Integer num4 = this.f7273g0;
        if (num4 != null) {
            i20 = num4.hashCode();
        } else {
            i20 = 0;
        }
        int i45 = (i44 + i20) * 31;
        Integer num5 = this.f7274h0;
        if (num5 != null) {
            i21 = num5.hashCode();
        } else {
            i21 = 0;
        }
        int i46 = (i45 + i21) * 31;
        float f11 = this.f7275i0;
        if (f11 != 0.0f) {
            i22 = Float.floatToIntBits(f11);
        } else {
            i22 = 0;
        }
        int i47 = (((i46 + i22) * 31) + (this.f7276j0 ? 1 : 0)) * 31;
        long j7 = this.f7277k0;
        int hashCode = (Arrays.hashCode(this.f7278l0) + ((i47 + ((int) (j7 ^ (j7 >>> 32)))) * 31)) * 31;
        float f12 = this.f7279m0;
        if (f12 != 0.0f) {
            i23 = Float.floatToIntBits(f12);
        } else {
            i23 = 0;
        }
        int i48 = (hashCode + i23) * 31;
        float f13 = this.f7280n0;
        if (f13 != 0.0f) {
            i24 = Float.floatToIntBits(f13);
        } else {
            i24 = 0;
        }
        int i49 = (((i48 + i24) * 31) + (this.f7281o0 ? 1 : 0)) * 31;
        float f14 = this.f7282p0;
        if (f14 != 0.0f) {
            i25 = Float.floatToIntBits(f14);
        } else {
            i25 = 0;
        }
        int i50 = (i49 + i25) * 31;
        float f15 = this.f7283q0;
        if (f15 != 0.0f) {
            i26 = Float.floatToIntBits(f15);
        } else {
            i26 = 0;
        }
        int i51 = (i50 + i26) * 31;
        RectF rectF = this.f7284r0;
        if (rectF != null) {
            i27 = rectF.hashCode();
        } else {
            i27 = 0;
        }
        int i52 = (i51 + i27) * 31;
        String str7 = this.f7285s0;
        if (str7 != null) {
            i28 = str7.hashCode();
        } else {
            i28 = 0;
        }
        int i53 = (i52 + i28) * 31;
        String str8 = this.f7286t0;
        if (str8 != null) {
            i29 = str8.hashCode();
        } else {
            i29 = 0;
        }
        int i54 = (((i53 + i29) * 31) + (this.f7287u0 ? 1 : 0)) * 31;
        float f16 = this.v0;
        if (f16 != 0.0f) {
            i30 = Float.floatToIntBits(f16);
        } else {
            i30 = 0;
        }
        int i55 = ((this.f7291z0.booleanValue() ? 1 : 0) + (((this.f7290y0.booleanValue() ? 1 : 0) + ((((((i54 + i30) * 31) + (this.f7288w0 ? 1 : 0)) * 31) + (this.f7289x0 ? 1 : 0)) * 31)) * 31)) * 31;
        Integer num6 = this.A0;
        if (num6 != null) {
            i31 = num6.hashCode();
        } else {
            i31 = 0;
        }
        int i56 = (i55 + i31) * 31;
        float f17 = this.B0;
        if (f17 != 0.0f) {
            i32 = Float.floatToIntBits(f17);
        } else {
            i32 = 0;
        }
        int i57 = (i56 + i32) * 31;
        float f18 = this.C0;
        if (f18 != 0.0f) {
            i33 = Float.floatToIntBits(f18);
        } else {
            i33 = 0;
        }
        int i58 = (i57 + i33) * 31;
        float f19 = this.D0;
        if (f19 != 0.0f) {
            i34 = Float.floatToIntBits(f19);
        }
        return i58 + i34;
    }

    public final String toString() {
        return "LocationComponentOptions{accuracyAlpha=" + this.P + ", accuracyColor=" + this.Q + ", backgroundDrawableStale=" + this.R + ", backgroundStaleName=" + this.S + ", foregroundDrawableStale=" + this.T + ", foregroundStaleName=" + this.U + ", gpsDrawable=" + this.V + ", gpsName=" + this.W + ", foregroundDrawable=" + this.X + ", foregroundName=" + this.Y + ", backgroundDrawable=" + this.Z + ", backgroundName=" + this.f7267a0 + ", bearingDrawable=" + this.f7268b0 + ", bearingName=" + this.f7269c0 + ", bearingTintColor=" + this.f7270d0 + ", foregroundTintColor=" + this.f7271e0 + ", backgroundTintColor=" + this.f7272f0 + ", foregroundStaleTintColor=" + this.f7273g0 + ", backgroundStaleTintColor=" + this.f7274h0 + ", elevation=" + this.f7275i0 + ", enableStaleState=" + this.f7276j0 + ", staleStateTimeout=" + this.f7277k0 + ", padding=" + Arrays.toString(this.f7278l0) + ", maxZoomIconScale=" + this.f7279m0 + ", minZoomIconScale=" + this.f7280n0 + ", trackingGesturesManagement=" + this.f7281o0 + ", trackingInitialMoveThreshold=" + this.f7282p0 + ", trackingMultiFingerMoveThreshold=" + this.f7283q0 + ", trackingMultiFingerProtectedMoveArea=" + this.f7284r0 + ", layerAbove=" + this.f7285s0 + "layerBelow=" + this.f7286t0 + "bearingOnTop=" + this.f7287u0 + "trackingAnimationDurationMultiplier=" + this.v0 + "pulseEnabled=" + this.f7290y0 + "pulseFadeEnabled=" + this.f7291z0 + "pulseColor=" + this.A0 + "pulseSingleDuration=" + this.B0 + "pulseMaxRadius=" + this.C0 + "pulseAlpha=" + this.D0 + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.P);
        parcel.writeInt(this.Q);
        parcel.writeInt(this.R);
        parcel.writeString(this.S);
        parcel.writeInt(this.T);
        parcel.writeString(this.U);
        parcel.writeInt(this.V);
        parcel.writeString(this.W);
        parcel.writeInt(this.X);
        parcel.writeString(this.Y);
        parcel.writeInt(this.Z);
        parcel.writeString(this.f7267a0);
        parcel.writeInt(this.f7268b0);
        parcel.writeString(this.f7269c0);
        parcel.writeValue(this.f7270d0);
        parcel.writeValue(this.f7271e0);
        parcel.writeValue(this.f7272f0);
        parcel.writeValue(this.f7273g0);
        parcel.writeValue(this.f7274h0);
        parcel.writeFloat(this.f7275i0);
        parcel.writeByte(this.f7276j0 ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f7277k0);
        parcel.writeIntArray(this.f7278l0);
        parcel.writeFloat(this.f7279m0);
        parcel.writeFloat(this.f7280n0);
        parcel.writeByte(this.f7281o0 ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.f7282p0);
        parcel.writeFloat(this.f7283q0);
        parcel.writeParcelable(this.f7284r0, i10);
        parcel.writeString(this.f7285s0);
        parcel.writeString(this.f7286t0);
        parcel.writeByte(this.f7287u0 ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.v0);
        parcel.writeByte(this.f7288w0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f7289x0 ? (byte) 1 : (byte) 0);
        parcel.writeValue(this.f7290y0);
        parcel.writeValue(this.f7291z0);
        parcel.writeValue(this.A0);
        parcel.writeFloat(this.B0);
        parcel.writeFloat(this.C0);
        parcel.writeFloat(this.D0);
    }
}
