package org.maplibre.android.location;

import android.graphics.RectF;
import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w {
    public Float A;
    public Float B;
    public RectF C;
    public String D;
    public String E;
    public boolean F;
    public Float G;
    public Boolean H;
    public Boolean I;
    public Boolean J;
    public Boolean K;
    public int L;
    public float M;
    public float N;
    public float O;

    /* renamed from: a, reason: collision with root package name */
    public Float f7242a;

    /* renamed from: b, reason: collision with root package name */
    public Integer f7243b;

    /* renamed from: c, reason: collision with root package name */
    public Integer f7244c;

    /* renamed from: d, reason: collision with root package name */
    public String f7245d;
    public Integer e;

    /* renamed from: f, reason: collision with root package name */
    public String f7246f;

    /* renamed from: g, reason: collision with root package name */
    public Integer f7247g;

    /* renamed from: h, reason: collision with root package name */
    public String f7248h;

    /* renamed from: i, reason: collision with root package name */
    public Integer f7249i;

    /* renamed from: j, reason: collision with root package name */
    public String f7250j;

    /* renamed from: k, reason: collision with root package name */
    public Integer f7251k;

    /* renamed from: l, reason: collision with root package name */
    public String f7252l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f7253m;

    /* renamed from: n, reason: collision with root package name */
    public String f7254n;

    /* renamed from: o, reason: collision with root package name */
    public Integer f7255o;

    /* renamed from: p, reason: collision with root package name */
    public Integer f7256p;

    /* renamed from: q, reason: collision with root package name */
    public Integer f7257q;

    /* renamed from: r, reason: collision with root package name */
    public Integer f7258r;

    /* renamed from: s, reason: collision with root package name */
    public Integer f7259s;

    /* renamed from: t, reason: collision with root package name */
    public Float f7260t;

    /* renamed from: u, reason: collision with root package name */
    public Boolean f7261u;

    /* renamed from: v, reason: collision with root package name */
    public Long f7262v;

    /* renamed from: w, reason: collision with root package name */
    public int[] f7263w;

    /* renamed from: x, reason: collision with root package name */
    public Float f7264x;

    /* renamed from: y, reason: collision with root package name */
    public Float f7265y;

    /* renamed from: z, reason: collision with root package name */
    public Boolean f7266z;

    /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object, org.maplibre.android.location.x] */
    public final x a() {
        String str;
        String str2;
        if (this.f7242a == null) {
            str = " accuracyAlpha";
        } else {
            str = BuildConfig.FLAVOR;
        }
        if (this.f7243b == null) {
            str = str.concat(" accuracyColor");
        }
        if (this.f7244c == null) {
            str = e2.a.i(str, " backgroundDrawableStale");
        }
        if (this.e == null) {
            str = e2.a.i(str, " foregroundDrawableStale");
        }
        if (this.f7247g == null) {
            str = e2.a.i(str, " gpsDrawable");
        }
        if (this.f7249i == null) {
            str = e2.a.i(str, " foregroundDrawable");
        }
        if (this.f7251k == null) {
            str = e2.a.i(str, " backgroundDrawable");
        }
        if (this.f7253m == null) {
            str = e2.a.i(str, " bearingDrawable");
        }
        if (this.f7260t == null) {
            str = e2.a.i(str, " elevation");
        }
        if (this.f7261u == null) {
            str = e2.a.i(str, " enableStaleState");
        }
        if (this.f7262v == null) {
            str = e2.a.i(str, " staleStateTimeout");
        }
        if (this.f7263w == null) {
            str = e2.a.i(str, " padding");
        }
        if (this.f7264x == null) {
            str = e2.a.i(str, " maxZoomIconScale");
        }
        if (this.f7265y == null) {
            str = e2.a.i(str, " minZoomIconScale");
        }
        if (this.f7266z == null) {
            str = e2.a.i(str, " trackingGesturesManagement");
        }
        if (this.A == null) {
            str = e2.a.i(str, " trackingInitialMoveThreshold");
        }
        if (this.B == null) {
            str = e2.a.i(str, " trackingMultiFingerMoveThreshold");
        }
        if (this.G == null) {
            str = e2.a.i(str, " trackingAnimationDurationMultiplier");
        }
        if (str.isEmpty()) {
            float floatValue = this.f7242a.floatValue();
            int intValue = this.f7243b.intValue();
            int intValue2 = this.f7244c.intValue();
            String str3 = this.f7245d;
            int intValue3 = this.e.intValue();
            String str4 = this.f7246f;
            int intValue4 = this.f7247g.intValue();
            String str5 = this.f7248h;
            int intValue5 = this.f7249i.intValue();
            String str6 = this.f7250j;
            int intValue6 = this.f7251k.intValue();
            String str7 = this.f7252l;
            int intValue7 = this.f7253m.intValue();
            String str8 = this.f7254n;
            Integer num = this.f7255o;
            Integer num2 = this.f7256p;
            Integer num3 = this.f7257q;
            Integer num4 = this.f7258r;
            Integer num5 = this.f7259s;
            float floatValue2 = this.f7260t.floatValue();
            boolean booleanValue = this.f7261u.booleanValue();
            long longValue = this.f7262v.longValue();
            int[] iArr = this.f7263w;
            float floatValue3 = this.f7264x.floatValue();
            float floatValue4 = this.f7265y.floatValue();
            boolean booleanValue2 = this.f7266z.booleanValue();
            float floatValue5 = this.A.floatValue();
            float floatValue6 = this.B.floatValue();
            RectF rectF = this.C;
            String str9 = this.D;
            String str10 = this.E;
            boolean z3 = this.F;
            float floatValue7 = this.G.floatValue();
            boolean booleanValue3 = this.H.booleanValue();
            boolean booleanValue4 = this.I.booleanValue();
            Boolean bool = this.J;
            Boolean bool2 = this.K;
            Integer valueOf = Integer.valueOf(this.L);
            float f10 = this.M;
            float f11 = this.N;
            float f12 = this.O;
            ?? obj = new Object();
            obj.P = floatValue;
            obj.Q = intValue;
            obj.R = intValue2;
            obj.S = str3;
            obj.T = intValue3;
            obj.U = str4;
            obj.V = intValue4;
            obj.W = str5;
            obj.X = intValue5;
            obj.Y = str6;
            obj.Z = intValue6;
            obj.f7267a0 = str7;
            obj.f7268b0 = intValue7;
            obj.f7269c0 = str8;
            obj.f7270d0 = num;
            obj.f7271e0 = num2;
            obj.f7272f0 = num3;
            obj.f7273g0 = num4;
            obj.f7274h0 = num5;
            obj.f7275i0 = floatValue2;
            obj.f7276j0 = booleanValue;
            obj.f7277k0 = longValue;
            if (iArr != null) {
                obj.f7278l0 = iArr;
                obj.f7279m0 = floatValue3;
                obj.f7280n0 = floatValue4;
                obj.f7281o0 = booleanValue2;
                obj.f7282p0 = floatValue5;
                obj.f7283q0 = floatValue6;
                obj.f7284r0 = rectF;
                obj.f7285s0 = str9;
                obj.f7286t0 = str10;
                obj.f7287u0 = z3;
                obj.v0 = floatValue7;
                obj.f7288w0 = booleanValue3;
                obj.f7289x0 = booleanValue4;
                obj.f7290y0 = bool;
                obj.f7291z0 = bool2;
                obj.A0 = valueOf;
                obj.B0 = f10;
                obj.C0 = f11;
                obj.D0 = f12;
                if (floatValue >= 0.0f && floatValue <= 1.0f) {
                    if (floatValue2 >= 0.0f) {
                        if (str9 != null && str10 != null) {
                            throw new IllegalArgumentException("You cannot set both layerAbove and layerBelow options. Choose one or the other.");
                        }
                        if (bool == null) {
                            if (bool2 != null) {
                                str2 = " pulseFadeEnabled";
                            } else {
                                str2 = BuildConfig.FLAVOR;
                            }
                            String concat = str2.concat(" pulseColor");
                            if (f10 > 0.0f) {
                                concat = e2.a.i(concat, " pulseSingleDuration");
                            }
                            if (f11 > 0.0f) {
                                concat = e2.a.i(concat, " pulseMaxRadius");
                            }
                            if (f12 >= 0.0f && f12 <= 1.0f) {
                                concat = e2.a.i(concat, " pulseAlpha");
                            }
                            if (!concat.isEmpty()) {
                                throw new IllegalStateException(e2.a.t("You've set up the following pulsing circle options but have not enabled the pulsing circle via the LocationComponentOptions builder:", concat, ". Enable the pulsing circle if you're going to set pulsing options."));
                            }
                        }
                        return obj;
                    }
                    throw new IllegalArgumentException("Invalid shadow size " + floatValue2 + ". Must be >= 0");
                }
                throw new IllegalArgumentException("Accuracy alpha value must be between 0.0 and 1.0.");
            }
            throw new NullPointerException("Null padding");
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }
}
