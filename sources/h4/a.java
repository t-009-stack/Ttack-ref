package h4;

import f2.e;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {
    public static final a P;
    public static final a Q;
    public static final /* synthetic */ a[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, h4.a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, h4.a] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, h4.a] */
    static {
        ?? r02 = new Enum("On", 0);
        P = r02;
        ?? r12 = new Enum("Off", 1);
        Q = r12;
        a[] aVarArr = {r02, r12, new Enum("Indeterminate", 2)};
        R = aVarArr;
        e.t(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) R.clone();
    }
}
