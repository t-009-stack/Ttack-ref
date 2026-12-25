package f0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w2 {
    public static final w2 P;
    public static final w2 Q;
    public static final w2 R;
    public static final w2 S;
    public static final w2 T;
    public static final w2 U;
    public static final /* synthetic */ w2[] V;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, f0.w2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, f0.w2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, f0.w2] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, f0.w2] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, f0.w2] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, f0.w2] */
    static {
        ?? r02 = new Enum("IMAGE_CAPTURE", 0);
        P = r02;
        ?? r12 = new Enum("PREVIEW", 1);
        Q = r12;
        ?? r22 = new Enum("IMAGE_ANALYSIS", 2);
        R = r22;
        ?? r32 = new Enum("VIDEO_CAPTURE", 3);
        S = r32;
        ?? r4 = new Enum("STREAM_SHARING", 4);
        T = r4;
        ?? r52 = new Enum("METERING_REPEATING", 5);
        U = r52;
        V = new w2[]{r02, r12, r22, r32, r4, r52};
    }

    public static w2 valueOf(String str) {
        return (w2) Enum.valueOf(w2.class, str);
    }

    public static w2[] values() {
        return (w2[]) V.clone();
    }
}
