package k9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {
    public static final b P;
    public static final b Q;
    public static final b R;
    public static final b S;
    public static final b T;
    public static final /* synthetic */ b[] U;

    /* JADX WARN: Type inference failed for: r0v0, types: [k9.b, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [k9.b, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [k9.b, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [k9.b, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [k9.b, java.lang.Enum] */
    static {
        ?? r02 = new Enum("CPU_ACQUIRED", 0);
        P = r02;
        ?? r12 = new Enum("BLOCKING", 1);
        Q = r12;
        ?? r22 = new Enum("PARKING", 2);
        R = r22;
        ?? r32 = new Enum("DORMANT", 3);
        S = r32;
        ?? r4 = new Enum("TERMINATED", 4);
        T = r4;
        b[] bVarArr = {r02, r12, r22, r32, r4};
        U = bVarArr;
        f2.e.t(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) U.clone();
    }
}
