package x3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d0 {
    public static final d0 P;
    public static final d0 Q;
    public static final d0 R;
    public static final /* synthetic */ d0[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, x3.d0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, x3.d0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, x3.d0] */
    static {
        ?? r02 = new Enum("InMeasureBlock", 0);
        P = r02;
        ?? r12 = new Enum("InLayoutBlock", 1);
        Q = r12;
        ?? r22 = new Enum("NotUsed", 2);
        R = r22;
        d0[] d0VarArr = {r02, r12, r22};
        S = d0VarArr;
        f2.e.t(d0VarArr);
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) S.clone();
    }
}
