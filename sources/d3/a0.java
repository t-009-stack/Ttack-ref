package d3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a0 implements z {
    public static final a0 P;
    public static final a0 Q;
    public static final a0 R;
    public static final /* synthetic */ a0[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, d3.a0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, d3.a0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, d3.a0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, d3.a0] */
    static {
        ?? r02 = new Enum("Active", 0);
        P = r02;
        ?? r12 = new Enum("ActiveParent", 1);
        Q = r12;
        ?? r22 = new Enum("Captured", 2);
        ?? r32 = new Enum("Inactive", 3);
        R = r32;
        a0[] a0VarArr = {r02, r12, r22, r32};
        S = a0VarArr;
        f2.e.t(a0VarArr);
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) S.clone();
    }

    public final boolean a() {
        int ordinal = ordinal();
        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
            return true;
        }
        if (ordinal == 3) {
            return false;
        }
        throw new RuntimeException();
    }

    public final boolean b() {
        int ordinal = ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        throw new RuntimeException();
                    }
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }
}
