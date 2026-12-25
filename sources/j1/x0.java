package j1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x0 {
    public static final x0 P;
    public static final x0 Q;
    public static final /* synthetic */ x0[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [j1.x0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [j1.x0, java.lang.Enum] */
    static {
        ?? r02 = new Enum("Min", 0);
        P = r02;
        ?? r12 = new Enum("Max", 1);
        Q = r12;
        x0[] x0VarArr = {r02, r12};
        R = x0VarArr;
        f2.e.t(x0VarArr);
    }

    public static x0 valueOf(String str) {
        return (x0) Enum.valueOf(x0.class, str);
    }

    public static x0[] values() {
        return (x0[]) R.clone();
    }
}
