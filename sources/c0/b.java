package c0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {
    public static final b P;
    public static final b Q;
    public static final b R;
    public static final b S;
    public static final /* synthetic */ b[] T;
    public static final /* synthetic */ k8.b U;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, c0.b] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, c0.b] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, c0.b] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, c0.b] */
    static {
        ?? r02 = new Enum("DYNAMIC_RANGE", 0);
        P = r02;
        ?? r12 = new Enum("FPS_RANGE", 1);
        Q = r12;
        ?? r22 = new Enum("VIDEO_STABILIZATION", 2);
        R = r22;
        ?? r32 = new Enum("IMAGE_FORMAT", 3);
        S = r32;
        b[] bVarArr = {r02, r12, r22, r32};
        T = bVarArr;
        U = f2.e.t(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) T.clone();
    }
}
