package a7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e {
    public static final e P;
    public static final e Q;
    public static final e R;
    public static final e S;
    public static final e T;
    public static final e U;
    public static final e V;
    public static final /* synthetic */ e[] W;

    /* JADX WARN: Type inference failed for: r0v15, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r0v17, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r10v1, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r11v1, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r12v1, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r13v1, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r14v1, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r15v1, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v0, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v3, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v5, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v1, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v1, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v1, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v1, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r6v1, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r7v1, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r8v1, types: [a7.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r9v1, types: [a7.e, java.lang.Enum] */
    static {
        ?? r12 = new Enum("ERROR_CORRECTION", 0);
        P = r12;
        ?? r22 = new Enum("CHARACTER_SET", 1);
        Q = r22;
        ?? r32 = new Enum("DATA_MATRIX_SHAPE", 2);
        ?? r4 = new Enum("DATA_MATRIX_COMPACT", 3);
        ?? r52 = new Enum("MIN_SIZE", 4);
        ?? r62 = new Enum("MAX_SIZE", 5);
        ?? r72 = new Enum("MARGIN", 6);
        R = r72;
        ?? r82 = new Enum("PDF417_COMPACT", 7);
        ?? r92 = new Enum("PDF417_COMPACTION", 8);
        ?? r10 = new Enum("PDF417_DIMENSIONS", 9);
        ?? r11 = new Enum("PDF417_AUTO_ECI", 10);
        ?? r122 = new Enum("AZTEC_LAYERS", 11);
        ?? r13 = new Enum("QR_VERSION", 12);
        S = r13;
        ?? r14 = new Enum("QR_MASK_PATTERN", 13);
        T = r14;
        ?? r15 = new Enum("QR_COMPACT", 14);
        U = r15;
        ?? r02 = new Enum("GS1_FORMAT", 15);
        V = r02;
        W = new e[]{r12, r22, r32, r4, r52, r62, r72, r82, r92, r10, r11, r122, r13, r14, r15, r02, new Enum("FORCE_CODE_SET", 16), new Enum("FORCE_C40", 17), new Enum("CODE128_COMPACT", 18)};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) W.clone();
    }
}
