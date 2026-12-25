package r3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z {
    public static final z P;
    public static final z Q;
    public static final z R;
    public static final /* synthetic */ z[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, r3.z] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, r3.z] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, r3.z] */
    static {
        ?? r02 = new Enum("Unknown", 0);
        P = r02;
        ?? r12 = new Enum("Dispatching", 1);
        Q = r12;
        ?? r22 = new Enum("NotDispatching", 2);
        R = r22;
        z[] zVarArr = {r02, r12, r22};
        S = zVarArr;
        f2.e.t(zVarArr);
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) S.clone();
    }
}
