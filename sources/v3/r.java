package v3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r {
    public static final r P;
    public static final r Q;
    public static final /* synthetic */ r[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, v3.r] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, v3.r] */
    static {
        ?? r02 = new Enum("Width", 0);
        P = r02;
        ?? r12 = new Enum("Height", 1);
        Q = r12;
        r[] rVarArr = {r02, r12};
        R = rVarArr;
        f2.e.t(rVarArr);
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) R.clone();
    }
}
