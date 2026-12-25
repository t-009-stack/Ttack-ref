package h0;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.github.luben.zstd.BuildConfig;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;
import org.maplibre.android.log.Logger;
import y3.p0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends ThreadLocal {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4008a;

    public /* synthetic */ b(int i10) {
        this.f4008a = i10;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f4008a) {
            case 0:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    return f2.g.N();
                }
                if (Looper.myLooper() != null) {
                    return new e(new Handler(Looper.myLooper()));
                }
                return null;
            case BuildConfig.VERSION_CODE /* 1 */:
                return new Random();
            case Logger.VERBOSE /* 2 */:
                Choreographer choreographer = Choreographer.getInstance();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    p0 p0Var = new p0(choreographer, Handler.createAsync(myLooper));
                    return f2.f.H(p0Var, p0Var.f9773a0);
                }
                throw new IllegalStateException("no Looper on this thread");
            default:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(v9.b.f9111d);
                return simpleDateFormat;
        }
    }
}
