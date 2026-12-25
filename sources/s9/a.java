package s9;

import a9.u;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int f8511a;

    static {
        Object d10;
        int i10;
        Object obj = null;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            if (property != null) {
                d10 = u.T(property);
            } else {
                d10 = null;
            }
        } catch (Throwable th) {
            d10 = za.b.d(th);
        }
        if (!(d10 instanceof c8.l)) {
            obj = d10;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 2097152;
        }
        f8511a = i10;
    }
}
