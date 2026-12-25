package h2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t5 {
    public static final t5 P;
    public static final t5 Q;
    public static final t5 R;
    public static final /* synthetic */ t5[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, h2.t5] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, h2.t5] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, h2.t5] */
    static {
        ?? r02 = new Enum("Hidden", 0);
        P = r02;
        ?? r12 = new Enum("Expanded", 1);
        Q = r12;
        ?? r22 = new Enum("PartiallyExpanded", 2);
        R = r22;
        t5[] t5VarArr = {r02, r12, r22};
        S = t5VarArr;
        f2.e.t(t5VarArr);
    }

    public static t5 valueOf(String str) {
        return (t5) Enum.valueOf(t5.class, str);
    }

    public static t5[] values() {
        return (t5[]) S.clone();
    }
}
