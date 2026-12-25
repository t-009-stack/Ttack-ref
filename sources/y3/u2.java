package y3;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.oxprobabillity.hardtack.p6;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class u2 {

    /* renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f9844a = new LinkedHashMap();

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, g9.a0] */
    public static final g9.b0 a(Context context) {
        g9.b0 b0Var;
        LinkedHashMap linkedHashMap = f9844a;
        synchronized (linkedHashMap) {
            try {
                Object obj = linkedHashMap.get(context);
                if (obj == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    f9.c a10 = f9.j.a(-1, 6, null);
                    a1.p1 p1Var = new a1.p1(new p6(contentResolver, uriFor, new r5.a(a10, Handler.createAsync(Looper.getMainLooper())), a10, context, (h8.c) null));
                    d9.d1 d1Var = new d9.d1(null);
                    k9.e eVar = d9.j0.f2961a;
                    obj = g9.u.i(p1Var, new i9.d(f2.f.H(d1Var, i9.n.f4879a)), new Object(), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, obj);
                }
                b0Var = (g9.b0) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return b0Var;
    }

    public static final k2.w b(View view) {
        Object tag = view.getTag(2131296320);
        if (tag instanceof k2.w) {
            return (k2.w) tag;
        }
        return null;
    }
}
