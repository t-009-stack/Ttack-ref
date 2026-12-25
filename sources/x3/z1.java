package x3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z1 {
    public static final z1 P;
    public static final z1 Q;
    public static final z1 R;
    public static final /* synthetic */ z1[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, x3.z1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, x3.z1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, x3.z1] */
    static {
        ?? r02 = new Enum("ContinueTraversal", 0);
        P = r02;
        ?? r12 = new Enum("SkipSubtreeAndContinueTraversal", 1);
        Q = r12;
        ?? r22 = new Enum("CancelTraversal", 2);
        R = r22;
        z1[] z1VarArr = {r02, r12, r22};
        S = z1VarArr;
        f2.e.t(z1VarArr);
    }

    public static z1 valueOf(String str) {
        return (z1) Enum.valueOf(z1.class, str);
    }

    public static z1[] values() {
        return (z1[]) S.clone();
    }
}
