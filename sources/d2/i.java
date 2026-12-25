package d2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {
    public static final i P;
    public static final i Q;
    public static final i R;
    public static final /* synthetic */ i[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, d2.i] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, d2.i] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, d2.i] */
    static {
        ?? r02 = new Enum("CROSSED", 0);
        P = r02;
        ?? r12 = new Enum("NOT_CROSSED", 1);
        Q = r12;
        ?? r22 = new Enum("COLLAPSED", 2);
        R = r22;
        i[] iVarArr = {r02, r12, r22};
        S = iVarArr;
        f2.e.t(iVarArr);
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) S.clone();
    }
}
