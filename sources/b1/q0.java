package b1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q0 {
    public static final q0 P;
    public static final /* synthetic */ q0[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [b1.q0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [b1.q0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [b1.q0, java.lang.Enum] */
    static {
        ?? r02 = new Enum("Default", 0);
        P = r02;
        q0[] q0VarArr = {r02, new Enum("UserInput", 1), new Enum("PreventUserInput", 2)};
        Q = q0VarArr;
        f2.e.t(q0VarArr);
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) Q.clone();
    }
}
