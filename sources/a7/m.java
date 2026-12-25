package a7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class m extends Exception {
    public static final boolean P;
    public static final StackTraceElement[] Q;

    static {
        boolean z3;
        if (System.getProperty("surefire.test.class.path") != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        P = z3;
        Q = new StackTraceElement[0];
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }
}
