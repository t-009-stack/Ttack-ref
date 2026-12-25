package h2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h3 {
    public static final h3 P;
    public static final h3 Q;
    public static final /* synthetic */ h3[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, h2.h3] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, h2.h3] */
    static {
        ?? r02 = new Enum("Selector", 0);
        P = r02;
        ?? r12 = new Enum("InnerCircle", 1);
        Q = r12;
        h3[] h3VarArr = {r02, r12};
        R = h3VarArr;
        f2.e.t(h3VarArr);
    }

    public static h3 valueOf(String str) {
        return (h3) Enum.valueOf(h3.class, str);
    }

    public static h3[] values() {
        return (h3[]) R.clone();
    }
}
