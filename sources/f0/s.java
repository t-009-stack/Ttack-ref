package f0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s {
    public static final s P;
    public static final s Q;
    public static final s R;
    public static final s S;
    public static final s T;
    public static final /* synthetic */ s[] U;

    /* JADX WARN: Type inference failed for: r0v0, types: [f0.s, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [f0.s, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [f0.s, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [f0.s, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [f0.s, java.lang.Enum] */
    static {
        ?? r02 = new Enum("UNKNOWN", 0);
        P = r02;
        ?? r12 = new Enum("INACTIVE", 1);
        Q = r12;
        ?? r22 = new Enum("METERING", 2);
        R = r22;
        ?? r32 = new Enum("CONVERGED", 3);
        S = r32;
        ?? r4 = new Enum("LOCKED", 4);
        T = r4;
        U = new s[]{r02, r12, r22, r32, r4};
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) U.clone();
    }
}
