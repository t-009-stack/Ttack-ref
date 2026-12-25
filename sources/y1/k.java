package y1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k {
    public static final k P;
    public static final k Q;
    public static final k R;
    public static final /* synthetic */ k[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [y1.k, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [y1.k, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [y1.k, java.lang.Enum] */
    static {
        ?? r02 = new Enum("Uninitialized", 0);
        P = r02;
        ?? r12 = new Enum("Detached", 1);
        Q = r12;
        ?? r22 = new Enum("Attached", 2);
        R = r22;
        k[] kVarArr = {r02, r12, r22};
        S = kVarArr;
        f2.e.t(kVarArr);
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) S.clone();
    }
}
