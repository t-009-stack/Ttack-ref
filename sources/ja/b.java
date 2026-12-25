package ja;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {
    public static final b P;
    public static final /* synthetic */ b[] Q;

    /* JADX INFO: Fake field, exist only in values array */
    b EF0;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, ja.b] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, ja.b] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, ja.b] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, ja.b] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, ja.b] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, ja.b] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, ja.b] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, ja.b] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Enum, ja.b] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Enum, ja.b] */
    static {
        ?? r02 = new Enum("AGREEMENT", 0);
        ?? r12 = new Enum("ENCRYPTION", 1);
        ?? r22 = new Enum("DECRYPTION", 2);
        ?? r32 = new Enum("KEYGEN", 3);
        ?? r4 = new Enum("SIGNING", 4);
        ?? r52 = new Enum("VERIFYING", 5);
        ?? r62 = new Enum("AUTHENTICATION", 6);
        ?? r72 = new Enum("VERIFICATION", 7);
        ?? r82 = new Enum("PRF", 8);
        ?? r92 = new Enum("ANY", 9);
        P = r92;
        Q = new b[]{r02, r12, r22, r32, r4, r52, r62, r72, r82, r92};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) Q.clone();
    }
}
