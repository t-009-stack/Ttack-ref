package a1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s0 {
    public static final s0 P;
    public static final s0 Q;
    public static final s0 R;
    public static final /* synthetic */ s0[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, a1.s0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, a1.s0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, a1.s0] */
    static {
        ?? r02 = new Enum("PreEnter", 0);
        P = r02;
        ?? r12 = new Enum("Visible", 1);
        Q = r12;
        ?? r22 = new Enum("PostExit", 2);
        R = r22;
        s0[] s0VarArr = {r02, r12, r22};
        S = s0VarArr;
        f2.e.t(s0VarArr);
    }

    public static s0 valueOf(String str) {
        return (s0) Enum.valueOf(s0.class, str);
    }

    public static s0[] values() {
        return (s0[]) S.clone();
    }
}
