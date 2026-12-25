package i2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e1 {
    public static final /* synthetic */ e1[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i2.e1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i2.e1] */
    static {
        e1[] e1VarArr = {new Enum("Filled", 0), new Enum("Outlined", 1)};
        P = e1VarArr;
        f2.e.t(e1VarArr);
    }

    public static e1 valueOf(String str) {
        return (e1) Enum.valueOf(e1.class, str);
    }

    public static e1[] values() {
        return (e1[]) P.clone();
    }
}
