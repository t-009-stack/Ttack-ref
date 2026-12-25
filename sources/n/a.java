package n;

import f2.d;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends d {

    /* renamed from: i, reason: collision with root package name */
    public static volatile a f6671i;

    /* renamed from: h, reason: collision with root package name */
    public final b f6672h = new b();

    public static a G() {
        if (f6671i != null) {
            return f6671i;
        }
        synchronized (a.class) {
            try {
                if (f6671i == null) {
                    f6671i = new a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f6671i;
    }
}
