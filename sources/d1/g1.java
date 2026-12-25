package d1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g1 {
    public static final g1 P;
    public static final g1 Q;
    public static final g1 R;
    public static final /* synthetic */ g1[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [d1.g1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [d1.g1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [d1.g1, java.lang.Enum] */
    static {
        ?? r02 = new Enum("Default", 0);
        P = r02;
        ?? r12 = new Enum("UserInput", 1);
        Q = r12;
        ?? r22 = new Enum("PreventUserInput", 2);
        R = r22;
        g1[] g1VarArr = {r02, r12, r22};
        S = g1VarArr;
        f2.e.t(g1VarArr);
    }

    public static g1 valueOf(String str) {
        return (g1) Enum.valueOf(g1.class, str);
    }

    public static g1[] values() {
        return (g1[]) S.clone();
    }
}
