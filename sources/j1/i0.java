package j1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i0 {
    public static final i0 P;
    public static final /* synthetic */ i0[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [j1.i0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [j1.i0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [j1.i0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [j1.i0, java.lang.Enum] */
    static {
        ?? r02 = new Enum("Visible", 0);
        ?? r12 = new Enum("Clip", 1);
        P = r12;
        i0[] i0VarArr = {r02, r12, new Enum("ExpandIndicator", 2), new Enum("ExpandOrCollapseIndicator", 3)};
        Q = i0VarArr;
        f2.e.t(i0VarArr);
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) Q.clone();
    }
}
