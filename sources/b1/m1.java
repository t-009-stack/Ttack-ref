package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface m1 {
    default boolean a(Enum r22, Enum r32) {
        if (r22.equals(b()) && r32.equals(c())) {
            return true;
        }
        return false;
    }

    Object b();

    Object c();
}
