package org.maplibre.android.maps.renderer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {
    private static final /* synthetic */ a[] $VALUES;
    public static final a CONTINUOUS;
    public static final a WHEN_DIRTY;

    /* JADX WARN: Type inference failed for: r0v0, types: [org.maplibre.android.maps.renderer.a, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [org.maplibre.android.maps.renderer.a, java.lang.Enum] */
    static {
        ?? r02 = new Enum("WHEN_DIRTY", 0);
        WHEN_DIRTY = r02;
        ?? r12 = new Enum("CONTINUOUS", 1);
        CONTINUOUS = r12;
        $VALUES = new a[]{r02, r12};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
