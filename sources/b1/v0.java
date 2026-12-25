package b1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v0 {
    public static final v0 P;
    public static final /* synthetic */ v0[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, b1.v0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, b1.v0] */
    static {
        ?? r02 = new Enum("Restart", 0);
        P = r02;
        v0[] v0VarArr = {r02, new Enum("Reverse", 1)};
        Q = v0VarArr;
        f2.e.t(v0VarArr);
    }

    public static v0 valueOf(String str) {
        return (v0) Enum.valueOf(v0.class, str);
    }

    public static v0[] values() {
        return (v0[]) Q.clone();
    }
}
