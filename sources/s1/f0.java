package s1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 {
    public static final f0 P;
    public static final f0 Q;
    public static final f0 R;
    public static final /* synthetic */ f0[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [s1.f0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [s1.f0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [s1.f0, java.lang.Enum] */
    static {
        ?? r02 = new Enum("None", 0);
        P = r02;
        ?? r12 = new Enum("Selection", 1);
        Q = r12;
        ?? r22 = new Enum("Cursor", 2);
        R = r22;
        f0[] f0VarArr = {r02, r12, r22};
        S = f0VarArr;
        f2.e.t(f0VarArr);
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) S.clone();
    }
}
