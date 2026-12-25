package x3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements d3.r {

    /* renamed from: a, reason: collision with root package name */
    public static final c f9261a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f9262b;

    @Override // d3.r
    public final boolean a() {
        Boolean bool = f9262b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw e2.a.c("canFocus is read before it is written");
    }

    @Override // d3.r
    public final void d(boolean z3) {
        f9262b = Boolean.valueOf(z3);
    }
}
