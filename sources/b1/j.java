package b1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {
    public static final j P;
    public static final j Q;
    public static final /* synthetic */ j[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, b1.j] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, b1.j] */
    static {
        ?? r02 = new Enum("BoundReached", 0);
        P = r02;
        ?? r12 = new Enum("Finished", 1);
        Q = r12;
        j[] jVarArr = {r02, r12};
        R = jVarArr;
        f2.e.t(jVarArr);
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) R.clone();
    }
}
