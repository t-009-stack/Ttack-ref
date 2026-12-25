package i2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i0 {
    public static final i0 P;
    public static final i0 Q;
    public static final i0 R;
    public static final /* synthetic */ i0[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [i2.i0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [i2.i0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [i2.i0, java.lang.Enum] */
    static {
        ?? r02 = new Enum("Focused", 0);
        P = r02;
        ?? r12 = new Enum("UnfocusedEmpty", 1);
        Q = r12;
        ?? r22 = new Enum("UnfocusedNotEmpty", 2);
        R = r22;
        i0[] i0VarArr = {r02, r12, r22};
        S = i0VarArr;
        f2.e.t(i0VarArr);
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) S.clone();
    }
}
