package f0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s0 {
    public static final s0 P;
    public static final s0 Q;
    public static final s0 R;
    public static final s0 S;
    public static final /* synthetic */ s0[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [f0.s0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [f0.s0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [f0.s0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [f0.s0, java.lang.Enum] */
    static {
        ?? r02 = new Enum("ALWAYS_OVERRIDE", 0);
        P = r02;
        ?? r12 = new Enum("HIGH_PRIORITY_REQUIRED", 1);
        Q = r12;
        ?? r22 = new Enum("REQUIRED", 2);
        R = r22;
        ?? r32 = new Enum("OPTIONAL", 3);
        S = r32;
        T = new s0[]{r02, r12, r22, r32};
    }

    public static s0 valueOf(String str) {
        return (s0) Enum.valueOf(s0.class, str);
    }

    public static s0[] values() {
        return (s0[]) T.clone();
    }
}
