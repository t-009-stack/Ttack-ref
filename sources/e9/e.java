package e9;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import c8.l;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f3107a = 0;
    private static volatile Choreographer choreographer;

    static {
        Object d10;
        try {
            d10 = new d(a(Looper.getMainLooper()));
        } catch (Throwable th) {
            d10 = za.b.d(th);
        }
        if (d10 instanceof l) {
            d10 = null;
        }
    }

    public static final Handler a(Looper looper) {
        Object invoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        j.d("null cannot be cast to non-null type android.os.Handler", invoke);
        return (Handler) invoke;
    }
}
