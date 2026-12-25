package za;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e {
    private static final /* synthetic */ e[] $VALUES;
    public static final e OPENGL;
    public static final e VULKAN;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, za.e] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, za.e] */
    static {
        ?? r02 = new Enum("OPENGL", 0);
        OPENGL = r02;
        ?? r12 = new Enum("VULKAN", 1);
        VULKAN = r12;
        $VALUES = new e[]{r02, r12};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
