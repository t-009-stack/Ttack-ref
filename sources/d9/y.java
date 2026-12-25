package d9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y {
    public static final y P;
    public static final y Q;
    public static final y R;
    public static final y S;
    public static final /* synthetic */ y[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, d9.y] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, d9.y] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, d9.y] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, d9.y] */
    static {
        ?? r02 = new Enum("DEFAULT", 0);
        P = r02;
        ?? r12 = new Enum("LAZY", 1);
        Q = r12;
        ?? r22 = new Enum("ATOMIC", 2);
        R = r22;
        ?? r32 = new Enum("UNDISPATCHED", 3);
        S = r32;
        y[] yVarArr = {r02, r12, r22, r32};
        T = yVarArr;
        f2.e.t(yVarArr);
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) T.clone();
    }
}
