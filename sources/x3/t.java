package x3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t {
    public static final t P;
    public static final t Q;
    public static final t R;
    public static final t S;
    public static final /* synthetic */ t[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, x3.t] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, x3.t] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, x3.t] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, x3.t] */
    static {
        ?? r02 = new Enum("LookaheadMeasurement", 0);
        P = r02;
        ?? r12 = new Enum("LookaheadPlacement", 1);
        Q = r12;
        ?? r22 = new Enum("Measurement", 2);
        R = r22;
        ?? r32 = new Enum("Placement", 3);
        S = r32;
        t[] tVarArr = {r02, r12, r22, r32};
        T = tVarArr;
        f2.e.t(tVarArr);
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) T.clone();
    }
}
