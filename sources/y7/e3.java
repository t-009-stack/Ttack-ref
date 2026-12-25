package y7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e3 {
    public static final e3 P;
    public static final e3 Q;
    public static final e3 R;
    public static final e3 S;
    public static final e3 T;
    public static final e3 U;
    public static final e3 V;
    public static final e3 W;
    public static final e3 X;
    public static final e3 Y;
    public static final /* synthetic */ e3[] Z;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, y7.e3] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, y7.e3] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, y7.e3] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, y7.e3] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, y7.e3] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, y7.e3] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, y7.e3] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, y7.e3] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Enum, y7.e3] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Enum, y7.e3] */
    static {
        ?? r02 = new Enum("straight", 0);
        P = r02;
        ?? r12 = new Enum("left", 1);
        Q = r12;
        ?? r22 = new Enum("right", 2);
        R = r22;
        ?? r32 = new Enum("slightLeft", 3);
        S = r32;
        ?? r4 = new Enum("slightRight", 4);
        T = r4;
        ?? r52 = new Enum("uTurn", 5);
        U = r52;
        ?? r62 = new Enum("stairs", 6);
        V = r62;
        ?? r72 = new Enum("roundaboutClockwise", 7);
        W = r72;
        ?? r82 = new Enum("roundaboutCounterclockwise", 8);
        X = r82;
        ?? r92 = new Enum("arrive", 9);
        Y = r92;
        e3[] e3VarArr = {r02, r12, r22, r32, r4, r52, r62, r72, r82, r92};
        Z = e3VarArr;
        f2.e.t(e3VarArr);
    }

    public static e3 valueOf(String str) {
        return (e3) Enum.valueOf(e3.class, str);
    }

    public static e3[] values() {
        return (e3[]) Z.clone();
    }
}
