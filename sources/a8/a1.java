package a8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a1 {
    public static final a1 P;
    public static final a1 Q;
    public static final a1 R;
    public static final a1 S;
    public static final a1 T;
    public static final /* synthetic */ a1[] U;
    public static final /* synthetic */ k8.b V;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, a8.a1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, a8.a1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, a8.a1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, a8.a1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, a8.a1] */
    static {
        ?? r02 = new Enum("HELLO", 0);
        P = r02;
        ?? r12 = new Enum("HAVE", 1);
        Q = r12;
        ?? r22 = new Enum("WANT", 2);
        R = r22;
        ?? r32 = new Enum("ENVELOPE", 3);
        S = r32;
        ?? r4 = new Enum("END", 4);
        T = r4;
        a1[] a1VarArr = {r02, r12, r22, r32, r4};
        U = a1VarArr;
        V = f2.e.t(a1VarArr);
    }

    public static a1 valueOf(String str) {
        return (a1) Enum.valueOf(a1.class, str);
    }

    public static a1[] values() {
        return (a1[]) U.clone();
    }
}
