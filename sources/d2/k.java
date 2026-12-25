package d2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k {
    public static final k P;
    public static final k Q;
    public static final k R;
    public static final k S;
    public static final /* synthetic */ k[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, d2.k] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, d2.k] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, d2.k] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, d2.k] */
    static {
        ?? r02 = new Enum("Up", 0);
        P = r02;
        ?? r12 = new Enum("Drag", 1);
        Q = r12;
        ?? r22 = new Enum("Timeout", 2);
        R = r22;
        ?? r32 = new Enum("Cancel", 3);
        S = r32;
        k[] kVarArr = {r02, r12, r22, r32};
        T = kVarArr;
        f2.e.t(kVarArr);
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) T.clone();
    }
}
