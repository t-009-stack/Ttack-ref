package x3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p0 {
    public static final p0 P;
    public static final p0 Q;
    public static final p0 R;
    public static final /* synthetic */ p0[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [x3.p0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [x3.p0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [x3.p0, java.lang.Enum] */
    static {
        ?? r02 = new Enum("IsPlacedInLookahead", 0);
        P = r02;
        ?? r12 = new Enum("IsPlacedInApproach", 1);
        Q = r12;
        ?? r22 = new Enum("IsNotPlaced", 2);
        R = r22;
        p0[] p0VarArr = {r02, r12, r22};
        S = p0VarArr;
        f2.e.t(p0VarArr);
    }

    public static p0 valueOf(String str) {
        return (p0) Enum.valueOf(p0.class, str);
    }

    public static p0[] values() {
        return (p0[]) S.clone();
    }
}
