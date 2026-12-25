package i6;

import java.io.File;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f4847a = 0;

    static {
        synchronized (c.f4848a) {
            String property = System.getProperty("androidx.sqlite.driver.bundled.path");
            String property2 = System.getProperty("androidx.sqlite.driver.bundled.name");
            if (property != null && property2 != null) {
                File file = new File(property, property2);
                if (file.exists()) {
                    System.load(file.getAbsolutePath());
                    return;
                }
                throw new IllegalStateException(("Cannot find a suitable SQLite binary at the configured path(androidx.sqlite.driver.bundled.path = " + property + "). File " + file + " does not exist.").toString());
            }
            System.loadLibrary("sqliteJni");
        }
    }
}
