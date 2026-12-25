package u4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m {
    public static final m P;
    public static final m Q;
    public static final /* synthetic */ m[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, u4.m] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, u4.m] */
    static {
        ?? r02 = new Enum("Ltr", 0);
        P = r02;
        ?? r12 = new Enum("Rtl", 1);
        Q = r12;
        m[] mVarArr = {r02, r12};
        R = mVarArr;
        f2.e.t(mVarArr);
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) R.clone();
    }
}
