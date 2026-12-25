package f0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r {
    public static final r P;
    public static final r Q;
    public static final r R;
    public static final r S;
    public static final r T;
    public static final r U;
    public static final r V;
    public static final /* synthetic */ r[] W;

    /* JADX WARN: Type inference failed for: r0v0, types: [f0.r, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [f0.r, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [f0.r, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [f0.r, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [f0.r, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [f0.r, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r6v2, types: [f0.r, java.lang.Enum] */
    static {
        ?? r02 = new Enum("UNKNOWN", 0);
        P = r02;
        ?? r12 = new Enum("INACTIVE", 1);
        Q = r12;
        ?? r22 = new Enum("SCANNING", 2);
        R = r22;
        ?? r32 = new Enum("PASSIVE_FOCUSED", 3);
        S = r32;
        ?? r4 = new Enum("PASSIVE_NOT_FOCUSED", 4);
        T = r4;
        ?? r52 = new Enum("LOCKED_FOCUSED", 5);
        U = r52;
        ?? r62 = new Enum("LOCKED_NOT_FOCUSED", 6);
        V = r62;
        W = new r[]{r02, r12, r22, r32, r4, r52, r62};
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) W.clone();
    }
}
