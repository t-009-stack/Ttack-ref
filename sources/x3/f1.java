package x3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f1 {
    public static final f1 P;
    public static final f1 Q;
    public static final /* synthetic */ f1[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, x3.f1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, x3.f1] */
    static {
        ?? r02 = new Enum("Width", 0);
        P = r02;
        ?? r12 = new Enum("Height", 1);
        Q = r12;
        f1[] f1VarArr = {r02, r12};
        R = f1VarArr;
        f2.e.t(f1VarArr);
    }

    public static f1 valueOf(String str) {
        return (f1) Enum.valueOf(f1.class, str);
    }

    public static f1[] values() {
        return (f1[]) R.clone();
    }
}
