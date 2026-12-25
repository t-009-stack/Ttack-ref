package za;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f {
    private static final /* synthetic */ f[] $VALUES;
    public static final f MapLibre;
    public static final f MapTiler;
    public static final f Mapbox;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, za.f] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, za.f] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, za.f] */
    static {
        ?? r02 = new Enum("Mapbox", 0);
        Mapbox = r02;
        ?? r12 = new Enum("MapTiler", 1);
        MapTiler = r12;
        ?? r22 = new Enum("MapLibre", 2);
        MapLibre = r22;
        $VALUES = new f[]{r02, r12, r22};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}
