package k2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q0 {
    public static final q0 P;
    public static final q0 Q;
    public static final q0 R;
    public static final q0 S;
    public static final /* synthetic */ q0[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, k2.q0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, k2.q0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, k2.q0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, k2.q0] */
    static {
        ?? r02 = new Enum("IGNORED", 0);
        P = r02;
        ?? r12 = new Enum("SCHEDULED", 1);
        Q = r12;
        ?? r22 = new Enum("DEFERRED", 2);
        R = r22;
        ?? r32 = new Enum("IMMINENT", 3);
        S = r32;
        q0[] q0VarArr = {r02, r12, r22, r32};
        T = q0VarArr;
        f2.e.t(q0VarArr);
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) T.clone();
    }
}
