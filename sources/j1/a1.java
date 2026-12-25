package j1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a1 {
    public static final a1 P;
    public static final /* synthetic */ a1[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, j1.a1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, j1.a1] */
    static {
        ?? r02 = new Enum("Horizontal", 0);
        P = r02;
        a1[] a1VarArr = {r02, new Enum("Vertical", 1)};
        Q = a1VarArr;
        f2.e.t(a1VarArr);
    }

    public static a1 valueOf(String str) {
        return (a1) Enum.valueOf(a1.class, str);
    }

    public static a1[] values() {
        return (a1[]) Q.clone();
    }
}
