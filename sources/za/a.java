package za;

import org.maplibre.android.MapLibre;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static volatile ob.a f10727a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f10728b;

    /* JADX WARN: Type inference failed for: r0v2, types: [ob.a, java.lang.Object] */
    static {
        ((t6.e) MapLibre.getModuleProvider()).getClass();
        f10727a = new Object();
    }

    public static synchronized void a() {
        synchronized (a.class) {
            try {
                if (!f10728b) {
                    f10728b = true;
                    f10727a.getClass();
                    System.loadLibrary("maplibre");
                }
            } catch (UnsatisfiedLinkError e) {
                f10728b = false;
                Logger.e("Mbgl-LibraryLoader", "Failed to load native shared library.", e);
                b.G("Failed to load native shared library.", e);
                try {
                    try {
                        try {
                            Class.forName("org.junit.Test");
                        } catch (ClassNotFoundException unused) {
                        }
                    } catch (ClassNotFoundException unused2) {
                        Class.forName("android.os.Build");
                        throw e;
                    }
                } catch (ClassNotFoundException unused3) {
                    Class.forName("org.robolectric.Robolectric");
                }
            }
        }
    }
}
