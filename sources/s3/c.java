package s3;

import f2.e;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {
    public static final c P;
    public static final c Q;
    public static final /* synthetic */ c[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [s3.c, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [s3.c, java.lang.Enum] */
    static {
        ?? r02 = new Enum("Lsq2", 0);
        P = r02;
        ?? r12 = new Enum("Impulse", 1);
        Q = r12;
        c[] cVarArr = {r02, r12};
        R = cVarArr;
        e.t(cVarArr);
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) R.clone();
    }
}
