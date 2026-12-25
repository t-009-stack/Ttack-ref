package b8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u {
    public static final u P;
    public static final u Q;
    public static final u R;
    public static final /* synthetic */ u[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [b8.u, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [b8.u, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [b8.u, java.lang.Enum] */
    static {
        ?? r02 = new Enum("PLAIN", 0);
        P = r02;
        ?? r12 = new Enum("NOISE", 1);
        Q = r12;
        ?? r22 = new Enum("BOX", 2);
        R = r22;
        u[] uVarArr = {r02, r12, r22};
        S = uVarArr;
        f2.e.t(uVarArr);
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) S.clone();
    }
}
