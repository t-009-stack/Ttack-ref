package f0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n2 {
    public static final n2 P;
    public static final n2 Q;
    public static final n2 R;
    public static final n2 S;
    public static final n2 T;
    public static final /* synthetic */ n2[] U;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, f0.n2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, f0.n2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, f0.n2] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, f0.n2] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, f0.n2] */
    static {
        ?? r02 = new Enum("PRIV", 0);
        P = r02;
        ?? r12 = new Enum("YUV", 1);
        Q = r12;
        ?? r22 = new Enum("JPEG", 2);
        R = r22;
        ?? r32 = new Enum("JPEG_R", 3);
        S = r32;
        ?? r4 = new Enum("RAW", 4);
        T = r4;
        n2[] n2VarArr = {r02, r12, r22, r32, r4};
        U = n2VarArr;
        f2.e.t(n2VarArr);
    }

    public static n2 valueOf(String str) {
        return (n2) Enum.valueOf(n2.class, str);
    }

    public static n2[] values() {
        return (n2[]) U.clone();
    }
}
