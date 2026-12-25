package y7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a2 {
    public static final a2 P;
    public static final a2 Q;
    public static final /* synthetic */ a2[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [y7.a2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [y7.a2, java.lang.Enum] */
    static {
        ?? r02 = new Enum("MAJOR", 0);
        P = r02;
        ?? r12 = new Enum("FULL", 1);
        Q = r12;
        a2[] a2VarArr = {r02, r12};
        R = a2VarArr;
        f2.e.t(a2VarArr);
    }

    public static a2 valueOf(String str) {
        return (a2) Enum.valueOf(a2.class, str);
    }

    public static a2[] values() {
        return (a2[]) R.clone();
    }
}
