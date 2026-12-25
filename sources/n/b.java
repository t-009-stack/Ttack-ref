package n;

import android.os.Handler;
import f2.d;
import h0.h;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends d {

    /* renamed from: h, reason: collision with root package name */
    public final Object f6673h = new Object();

    /* renamed from: i, reason: collision with root package name */
    public volatile Handler f6674i;

    public b() {
        Executors.newFixedThreadPool(4, new h(1));
    }
}
