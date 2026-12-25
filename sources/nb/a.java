package nb;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import f3.g;
import org.maplibre.android.MapLibre;
import u9.p;
import u9.q;
import y9.i;
import za.b;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements hb.a {

    /* renamed from: b, reason: collision with root package name */
    public static final String f6919b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile q f6920c;

    /* renamed from: d, reason: collision with root package name */
    public static volatile q f6921d;

    /* renamed from: a, reason: collision with root package name */
    public i f6922a;

    /* JADX WARN: Type inference failed for: r4v2, types: [ha.f, java.lang.Object] */
    static {
        String str;
        int i10;
        Context applicationContext = MapLibre.getApplicationContext();
        try {
            PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0);
            str = applicationContext.getPackageName() + "/" + packageInfo.versionName + " (" + packageInfo.versionCode + ")";
        } catch (Exception e) {
            b.F(e);
            str = BuildConfig.FLAVOR;
        }
        String str2 = str + " MapLibre Android/13.7.1 (4cf121e) Android/" + Build.VERSION.SDK_INT + " (" + Build.SUPPORTED_ABIS[0] + ")";
        int length = str2.length();
        int i11 = 0;
        while (i11 < length) {
            int codePointAt = str2.codePointAt(i11);
            if (codePointAt > 31 && codePointAt < 127) {
                i11 += Character.charCount(codePointAt);
            } else {
                ?? obj = new Object();
                obj.G(0, i11, str2);
                while (i11 < length) {
                    int codePointAt2 = str2.codePointAt(i11);
                    if (codePointAt2 > 31 && codePointAt2 < 127) {
                        i10 = codePointAt2;
                    } else {
                        i10 = 63;
                    }
                    obj.J(i10);
                    i11 += Character.charCount(codePointAt2);
                }
                str2 = obj.n();
                f6919b = str2;
                f6920c = null;
                f6921d = null;
            }
        }
        f6919b = str2;
        f6920c = null;
        f6921d = null;
    }

    public static synchronized q a() {
        q qVar;
        synchronized (a.class) {
            try {
                if (f6920c == null) {
                    p pVar = new p();
                    g gVar = new g();
                    synchronized (gVar) {
                        gVar.f3529b = 20;
                    }
                    gVar.y();
                    pVar.f8909a = gVar;
                    f6920c = new q(pVar);
                }
                qVar = f6920c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qVar;
    }
}
