package e7;

import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f3100a = Charset.defaultCharset();

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f3101b;

    /* renamed from: c, reason: collision with root package name */
    public static final Charset f3102c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f3103d;

    static {
        Charset charset;
        Charset charset2;
        boolean z3;
        Charset charset3 = null;
        try {
            charset = Charset.forName("SJIS");
        } catch (UnsupportedCharsetException unused) {
            charset = null;
        }
        f3101b = charset;
        try {
            charset2 = Charset.forName("GB2312");
        } catch (UnsupportedCharsetException unused2) {
            charset2 = null;
        }
        f3102c = charset2;
        try {
            charset3 = Charset.forName("EUC_JP");
        } catch (UnsupportedCharsetException unused3) {
        }
        Charset charset4 = f3101b;
        if ((charset4 != null && charset4.equals(f3100a)) || (charset3 != null && charset3.equals(f3100a))) {
            z3 = true;
        } else {
            z3 = false;
        }
        f3103d = z3;
    }
}
