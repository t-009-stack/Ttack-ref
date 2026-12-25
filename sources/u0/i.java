package u0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {
    public static final i P;
    public static final i Q;
    public static final /* synthetic */ i[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [u0.i, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [u0.i, java.lang.Enum] */
    static {
        ?? r02 = new Enum("IDLE", 0);
        P = r02;
        ?? r12 = new Enum("STREAMING", 1);
        Q = r12;
        R = new i[]{r02, r12};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) R.clone();
    }
}
