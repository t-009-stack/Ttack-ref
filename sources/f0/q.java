package f0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q {
    public static final q P;
    public static final q Q;
    public static final q R;
    public static final q S;
    public static final q T;
    public static final q U;
    public static final /* synthetic */ q[] V;

    /* JADX WARN: Type inference failed for: r0v0, types: [f0.q, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [f0.q, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [f0.q, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [f0.q, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [f0.q, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [f0.q, java.lang.Enum] */
    static {
        ?? r02 = new Enum("UNKNOWN", 0);
        P = r02;
        ?? r12 = new Enum("INACTIVE", 1);
        Q = r12;
        ?? r22 = new Enum("SEARCHING", 2);
        R = r22;
        ?? r32 = new Enum("FLASH_REQUIRED", 3);
        S = r32;
        ?? r4 = new Enum("CONVERGED", 4);
        T = r4;
        ?? r52 = new Enum("LOCKED", 5);
        U = r52;
        V = new q[]{r02, r12, r22, r32, r4, r52};
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) V.clone();
    }
}
