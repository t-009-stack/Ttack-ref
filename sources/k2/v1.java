package k2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v1 {
    public static final v1 P;
    public static final v1 Q;
    public static final v1 R;
    public static final v1 S;
    public static final v1 T;
    public static final v1 U;
    public static final /* synthetic */ v1[] V;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, k2.v1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, k2.v1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, k2.v1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, k2.v1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, k2.v1] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, k2.v1] */
    static {
        ?? r02 = new Enum("ShutDown", 0);
        P = r02;
        ?? r12 = new Enum("ShuttingDown", 1);
        Q = r12;
        ?? r22 = new Enum("Inactive", 2);
        R = r22;
        ?? r32 = new Enum("InactivePendingWork", 3);
        S = r32;
        ?? r4 = new Enum("Idle", 4);
        T = r4;
        ?? r52 = new Enum("PendingWork", 5);
        U = r52;
        v1[] v1VarArr = {r02, r12, r22, r32, r4, r52};
        V = v1VarArr;
        f2.e.t(v1VarArr);
    }

    public static v1 valueOf(String str) {
        return (v1) Enum.valueOf(v1.class, str);
    }

    public static v1[] values() {
        return (v1[]) V.clone();
    }
}
