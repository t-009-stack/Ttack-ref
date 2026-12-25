package x3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 {
    public static final b0 P;
    public static final b0 Q;
    public static final b0 R;
    public static final b0 S;
    public static final b0 T;
    public static final /* synthetic */ b0[] U;

    /* JADX WARN: Type inference failed for: r0v0, types: [x3.b0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [x3.b0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [x3.b0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [x3.b0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [x3.b0, java.lang.Enum] */
    static {
        ?? r02 = new Enum("Measuring", 0);
        P = r02;
        ?? r12 = new Enum("LookaheadMeasuring", 1);
        Q = r12;
        ?? r22 = new Enum("LayingOut", 2);
        R = r22;
        ?? r32 = new Enum("LookaheadLayingOut", 3);
        S = r32;
        ?? r4 = new Enum("Idle", 4);
        T = r4;
        b0[] b0VarArr = {r02, r12, r22, r32, r4};
        U = b0VarArr;
        f2.e.t(b0VarArr);
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) U.clone();
    }
}
