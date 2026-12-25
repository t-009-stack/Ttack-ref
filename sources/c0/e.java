package c0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e {
    public static final e P;
    public static final e Q;
    public static final /* synthetic */ e[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, c0.e] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, c0.e] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, c0.e] */
    static {
        ?? r02 = new Enum("OFF", 0);
        P = r02;
        ?? r12 = new Enum("ON", 1);
        ?? r22 = new Enum("PREVIEW", 2);
        Q = r22;
        e[] eVarArr = {r02, r12, r22};
        R = eVarArr;
        f2.e.t(eVarArr);
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) R.clone();
    }
}
