package a9;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f263a;

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f264b;

    static {
        Charset forName = Charset.forName("UTF-8");
        s8.j.e("forName(...)", forName);
        f263a = forName;
        s8.j.e("forName(...)", Charset.forName("UTF-16"));
        s8.j.e("forName(...)", Charset.forName("UTF-16BE"));
        s8.j.e("forName(...)", Charset.forName("UTF-16LE"));
        s8.j.e("forName(...)", Charset.forName("US-ASCII"));
        Charset forName2 = Charset.forName("ISO-8859-1");
        s8.j.e("forName(...)", forName2);
        f264b = forName2;
    }
}
