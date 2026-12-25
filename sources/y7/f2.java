package y7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f2 {
    public static final f2 P;
    public static final f2 Q;
    public static final f2 R;
    public static final /* synthetic */ f2[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, y7.f2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, y7.f2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, y7.f2] */
    static {
        ?? r02 = new Enum("READ_WRITE", 0);
        P = r02;
        ?? r12 = new Enum("READ_ONLY", 1);
        Q = r12;
        ?? r22 = new Enum("IMMUTABLE", 2);
        R = r22;
        f2[] f2VarArr = {r02, r12, r22};
        S = f2VarArr;
        f2.e.t(f2VarArr);
    }

    public static f2 valueOf(String str) {
        return (f2) Enum.valueOf(f2.class, str);
    }

    public static f2[] values() {
        return (f2[]) S.clone();
    }
}
