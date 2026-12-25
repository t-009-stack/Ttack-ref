package a9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m {
    public static final /* synthetic */ m[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, a9.m] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, a9.m] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, a9.m] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, a9.m] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, a9.m] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, a9.m] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, a9.m] */
    static {
        m[] mVarArr = {new Enum("IGNORE_CASE", 0), new Enum("MULTILINE", 1), new Enum("LITERAL", 2), new Enum("UNIX_LINES", 3), new Enum("COMMENTS", 4), new Enum("DOT_MATCHES_ALL", 5), new Enum("CANON_EQ", 6)};
        P = mVarArr;
        f2.e.t(mVarArr);
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) P.clone();
    }
}
