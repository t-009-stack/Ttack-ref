package y4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a0 {
    public static final a0 P;
    public static final a0 Q;
    public static final /* synthetic */ a0[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [y4.a0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [y4.a0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [y4.a0, java.lang.Enum] */
    static {
        ?? r02 = new Enum("Inherit", 0);
        P = r02;
        ?? r12 = new Enum("SecureOn", 1);
        Q = r12;
        a0[] a0VarArr = {r02, r12, new Enum("SecureOff", 2)};
        R = a0VarArr;
        f2.e.t(a0VarArr);
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) R.clone();
    }
}
