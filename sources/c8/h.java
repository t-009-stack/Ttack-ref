package c8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h {
    public static final h P;
    public static final h Q;
    public static final /* synthetic */ h[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [c8.h, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [c8.h, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [c8.h, java.lang.Enum] */
    static {
        ?? r02 = new Enum("SYNCHRONIZED", 0);
        ?? r12 = new Enum("PUBLICATION", 1);
        P = r12;
        ?? r22 = new Enum("NONE", 2);
        Q = r22;
        h[] hVarArr = {r02, r12, r22};
        R = hVarArr;
        f2.e.t(hVarArr);
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) R.clone();
    }
}
