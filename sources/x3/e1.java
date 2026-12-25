package x3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e1 {
    public static final e1 P;
    public static final e1 Q;
    public static final /* synthetic */ e1[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, x3.e1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, x3.e1] */
    static {
        ?? r02 = new Enum("Min", 0);
        P = r02;
        ?? r12 = new Enum("Max", 1);
        Q = r12;
        e1[] e1VarArr = {r02, r12};
        R = e1VarArr;
        f2.e.t(e1VarArr);
    }

    public static e1 valueOf(String str) {
        return (e1) Enum.valueOf(e1.class, str);
    }

    public static e1[] values() {
        return (e1[]) R.clone();
    }
}
