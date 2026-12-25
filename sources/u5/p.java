package u5;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p implements g {

    /* renamed from: a, reason: collision with root package name */
    public final Context f8706a;

    /* renamed from: b, reason: collision with root package name */
    public final i5.d f8707b;

    /* renamed from: c, reason: collision with root package name */
    public final t6.e f8708c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f8709d = new Object();
    public Handler e;

    /* renamed from: f, reason: collision with root package name */
    public ThreadPoolExecutor f8710f;

    /* renamed from: g, reason: collision with root package name */
    public ThreadPoolExecutor f8711g;

    /* renamed from: h, reason: collision with root package name */
    public f2.f f8712h;

    public p(Context context, i5.d dVar) {
        f2.c.j("Context cannot be null", context);
        this.f8706a = context.getApplicationContext();
        this.f8707b = dVar;
        this.f8708c = q.f8713d;
    }

    @Override // u5.g
    public final void a(f2.f fVar) {
        synchronized (this.f8709d) {
            this.f8712h = fVar;
        }
        synchronized (this.f8709d) {
            try {
                if (this.f8712h == null) {
                    return;
                }
                if (this.f8710f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f8711g = threadPoolExecutor;
                    this.f8710f = threadPoolExecutor;
                }
                this.f8710f.execute(new t0.c(2, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f8709d) {
            try {
                this.f8712h = null;
                Handler handler = this.e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f8711g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f8710f = null;
                this.f8711g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final i5.j c() {
        try {
            t6.e eVar = this.f8708c;
            Context context = this.f8706a;
            i5.d dVar = this.f8707b;
            eVar.getClass();
            ArrayList arrayList = new ArrayList(1);
            Object obj = new Object[]{dVar}[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            i5.i a10 = i5.c.a(context, Collections.unmodifiableList(arrayList));
            int i10 = a10.f4840a;
            if (i10 == 0) {
                i5.j[] jVarArr = (i5.j[]) a10.f4841b.get(0);
                if (jVarArr != null && jVarArr.length != 0) {
                    return jVarArr[0];
                }
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            throw new RuntimeException(e2.a.h(i10, "fetchFonts failed (", ")"));
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("provider not found", e);
        }
    }
}
