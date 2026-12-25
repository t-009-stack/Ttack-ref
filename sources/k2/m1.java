package k2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m1 {
    public static final m1 P;
    public static final m1 Q;
    public static final m1 R;
    public static final m1 S;
    public static final m1 T;
    public static final m1 U;
    public static final m1 V;
    public static final /* synthetic */ m1[] W;

    /* JADX WARN: Type inference failed for: r0v0, types: [k2.m1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [k2.m1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [k2.m1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [k2.m1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [k2.m1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [k2.m1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r6v2, types: [k2.m1, java.lang.Enum] */
    static {
        ?? r02 = new Enum("Invalid", 0);
        P = r02;
        ?? r12 = new Enum("Cancelled", 1);
        Q = r12;
        ?? r22 = new Enum("InitialPending", 2);
        R = r22;
        ?? r32 = new Enum("RecomposePending", 3);
        S = r32;
        ?? r4 = new Enum("Recomposing", 4);
        T = r4;
        ?? r52 = new Enum("ApplyPending", 5);
        U = r52;
        ?? r62 = new Enum("Applied", 6);
        V = r62;
        m1[] m1VarArr = {r02, r12, r22, r32, r4, r52, r62};
        W = m1VarArr;
        f2.e.t(m1VarArr);
    }

    public static m1 valueOf(String str) {
        return (m1) Enum.valueOf(m1.class, str);
    }

    public static m1[] values() {
        return (m1[]) W.clone();
    }
}
