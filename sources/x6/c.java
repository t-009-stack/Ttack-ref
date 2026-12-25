package x6;

import java.sql.Date;
import java.sql.Timestamp;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f9496a;

    /* renamed from: b, reason: collision with root package name */
    public static final b f9497b;

    /* renamed from: c, reason: collision with root package name */
    public static final b f9498c;

    /* renamed from: d, reason: collision with root package name */
    public static final u6.a f9499d;
    public static final u6.a e;

    /* renamed from: f, reason: collision with root package name */
    public static final u6.a f9500f;

    static {
        boolean z3;
        try {
            Class.forName("java.sql.Date");
            z3 = true;
        } catch (ClassNotFoundException unused) {
            z3 = false;
        }
        f9496a = z3;
        if (z3) {
            f9497b = new b(Date.class, 0);
            f9498c = new b(Timestamp.class, 1);
            f9499d = a.f9491c;
            e = a.f9492d;
            f9500f = a.e;
            return;
        }
        f9497b = null;
        f9498c = null;
        f9499d = null;
        e = null;
        f9500f = null;
    }
}
