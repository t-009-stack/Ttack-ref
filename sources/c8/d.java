package c8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {
    public static final d P;
    public static final /* synthetic */ d[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, c8.d] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, c8.d] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, c8.d] */
    static {
        ?? r02 = new Enum("WARNING", 0);
        P = r02;
        d[] dVarArr = {r02, new Enum("ERROR", 1), new Enum("HIDDEN", 2)};
        Q = dVarArr;
        f2.e.t(dVarArr);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) Q.clone();
    }
}
