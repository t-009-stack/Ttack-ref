package a7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {
    public static final d P;
    public static final d Q;
    public static final d R;
    public static final d S;
    public static final d T;
    public static final d U;
    public static final d V;
    public static final d W;
    public static final d X;
    public static final d Y;
    public static final d Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ d[] f140a0;

    /* JADX INFO: Fake field, exist only in values array */
    d EF0;

    /* JADX WARN: Type inference failed for: r0v0, types: [a7.d, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r10v2, types: [a7.d, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r11v2, types: [a7.d, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [a7.d, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [a7.d, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [a7.d, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [a7.d, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [a7.d, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r6v2, types: [a7.d, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r7v2, types: [a7.d, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r8v2, types: [a7.d, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r9v2, types: [a7.d, java.lang.Enum] */
    static {
        ?? r02 = new Enum("OTHER", 0);
        ?? r12 = new Enum("PURE_BARCODE", 1);
        P = r12;
        ?? r22 = new Enum("POSSIBLE_FORMATS", 2);
        Q = r22;
        ?? r32 = new Enum("TRY_HARDER", 3);
        R = r32;
        ?? r4 = new Enum("CHARACTER_SET", 4);
        S = r4;
        ?? r52 = new Enum("ALLOWED_LENGTHS", 5);
        T = r52;
        ?? r62 = new Enum("ASSUME_CODE_39_CHECK_DIGIT", 6);
        U = r62;
        ?? r72 = new Enum("ASSUME_GS1", 7);
        V = r72;
        ?? r82 = new Enum("RETURN_CODABAR_START_END", 8);
        W = r82;
        ?? r92 = new Enum("NEED_RESULT_POINT_CALLBACK", 9);
        X = r92;
        ?? r10 = new Enum("ALLOWED_EAN_EXTENSIONS", 10);
        Y = r10;
        ?? r11 = new Enum("ALSO_INVERTED", 11);
        Z = r11;
        f140a0 = new d[]{r02, r12, r22, r32, r4, r52, r62, r72, r82, r92, r10, r11};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f140a0.clone();
    }
}
