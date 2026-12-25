package y7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n {
    public static final n P;
    public static final n Q;
    public static final n R;
    public static final /* synthetic */ n[] S;
    public static final /* synthetic */ k8.b T;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, y7.n] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, y7.n] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, y7.n] */
    static {
        ?? r02 = new Enum("PLACE", 0);
        P = r02;
        ?? r12 = new Enum("STREET", 1);
        Q = r12;
        ?? r22 = new Enum("POI", 2);
        R = r22;
        n[] nVarArr = {r02, r12, r22};
        S = nVarArr;
        T = f2.e.t(nVarArr);
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) S.clone();
    }
}
