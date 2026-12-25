package f0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface d1 extends z1 {

    /* renamed from: g, reason: collision with root package name */
    public static final g f3140g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f3141h;

    /* renamed from: i, reason: collision with root package name */
    public static final g f3142i;

    static {
        Class cls = Integer.TYPE;
        f3140g = new g("camerax.core.imageInput.inputFormat", cls, null);
        f3141h = new g("camerax.core.imageInput.secondaryInputFormat", cls, null);
        f3142i = new g("camerax.core.imageInput.inputDynamicRange", z.w.class, null);
    }

    default int u() {
        return ((Integer) b(f3140g)).intValue();
    }
}
