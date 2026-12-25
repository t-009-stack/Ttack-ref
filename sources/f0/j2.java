package f0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j2 {
    public static final j2 Q;
    public static final j2 R;
    public static final j2 S;
    public static final j2 T;
    public static final j2 U;
    public static final /* synthetic */ j2[] V;
    public final long P;

    static {
        j2 j2Var = new j2("DEFAULT", 0, 0);
        Q = j2Var;
        j2 j2Var2 = new j2("PREVIEW", 1, 1);
        R = j2Var2;
        j2 j2Var3 = new j2("VIDEO_RECORD", 2, 3);
        S = j2Var3;
        j2 j2Var4 = new j2("STILL_CAPTURE", 3, 2);
        T = j2Var4;
        j2 j2Var5 = new j2("VIDEO_CALL", 4, 5);
        j2 j2Var6 = new j2("PREVIEW_VIDEO_STILL", 5, 4);
        U = j2Var6;
        j2[] j2VarArr = {j2Var, j2Var2, j2Var3, j2Var4, j2Var5, j2Var6, new j2("CROPPED_RAW", 6, 6)};
        V = j2VarArr;
        f2.e.t(j2VarArr);
    }

    public j2(String str, int i10, int i11) {
        this.P = i11;
    }

    public static j2 valueOf(String str) {
        return (j2) Enum.valueOf(j2.class, str);
    }

    public static j2[] values() {
        return (j2[]) V.clone();
    }
}
