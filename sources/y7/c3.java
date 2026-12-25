package y7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c3 {
    public static final b3 Companion;
    public static final Object P;
    public static final c3 Q;
    public static final c3 R;
    public static final /* synthetic */ c3[] S;
    public static final /* synthetic */ k8.b T;

    /* JADX WARN: Type inference failed for: r0v0, types: [y7.c3, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r0v3, types: [y7.b3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [y7.c3, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [y7.c3, java.lang.Enum] */
    static {
        ?? r02 = new Enum("walk", 0);
        Q = r02;
        ?? r12 = new Enum("bike", 1);
        ?? r22 = new Enum("drive", 2);
        R = r22;
        c3[] c3VarArr = {r02, r12, r22};
        S = c3VarArr;
        T = f2.e.t(c3VarArr);
        Companion = new Object();
        P = z.c.H(c8.h.P, new s1.i1(12));
    }

    public static c3 valueOf(String str) {
        return (c3) Enum.valueOf(c3.class, str);
    }

    public static c3[] values() {
        return (c3[]) S.clone();
    }
}
