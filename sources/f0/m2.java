package f0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m2 {
    public static final m2 P;
    public static final m2 Q;
    public static final /* synthetic */ m2[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, f0.m2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, f0.m2] */
    static {
        ?? r02 = new Enum("FEATURE_COMBINATION_TABLE", 0);
        P = r02;
        ?? r12 = new Enum("CAPTURE_SESSION_TABLES", 1);
        Q = r12;
        m2[] m2VarArr = {r02, r12};
        R = m2VarArr;
        f2.e.t(m2VarArr);
    }

    public static m2 valueOf(String str) {
        return (m2) Enum.valueOf(m2.class, str);
    }

    public static m2[] values() {
        return (m2[]) R.clone();
    }
}
