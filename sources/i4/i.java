package i4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {
    public static final i P;
    public static final i Q;
    public static final i R;
    public static final i S;
    public static final i T;
    public static final i U;
    public static final i V;
    public static final /* synthetic */ i[] W;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i4.i] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i4.i] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i4.i] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, i4.i] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, i4.i] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, i4.i] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, i4.i] */
    static {
        ?? r02 = new Enum("Paragraph", 0);
        P = r02;
        ?? r12 = new Enum("Span", 1);
        Q = r12;
        ?? r22 = new Enum("VerbatimTts", 2);
        R = r22;
        ?? r32 = new Enum("Url", 3);
        S = r32;
        ?? r4 = new Enum("Link", 4);
        T = r4;
        ?? r52 = new Enum("Clickable", 5);
        U = r52;
        ?? r62 = new Enum("String", 6);
        V = r62;
        i[] iVarArr = {r02, r12, r22, r32, r4, r52, r62};
        W = iVarArr;
        f2.e.t(iVarArr);
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) W.clone();
    }
}
