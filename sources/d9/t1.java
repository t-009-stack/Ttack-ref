package d9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class t1 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f2970a = new ThreadLocal();

    public static t0 a() {
        ThreadLocal threadLocal = f2970a;
        t0 t0Var = (t0) threadLocal.get();
        if (t0Var == null) {
            g gVar = new g(Thread.currentThread());
            threadLocal.set(gVar);
            return gVar;
        }
        return t0Var;
    }
}
