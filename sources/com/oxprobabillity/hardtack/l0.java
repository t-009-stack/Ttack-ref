package com.oxprobabillity.hardtack;

import android.util.ArrayMap;
import android.util.Log;
import android.util.Size;
import android.view.ActionMode;
import com.github.luben.zstd.BuildConfig;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class l0 implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ l0(Object obj, Object obj2, Object obj3, int i10) {
        this.P = i10;
        this.R = obj;
        this.S = obj2;
        this.Q = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        androidx.lifecycle.z c10;
        switch (this.P) {
            case 0:
                v0 v0Var = (v0) this.R;
                Socket socket = (Socket) this.S;
                try {
                    v0Var.h(socket, (String) this.Q);
                } catch (Exception unused) {
                } catch (Throwable th) {
                    v0.a(v0Var, socket);
                    throw th;
                }
                v0.a(v0Var, socket);
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                s8.q qVar = (s8.q) this.R;
                String str = (String) this.Q;
                k2.z0 z0Var = (k2.z0) this.S;
                if (!qVar.P) {
                    ((r8.c) z0Var.getValue()).g(str);
                    return;
                }
                return;
            case Logger.VERBOSE /* 2 */:
                Throwable th2 = (Throwable) this.R;
                f0.a aVar = (f0.a) this.S;
                List list = (List) this.Q;
                if (th2 != null) {
                    aVar.f3123b.onError(th2);
                    return;
                } else {
                    aVar.f3123b.a(list);
                    return;
                }
            case Logger.DEBUG /* 3 */:
                ArrayList arrayList = (ArrayList) this.R;
                androidx.lifecycle.c0 c0Var = (androidx.lifecycle.c0) this.S;
                String str2 = (String) this.Q;
                try {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 < size) {
                            obj = arrayList.get(i10);
                            i10++;
                            if (s8.j.b(((f0.a0) obj).g(), str2)) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    f0.a0 a0Var = (f0.a0) obj;
                    if (a0Var != null && (c10 = a0Var.c()) != null) {
                        c10.g(c0Var);
                        return;
                    }
                    return;
                } catch (IllegalArgumentException unused2) {
                    return;
                }
            case Logger.INFO /* 4 */:
                n0.d dVar = (n0.d) this.R;
                Runnable runnable = (Runnable) this.S;
                Runnable runnable2 = (Runnable) this.Q;
                if (dVar.f6687j) {
                    runnable.run();
                    return;
                } else {
                    runnable2.run();
                    return;
                }
            case 5:
                n0.d dVar2 = (n0.d) this.R;
                z.w wVar = (z.w) this.S;
                Map map = Collections.EMPTY_MAP;
                z4.i iVar = (z4.i) this.Q;
                try {
                    dVar2.f6679a.i(wVar);
                    iVar.a(null);
                    return;
                } catch (RuntimeException e) {
                    iVar.b(e);
                    return;
                }
            case 6:
                ((a8.u0) this.R).f((n0.k) this.S, (Map.Entry) this.Q);
                return;
            case 7:
                o0.e eVar = (o0.e) this.R;
                z.w wVar2 = (z.w) this.S;
                Map map2 = Collections.EMPTY_MAP;
                z4.i iVar2 = (z4.i) this.Q;
                try {
                    eVar.f6935a.i(wVar2);
                    iVar2.a(null);
                    return;
                } catch (RuntimeException e10) {
                    iVar2.b(e10);
                    return;
                }
            case 8:
                o0.e eVar2 = (o0.e) this.R;
                Runnable runnable3 = (Runnable) this.S;
                Runnable runnable4 = (Runnable) this.Q;
                if (eVar2.f6939f) {
                    runnable3.run();
                    return;
                } else {
                    runnable4.run();
                    return;
                }
            case j1.d.f4947d /* 9 */:
                s.l lVar = (s.l) this.R;
                Executor executor = (Executor) this.S;
                f0.n nVar = (f0.n) this.Q;
                s.i iVar3 = lVar.f8201y;
                ((HashSet) iVar3.f8149b).add(nVar);
                ((ArrayMap) iVar3.f8150c).put(nVar, executor);
                return;
            case j1.d.f4948f /* 10 */:
                u0.r rVar = (u0.r) this.R;
                z.n1 n1Var = (z.n1) this.S;
                f0.x0 x0Var = (f0.x0) this.Q;
                u0.q qVar2 = rVar.f8659f;
                qVar2.a();
                if (qVar2.V) {
                    qVar2.V = false;
                    n1Var.c();
                    n1Var.f10508i.a(null);
                    return;
                }
                qVar2.Q = n1Var;
                qVar2.S = x0Var;
                Size size2 = n1Var.f10502b;
                qVar2.P = size2;
                qVar2.U = false;
                if (!qVar2.b()) {
                    f2.c.q("SurfaceViewImpl", "Wait for new Surface creation.");
                    qVar2.W.e.getHolder().setFixedSize(size2.getWidth(), size2.getHeight());
                    return;
                }
                return;
            case 11:
                m4.b bVar = (m4.b) this.R;
                f2.f fVar = (f2.f) this.S;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.Q;
                try {
                    u5.q p5 = f2.e.p(bVar.f6571a);
                    if (p5 != null) {
                        u5.p pVar = (u5.p) p5.f8714a;
                        synchronized (pVar.f8709d) {
                            pVar.f8710f = threadPoolExecutor;
                        }
                        p5.f8714a.a(new u5.j(fVar, threadPoolExecutor));
                        return;
                    }
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                } catch (Throwable th3) {
                    fVar.F(th3);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 12:
                e0.i iVar4 = (e0.i) this.R;
                s.j jVar = (s.j) this.S;
                q6.a aVar2 = (q6.a) this.Q;
                iVar4.getClass();
                Log.d("RequestMonitor", "RequestListener " + jVar + " done " + iVar4);
                ((List) iVar4.Q).remove(aVar2);
                return;
            default:
                x1.f fVar2 = (x1.f) this.R;
                x1.d dVar3 = (x1.d) this.S;
                x1.e eVar3 = (x1.e) this.Q;
                ActionMode startActionMode = fVar2.f9237a.startActionMode(new x1.j(dVar3), 1);
                s8.j.b(fVar2.f9243h, startActionMode);
                if (startActionMode == null) {
                    eVar3.close();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ l0(n0.d dVar, z.w wVar, z4.i iVar) {
        this.P = 5;
        Map map = Collections.EMPTY_MAP;
        this.R = dVar;
        this.S = wVar;
        this.Q = iVar;
    }

    public /* synthetic */ l0(o0.e eVar, z.w wVar, z4.i iVar) {
        this.P = 7;
        Map map = Collections.EMPTY_MAP;
        this.R = eVar;
        this.S = wVar;
        this.Q = iVar;
    }

    public /* synthetic */ l0(s8.q qVar, String str, k2.z0 z0Var) {
        this.P = 1;
        this.R = qVar;
        this.Q = str;
        this.S = z0Var;
    }
}
