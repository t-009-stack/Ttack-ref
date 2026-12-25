package p0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f {
    public static final f P;
    public static final f Q;
    public static final f R;
    public static final /* synthetic */ f[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, p0.f] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, p0.f] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, p0.f] */
    static {
        ?? r02 = new Enum("UNKNOWN", 0);
        P = r02;
        ?? r12 = new Enum("DEFAULT", 1);
        Q = r12;
        ?? r22 = new Enum("YUV", 2);
        R = r22;
        S = new f[]{r02, r12, r22};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) S.clone();
    }
}
