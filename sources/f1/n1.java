package f1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n1 {
    public static final n1 P;
    public static final n1 Q;
    public static final /* synthetic */ n1[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [f1.n1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [f1.n1, java.lang.Enum] */
    static {
        ?? r02 = new Enum("Vertical", 0);
        P = r02;
        ?? r12 = new Enum("Horizontal", 1);
        Q = r12;
        n1[] n1VarArr = {r02, r12};
        R = n1VarArr;
        f2.e.t(n1VarArr);
    }

    public static n1 valueOf(String str) {
        return (n1) Enum.valueOf(n1.class, str);
    }

    public static n1[] values() {
        return (n1[]) R.clone();
    }
}
