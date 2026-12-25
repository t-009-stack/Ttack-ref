package a7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o {
    public static final o P;
    public static final o Q;
    public static final o R;
    public static final o S;
    public static final o T;
    public static final o U;
    public static final o V;
    public static final o W;
    public static final o X;
    public static final o Y;
    public static final o Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final o f153a0;

    /* renamed from: b0, reason: collision with root package name */
    public static final o f154b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ o[] f155c0;

    /* JADX INFO: Fake field, exist only in values array */
    o EF0;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, a7.o] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Enum, a7.o] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Enum, a7.o] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Enum, a7.o] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Enum, a7.o] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, a7.o] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, a7.o] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, a7.o] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, a7.o] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, a7.o] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, a7.o] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, a7.o] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Enum, a7.o] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Enum, a7.o] */
    static {
        ?? r02 = new Enum("OTHER", 0);
        ?? r12 = new Enum("ORIENTATION", 1);
        P = r12;
        ?? r22 = new Enum("BYTE_SEGMENTS", 2);
        Q = r22;
        ?? r32 = new Enum("ERROR_CORRECTION_LEVEL", 3);
        R = r32;
        ?? r4 = new Enum("ERRORS_CORRECTED", 4);
        S = r4;
        ?? r52 = new Enum("ERASURES_CORRECTED", 5);
        T = r52;
        ?? r62 = new Enum("ISSUE_NUMBER", 6);
        U = r62;
        ?? r72 = new Enum("SUGGESTED_PRICE", 7);
        V = r72;
        ?? r82 = new Enum("POSSIBLE_COUNTRY", 8);
        W = r82;
        ?? r92 = new Enum("UPC_EAN_EXTENSION", 9);
        X = r92;
        ?? r10 = new Enum("PDF417_EXTRA_METADATA", 10);
        Y = r10;
        ?? r11 = new Enum("STRUCTURED_APPEND_SEQUENCE", 11);
        Z = r11;
        ?? r122 = new Enum("STRUCTURED_APPEND_PARITY", 12);
        f153a0 = r122;
        ?? r13 = new Enum("SYMBOLOGY_IDENTIFIER", 13);
        f154b0 = r13;
        f155c0 = new o[]{r02, r12, r22, r32, r4, r52, r62, r72, r82, r92, r10, r11, r122, r13};
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f155c0.clone();
    }
}
