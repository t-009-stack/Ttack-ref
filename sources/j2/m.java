package j2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m {
    public static final m P;
    public static final m Q;
    public static final m R;
    public static final m S;
    public static final m T;
    public static final /* synthetic */ m[] U;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, j2.m] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, j2.m] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, j2.m] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, j2.m] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, j2.m] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, j2.m] */
    static {
        ?? r02 = new Enum("DefaultSpatial", 0);
        P = r02;
        ?? r12 = new Enum("FastSpatial", 1);
        Q = r12;
        ?? r22 = new Enum("SlowSpatial", 2);
        ?? r32 = new Enum("DefaultEffects", 3);
        R = r32;
        ?? r4 = new Enum("FastEffects", 4);
        S = r4;
        ?? r52 = new Enum("SlowEffects", 5);
        T = r52;
        m[] mVarArr = {r02, r12, r22, r32, r4, r52};
        U = mVarArr;
        f2.e.t(mVarArr);
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) U.clone();
    }
}
