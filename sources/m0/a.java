package m0;

import android.util.Size;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Size f6457a = new Size(0, 0);

    /* renamed from: b, reason: collision with root package name */
    public static final Size f6458b;

    /* renamed from: c, reason: collision with root package name */
    public static final Size f6459c;

    /* renamed from: d, reason: collision with root package name */
    public static final Size f6460d;
    public static final Size e;

    /* renamed from: f, reason: collision with root package name */
    public static final Size f6461f;

    static {
        new Size(320, 240);
        f6458b = new Size(640, 480);
        f6459c = new Size(720, 480);
        f6460d = new Size(1280, 720);
        e = new Size(1920, 1080);
        f6461f = new Size(1920, 1440);
        new Size(2560, 1440);
        new Size(3840, 2160);
    }

    public static int a(Size size) {
        return size.getHeight() * size.getWidth();
    }
}
