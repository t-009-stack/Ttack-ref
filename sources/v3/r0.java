package v3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r0 {
    public static final r0 P;
    public static final r0 Q;
    public static final /* synthetic */ r0[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, v3.r0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, v3.r0] */
    static {
        ?? r02 = new Enum("Width", 0);
        P = r02;
        ?? r12 = new Enum("Height", 1);
        Q = r12;
        r0[] r0VarArr = {r02, r12};
        R = r0VarArr;
        f2.e.t(r0VarArr);
    }

    public static r0 valueOf(String str) {
        return (r0) Enum.valueOf(r0.class, str);
    }

    public static r0[] values() {
        return (r0[]) R.clone();
    }
}
