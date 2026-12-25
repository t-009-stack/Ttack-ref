package b1;

import android.content.Context;
import android.content.res.TypedArray;
import android.hardware.SensorManager;
import android.view.View;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.zf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l0 implements k2.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f636a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f637b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f638c;

    public /* synthetic */ l0(int i10, Object obj, Object obj2) {
        this.f636a = i10;
        this.f637b = obj;
        this.f638c = obj2;
    }

    @Override // k2.h0
    public final void a() {
        boolean isTerminated;
        int i10 = this.f636a;
        Object obj = this.f638c;
        Object obj2 = this.f637b;
        switch (i10) {
            case 0:
                ((j0) obj2).f621a.j((h0) obj);
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((s1) obj2).f673j.remove((s1) obj);
                return;
            case Logger.VERBOSE /* 2 */:
                s1 s1Var = (s1) obj2;
                k1 k1Var = (k1) ((l1) obj).f640b.getValue();
                if (k1Var != null) {
                    s1Var.f672i.remove(k1Var.P);
                    return;
                }
                return;
            case Logger.DEBUG /* 3 */:
                ((s1) obj2).f672i.remove((o1) obj);
                return;
            case Logger.INFO /* 4 */:
                d.b bVar = (d.b) obj2;
                c.h hVar = (c.h) obj;
                if (bVar.f2454a != null) {
                    hVar.f1169b.e();
                    return;
                }
                if (bVar.f2455b != null) {
                    b.c0 c0Var = hVar.f1168a;
                    ArrayList arrayList = c0Var.f553a;
                    CopyOnWriteArrayList copyOnWriteArrayList = c0Var.f555c;
                    Iterator it = copyOnWriteArrayList.iterator();
                    s8.j.e("iterator(...)", it);
                    while (true) {
                        int i11 = 0;
                        if (it.hasNext()) {
                            AutoCloseable autoCloseable = (AutoCloseable) it.next();
                            if (autoCloseable instanceof AutoCloseable) {
                                autoCloseable.close();
                            } else if (autoCloseable instanceof ExecutorService) {
                                ExecutorService executorService = (ExecutorService) autoCloseable;
                                if (executorService != ForkJoinPool.commonPool() && !(isTerminated = executorService.isTerminated())) {
                                    executorService.shutdown();
                                    while (!isTerminated) {
                                        try {
                                            isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                        } catch (InterruptedException unused) {
                                            if (i11 == 0) {
                                                executorService.shutdownNow();
                                                i11 = 1;
                                            }
                                        }
                                    }
                                    if (i11 != 0) {
                                        Thread.currentThread().interrupt();
                                    }
                                }
                            } else if (autoCloseable instanceof TypedArray) {
                                ((TypedArray) autoCloseable).recycle();
                            } else {
                                throw new IllegalArgumentException();
                            }
                        } else {
                            copyOnWriteArrayList.clear();
                            int size = arrayList.size();
                            while (i11 < size) {
                                Object obj3 = arrayList.get(i11);
                                i11++;
                                ((b.v) obj3).e();
                            }
                            arrayList.clear();
                            return;
                        }
                    }
                } else {
                    throw new IllegalStateException("Unreachable");
                }
                break;
            case 5:
                ((SensorManager) obj2).unregisterListener((zf) obj);
                return;
            case 6:
                j1.f2 f2Var = (j1.f2) obj2;
                View view = (View) obj;
                int i12 = f2Var.f4989u - 1;
                f2Var.f4989u = i12;
                if (i12 == 0) {
                    WeakHashMap weakHashMap = l5.w.f6235a;
                    l5.r.f(view, null);
                    l5.w.c(view, null);
                    view.removeOnAttachStateChangeListener(f2Var.f4990v);
                    return;
                }
                return;
            case 7:
                ((n1.z0) obj2).R.j(obj);
                return;
            case 8:
                k2.z0 z0Var = (k2.z0) obj2;
                h1.m mVar = (h1.m) z0Var.getValue();
                if (mVar != null) {
                    h1.l lVar = new h1.l(mVar);
                    h1.k kVar = (h1.k) obj;
                    if (kVar != null) {
                        kVar.b(lVar);
                    }
                    z0Var.setValue(null);
                    return;
                }
                return;
            case j1.d.f4947d /* 9 */:
                ((s1.k1) obj2).f8360c.remove((r8.c) obj);
                return;
            case j1.d.f4948f /* 10 */:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((y3.i0) obj);
                return;
            default:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((y3.j0) obj);
                return;
        }
    }
}
