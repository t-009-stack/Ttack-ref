package s1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 {
    public static final e0 P;
    public static final e0 Q;
    public static final e0 R;
    public static final /* synthetic */ e0[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [s1.e0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [s1.e0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [s1.e0, java.lang.Enum] */
    static {
        ?? r02 = new Enum("Cursor", 0);
        P = r02;
        ?? r12 = new Enum("SelectionStart", 1);
        Q = r12;
        ?? r22 = new Enum("SelectionEnd", 2);
        R = r22;
        e0[] e0VarArr = {r02, r12, r22};
        S = e0VarArr;
        f2.e.t(e0VarArr);
    }

    public static e0 valueOf(String str) {
        return (e0) Enum.valueOf(e0.class, str);
    }

    public static e0[] values() {
        return (e0[]) S.clone();
    }
}
