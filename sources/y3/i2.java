package y3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i2 {
    public static final /* synthetic */ i2[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, y3.i2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, y3.i2] */
    static {
        i2[] i2VarArr = {new Enum("Shown", 0), new Enum("Hidden", 1)};
        P = i2VarArr;
        f2.e.t(i2VarArr);
    }

    public static i2 valueOf(String str) {
        return (i2) Enum.valueOf(i2.class, str);
    }

    public static i2[] values() {
        return (i2[]) P.clone();
    }
}
