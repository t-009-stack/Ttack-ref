package f0;

import android.util.Size;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l2 {
    public static final l2 R;
    public static final l2 S;
    public static final l2 T;
    public static final l2 U;
    public static final l2 V;
    public static final l2 W;
    public static final l2 X;
    public static final l2 Y;
    public static final l2 Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final l2 f3238a0;

    /* renamed from: b0, reason: collision with root package name */
    public static final l2 f3239b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final l2 f3240c0;

    /* renamed from: d0, reason: collision with root package name */
    public static final l2 f3241d0;

    /* renamed from: e0, reason: collision with root package name */
    public static final l2 f3242e0;

    /* renamed from: f0, reason: collision with root package name */
    public static final l2 f3243f0;

    /* renamed from: g0, reason: collision with root package name */
    public static final /* synthetic */ l2[] f3244g0;
    public final int P;
    public final Size Q;

    static {
        l2 l2Var = new l2("VGA", 0, 0, new Size(640, 480));
        R = l2Var;
        l2 l2Var2 = new l2("X_VGA", 1, 1, new Size(1024, 768));
        S = l2Var2;
        l2 l2Var3 = new l2("S720P_16_9", 2, 2, new Size(1280, 720));
        T = l2Var3;
        l2 l2Var4 = new l2("PREVIEW", 3, 3, null);
        U = l2Var4;
        l2 l2Var5 = new l2("S1080P_4_3", 4, 4, new Size(1440, 1080));
        V = l2Var5;
        l2 l2Var6 = new l2("S1080P_16_9", 5, 5, new Size(1920, 1080));
        W = l2Var6;
        l2 l2Var7 = new l2("S1440P_4_3", 6, 6, new Size(1920, 1440));
        X = l2Var7;
        l2 l2Var8 = new l2("S1440P_16_9", 7, 7, new Size(2560, 1440));
        Y = l2Var8;
        l2 l2Var9 = new l2("UHD", 8, 8, new Size(3840, 2160));
        Z = l2Var9;
        l2 l2Var10 = new l2("RECORD", 9, 9, null);
        f3238a0 = l2Var10;
        l2 l2Var11 = new l2("MAXIMUM", 10, 10, null);
        f3239b0 = l2Var11;
        l2 l2Var12 = new l2("MAXIMUM_4_3", 11, 11, null);
        f3240c0 = l2Var12;
        l2 l2Var13 = new l2("MAXIMUM_16_9", 12, 12, null);
        f3241d0 = l2Var13;
        l2 l2Var14 = new l2("ULTRA_MAXIMUM", 13, 13, null);
        f3242e0 = l2Var14;
        l2 l2Var15 = new l2("NOT_SUPPORT", 14, 14, null);
        f3243f0 = l2Var15;
        l2[] l2VarArr = {l2Var, l2Var2, l2Var3, l2Var4, l2Var5, l2Var6, l2Var7, l2Var8, l2Var9, l2Var10, l2Var11, l2Var12, l2Var13, l2Var14, l2Var15};
        f3244g0 = l2VarArr;
        f2.e.t(l2VarArr);
    }

    public l2(String str, int i10, int i11, Size size) {
        this.P = i11;
        this.Q = size;
    }

    public static l2 valueOf(String str) {
        return (l2) Enum.valueOf(l2.class, str);
    }

    public static l2[] values() {
        return (l2[]) f3244g0.clone();
    }
}
