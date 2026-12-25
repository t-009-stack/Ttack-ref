package a3;

import a8.f1;
import a8.m;
import a8.u0;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.hardware.camera2.TotalCaptureResult;
import android.media.ImageWriter;
import android.util.ArrayMap;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.Size;
import android.view.Surface;
import androidx.lifecycle.z;
import b.b0;
import b1.i2;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.MainActivity;
import d9.k;
import f0.a0;
import f0.c0;
import f0.d0;
import f0.d2;
import f0.g2;
import f0.j0;
import f0.l1;
import f0.m1;
import f0.n;
import f0.q0;
import f0.r1;
import f0.s2;
import f0.w0;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import n0.l;
import org.maplibre.android.log.Logger;
import org.maplibre.android.snapshotter.MapSnapshotter;
import s.r0;
import z.n1;
import z.o;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v40, types: [java.lang.Throwable, z.q, java.lang.Exception] */
    @Override // java.lang.Runnable
    public final void run() {
        BufferedOutputStream bufferedOutputStream;
        Object obj;
        int i10;
        switch (this.P) {
            case 0:
                a.a.d((h) this.Q, (LongSparseArray) this.R);
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                f1 f1Var = (f1) this.Q;
                try {
                    try {
                        OutputStream outputStream = ((Socket) this.R).getOutputStream();
                        s8.j.e("getOutputStream(...)", outputStream);
                        if (outputStream instanceof BufferedOutputStream) {
                            bufferedOutputStream = (BufferedOutputStream) outputStream;
                        } else {
                            bufferedOutputStream = new BufferedOutputStream(outputStream, 65536);
                        }
                        while (!f1Var.f200g) {
                            byte[] bArr = (byte[]) f1Var.e.take();
                            s8.j.c(bArr);
                            if (bArr.length != 0) {
                                bufferedOutputStream.write(bArr);
                                if (f1Var.e.isEmpty()) {
                                    bufferedOutputStream.flush();
                                }
                            } else {
                                return;
                            }
                        }
                        return;
                    } catch (IOException unused) {
                        Socket socket = f1Var.f199f;
                        if (socket != null) {
                            socket.close();
                        }
                        f1Var.f195a.b(new a0.a(3, f1Var));
                        return;
                    }
                } catch (IOException unused2) {
                    f1Var.f195a.b(new a0.a(3, f1Var));
                    return;
                }
            case Logger.VERBOSE /* 2 */:
                MainActivity mainActivity = (MainActivity) this.Q;
                mainActivity.P.a(new b.d((b0) this.R, mainActivity));
                return;
            case Logger.DEBUG /* 3 */:
                ((d5.b) this.Q).h((Typeface) this.R);
                return;
            case Logger.INFO /* 4 */:
                ((k) this.Q).E((e9.d) this.R);
                return;
            case 5:
                ((c0) this.Q).o().c().g((androidx.lifecycle.c0) this.R);
                return;
            case 6:
                ((a0) this.Q).c().d((d0) this.R);
                return;
            case 7:
                j0 j0Var = (j0) this.Q;
                c0 c0Var = (c0) this.R;
                synchronized (j0Var.f3207a) {
                    try {
                        j0Var.f3209c.remove(c0Var);
                        if (j0Var.f3209c.isEmpty()) {
                            j0Var.e.getClass();
                            j0Var.e.a(null);
                            j0Var.e = null;
                            j0Var.f3210d = null;
                        }
                    } finally {
                    }
                }
                return;
            case 8:
                w0 w0Var = (w0) this.Q;
                String str = (String) this.R;
                try {
                    w0Var.e.get();
                    w0Var.e(w0.f3298n.decrementAndGet(), w0.f3297m.get(), "Surface terminated");
                    return;
                } catch (Exception e) {
                    f2.c.u("DeferrableSurface", "Unexpected surface termination for " + w0Var + "\nStack Trace:\n" + str);
                    synchronized (w0Var.f3299a) {
                        throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", w0Var, Boolean.valueOf(w0Var.f3301c), Integer.valueOf(w0Var.f3300b)), e);
                    }
                }
            case j1.d.f4947d /* 9 */:
                u0 u0Var = (u0) this.Q;
                u0.c cVar = (u0.c) this.R;
                m1 m1Var = (m1) ((androidx.lifecycle.b0) u0Var.R).c();
                if (m1Var != null) {
                    cVar.a(m1Var.f3253a);
                    return;
                }
                return;
            case j1.d.f4948f /* 10 */:
                Map.Entry entry = (Map.Entry) this.Q;
                m1 m1Var2 = (m1) this.R;
                r1 r1Var = (r1) entry.getKey();
                m1Var2.getClass();
                r1Var.a(m1Var2.f3253a);
                return;
            case 11:
                g0.e eVar = (g0.e) this.Q;
                z zVar = (z) this.R;
                l1 l1Var = new l1(1, new m(28, eVar));
                if (zVar != null) {
                    androidx.lifecycle.a0 a0Var = new androidx.lifecycle.a0(zVar, l1Var);
                    o.f fVar = eVar.f3772l;
                    o.c a10 = fVar.a(zVar);
                    if (a10 != null) {
                        obj = a10.Q;
                    } else {
                        o.c cVar2 = new o.c(zVar, a0Var);
                        fVar.S++;
                        o.c cVar3 = fVar.Q;
                        if (cVar3 == null) {
                            fVar.P = cVar2;
                            fVar.Q = cVar2;
                        } else {
                            cVar3.R = cVar2;
                            cVar2.S = cVar3;
                            fVar.Q = cVar2;
                        }
                        obj = null;
                    }
                    androidx.lifecycle.a0 a0Var2 = (androidx.lifecycle.a0) obj;
                    if (a0Var2 != null && a0Var2.f466b != l1Var) {
                        throw new IllegalArgumentException("This source was already added with the different observer");
                    }
                    if (a0Var2 == null && eVar.f511c > 0) {
                        zVar.d(a0Var);
                        return;
                    }
                    return;
                }
                throw new NullPointerException("source cannot be null");
            case 12:
                t0.c cVar4 = (t0.c) this.Q;
                CountDownLatch countDownLatch = (CountDownLatch) this.R;
                try {
                    cVar4.run();
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 13:
                Runnable runnable = (Runnable) this.Q;
                Runnable runnable2 = (Runnable) this.R;
                if (runnable != null) {
                    runnable.run();
                }
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 14:
                n0.d dVar = (n0.d) this.Q;
                l lVar = (l) this.R;
                Surface e10 = lVar.e(dVar.f6681c, new j0.d(1, dVar, lVar));
                dVar.f6679a.m(e10);
                dVar.f6685h.put(lVar, e10);
                return;
            case j1.d.f4950h /* 15 */:
                final n0.d dVar2 = (n0.d) this.Q;
                final n1 n1Var = (n1) this.R;
                dVar2.f6686i++;
                i2 i2Var = dVar2.f6679a;
                p0.i.d((AtomicBoolean) i2Var.R, true);
                p0.i.c((Thread) i2Var.T);
                final SurfaceTexture surfaceTexture = new SurfaceTexture(i2Var.Q);
                Size size = n1Var.f10502b;
                surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                final Surface surface = new Surface(surfaceTexture);
                h0.e eVar2 = dVar2.f6681c;
                n1Var.b(eVar2, new e0.h(2, dVar2, n1Var));
                n1Var.a(surface, eVar2, new k5.a() { // from class: n0.c
                    @Override // k5.a
                    public final void accept(Object obj2) {
                        d dVar3 = d.this;
                        n1 n1Var2 = n1Var;
                        SurfaceTexture surfaceTexture2 = surfaceTexture;
                        Surface surface2 = surface;
                        synchronized (n1Var2.f10501a) {
                            n1Var2.f10512m = null;
                            n1Var2.f10513n = null;
                        }
                        surfaceTexture2.setOnFrameAvailableListener(null);
                        surfaceTexture2.release();
                        surface2.release();
                        dVar3.f6686i--;
                        dVar3.d();
                    }
                });
                surfaceTexture.setOnFrameAvailableListener(dVar2, dVar2.f6682d);
                return;
            case 16:
                ((k5.a) ((AtomicReference) this.R).get()).accept(new z.h((l) this.Q));
                return;
            case 17:
                final o0.e eVar3 = (o0.e) this.Q;
                n1 n1Var2 = (n1) this.R;
                eVar3.e++;
                o0.c cVar5 = eVar3.f6935a;
                boolean z3 = n1Var2.e;
                Size size2 = n1Var2.f10502b;
                p0.i.d((AtomicBoolean) cVar5.R, true);
                p0.i.c((Thread) cVar5.T);
                if (z3) {
                    i10 = cVar5.f6928c0;
                } else {
                    i10 = cVar5.f6929d0;
                }
                final SurfaceTexture surfaceTexture2 = new SurfaceTexture(i10);
                surfaceTexture2.setDefaultBufferSize(size2.getWidth(), size2.getHeight());
                final Surface surface2 = new Surface(surfaceTexture2);
                n1Var2.a(surface2, eVar3.f6937c, new k5.a() { // from class: o0.d
                    @Override // k5.a
                    public final void accept(Object obj2) {
                        e eVar4 = e.this;
                        eVar4.getClass();
                        SurfaceTexture surfaceTexture3 = surfaceTexture2;
                        surfaceTexture3.setOnFrameAvailableListener(null);
                        surfaceTexture3.release();
                        surface2.release();
                        eVar4.e--;
                        eVar4.d();
                    }
                });
                if (z3) {
                    eVar3.f6942i = surfaceTexture2;
                    return;
                } else {
                    eVar3.f6943j = surfaceTexture2;
                    surfaceTexture2.setOnFrameAvailableListener(eVar3, eVar3.f6938d);
                    return;
                }
            case 18:
                o0.e eVar4 = (o0.e) this.Q;
                l lVar2 = (l) this.R;
                Surface e11 = lVar2.e(eVar4.f6937c, new j0.d(2, eVar4, lVar2));
                eVar4.f6935a.m(e11);
                eVar4.f6941h.put(lVar2, e11);
                return;
            case 19:
                ((MapSnapshotter) this.Q).getClass();
                return;
            case 20:
                s.l lVar3 = (s.l) this.Q;
                n nVar = (n) this.R;
                s.i iVar = lVar3.f8201y;
                ((HashSet) iVar.f8149b).remove(nVar);
                ((ArrayMap) iVar.f8150c).remove(nVar);
                return;
            case 21:
                final s.l lVar4 = (s.l) this.Q;
                z4.i iVar2 = (z4.i) this.R;
                final long p5 = lVar4.p();
                i0.i.e(f2.a.o(new z4.j() { // from class: s.g
                    @Override // z4.j
                    public final Object b(final z4.i iVar3) {
                        final long j7 = p5;
                        l.this.h(new k() { // from class: s.h
                            /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
                            /* JADX WARN: Removed duplicated region for block: B:14:0x0039 A[RETURN] */
                            @Override // s.k
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final boolean g(android.hardware.camera2.TotalCaptureResult r5) {
                                /*
                                    r4 = this;
                                    android.hardware.camera2.CaptureRequest r0 = r5.getRequest()
                                    if (r0 != 0) goto L7
                                    goto L2e
                                L7:
                                    android.hardware.camera2.CaptureRequest r5 = r5.getRequest()
                                    java.lang.Object r5 = r5.getTag()
                                    boolean r0 = r5 instanceof f0.q2
                                    if (r0 == 0) goto L2e
                                    f0.q2 r5 = (f0.q2) r5
                                    java.lang.String r0 = "CameraControlSessionUpdateId"
                                    android.util.ArrayMap r5 = r5.f3267a
                                    java.lang.Object r5 = r5.get(r0)
                                    java.lang.Long r5 = (java.lang.Long) r5
                                    if (r5 != 0) goto L22
                                    goto L2e
                                L22:
                                    long r0 = r5.longValue()
                                    long r2 = r1
                                    int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                                    if (r5 < 0) goto L2e
                                    r5 = 1
                                    goto L2f
                                L2e:
                                    r5 = 0
                                L2f:
                                    if (r5 == 0) goto L39
                                    r5 = 0
                                    z4.i r4 = r3
                                    r4.a(r5)
                                    r4 = 1
                                    return r4
                                L39:
                                    r4 = 0
                                    return r4
                                */
                                throw new UnsupportedOperationException("Method not decompiled: s.h.g(android.hardware.camera2.TotalCaptureResult):boolean");
                            }
                        });
                        return "waitForSessionUpdateId:" + j7;
                    }
                }), iVar2);
                return;
            case 22:
                s.j jVar = (s.j) this.Q;
                TotalCaptureResult totalCaptureResult = (TotalCaptureResult) this.R;
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = (HashSet) jVar.f8153b;
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    s.k kVar = (s.k) it.next();
                    if (kVar.g(totalCaptureResult)) {
                        hashSet.add(kVar);
                    }
                }
                if (!hashSet.isEmpty()) {
                    hashSet2.removeAll(hashSet);
                    return;
                }
                return;
            case 23:
                Surface surface3 = (Surface) this.Q;
                SurfaceTexture surfaceTexture3 = (SurfaceTexture) this.R;
                surface3.release();
                surfaceTexture3.release();
                return;
            case 24:
                s.b0 b0Var = (s.b0) this.Q;
                String str2 = (String) this.R;
                b0Var.w("Use case " + str2 + " INACTIVE", null);
                LinkedHashMap linkedHashMap = (LinkedHashMap) b0Var.P.R;
                if (linkedHashMap.containsKey(str2)) {
                    s2 s2Var = (s2) linkedHashMap.get(str2);
                    s2Var.f3283f = false;
                    if (!s2Var.e) {
                        linkedHashMap.remove(str2);
                    }
                }
                b0Var.M();
                return;
            case 25:
                ((d2) this.Q).a((g2) this.R);
                return;
            case 26:
                d6.a aVar = (d6.a) this.Q;
                z4.i iVar3 = (z4.i) this.R;
                try {
                    String[] b10 = ((t.d) aVar.V).b();
                    s8.j.e("getCameraIdList(...)", b10);
                    ArrayList arrayList = new ArrayList(b10.length);
                    for (String str3 : b10) {
                        s8.j.c(str3);
                        arrayList.add(new o(z.c.L(str3), null));
                    }
                    Log.d("Camera2PresenceSrc", "[FetchData] Refreshed camera list: " + d8.o.n0(arrayList, null, null, null, null, 63));
                    aVar.n(arrayList, null);
                    iVar3.a(arrayList);
                    return;
                } catch (t.a e12) {
                    Log.e("Camera2PresenceSrc", "[FetchData] Failed to get camera list for refresh.", e12);
                    ?? exc = new Exception(e12);
                    aVar.n(null, exc);
                    iVar3.b(exc);
                    return;
                }
            case 27:
                q0 q0Var = (q0) this.Q;
                l0.a aVar2 = (l0.a) this.R;
                q0Var.l();
                ((AtomicBoolean) aVar2.R).set(false);
                ImageWriter imageWriter = (ImageWriter) aVar2.Q;
                if (imageWriter != null) {
                    imageWriter.close();
                    return;
                }
                return;
            case 28:
                b0.c cVar6 = (b0.c) this.Q;
                d6.a aVar3 = (d6.a) this.R;
                HashSet hashSet3 = new HashSet();
                if (cVar6 != null) {
                    hashSet3.addAll(cVar6.f560a);
                }
                ((e0.c) aVar3.V).getClass();
                return;
            default:
                ((u0.j) ((r0) this.Q).Q).f8648d0.y((n1) this.R);
                return;
        }
    }
}
