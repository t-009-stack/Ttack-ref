package g9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w {
    public static final w P;
    public static final w Q;
    public static final w R;
    public static final /* synthetic */ w[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, g9.w] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, g9.w] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, g9.w] */
    static {
        ?? r02 = new Enum("START", 0);
        P = r02;
        ?? r12 = new Enum("STOP", 1);
        Q = r12;
        ?? r22 = new Enum("STOP_AND_RESET_REPLAY_CACHE", 2);
        R = r22;
        w[] wVarArr = {r02, r12, r22};
        S = wVarArr;
        f2.e.t(wVarArr);
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) S.clone();
    }
}
