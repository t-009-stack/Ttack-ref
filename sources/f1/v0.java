package f1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v0 {
    public static final v0 P;
    public static final v0 Q;
    public static final v0 R;
    public static final /* synthetic */ v0[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, f1.v0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, f1.v0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, f1.v0] */
    static {
        ?? r02 = new Enum("Yes", 0);
        P = r02;
        ?? r12 = new Enum("No", 1);
        Q = r12;
        ?? r22 = new Enum("NotInitialized", 2);
        R = r22;
        v0[] v0VarArr = {r02, r12, r22};
        S = v0VarArr;
        f2.e.t(v0VarArr);
    }

    public static v0 valueOf(String str) {
        return (v0) Enum.valueOf(v0.class, str);
    }

    public static v0[] values() {
        return (v0[]) S.clone();
    }
}
