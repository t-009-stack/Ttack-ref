package s;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.os.Trace;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.core.impl.utils.SurfaceUtil;
import com.github.luben.zstd.BuildConfig;
import f0.g2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t0 {

    /* renamed from: c, reason: collision with root package name */
    public final s0 f8239c;

    /* renamed from: d, reason: collision with root package name */
    public k1 f8240d;
    public k1 e;

    /* renamed from: f, reason: collision with root package name */
    public g2 f8241f;

    /* renamed from: k, reason: collision with root package name */
    public z4.l f8246k;

    /* renamed from: l, reason: collision with root package name */
    public z4.i f8247l;

    /* renamed from: p, reason: collision with root package name */
    public final e0.i f8251p;

    /* renamed from: q, reason: collision with root package name */
    public final r0 f8252q;

    /* renamed from: r, reason: collision with root package name */
    public final j1.g0 f8253r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f8254s;

    /* renamed from: a, reason: collision with root package name */
    public final Object f8237a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f8238b = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f8242g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public List f8243h = Collections.EMPTY_LIST;

    /* renamed from: i, reason: collision with root package name */
    public int f8244i = 1;

    /* renamed from: j, reason: collision with root package name */
    public int f8245j = 1;

    /* renamed from: m, reason: collision with root package name */
    public HashMap f8248m = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    public final l0.b f8249n = new l0.b(2);

    /* renamed from: o, reason: collision with root package name */
    public final l0.b f8250o = new l0.b(3);

    public t0(r0 r0Var, com.oxprobabillity.hardtack.i1 i1Var, boolean z3) {
        o(3);
        this.f8252q = r0Var;
        this.f8239c = new s0(this);
        this.f8251p = new e0.i(i1Var.g(CaptureNoResponseQuirk.class));
        this.f8253r = new j1.g0(i1Var, 2);
        this.f8254s = z3;
    }

    public static d0 c(List list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        CameraCaptureSession.CaptureCallback d0Var;
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f0.n nVar = (f0.n) it.next();
            if (nVar == null) {
                d0Var = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                f2.c.R(nVar, arrayList2);
                if (arrayList2.size() == 1) {
                    d0Var = (CameraCaptureSession.CaptureCallback) arrayList2.get(0);
                } else {
                    d0Var = new d0(arrayList2);
                }
            }
            arrayList.add(d0Var);
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return new d0(arrayList);
    }

    public static HashMap d(HashMap hashMap, HashMap hashMap2) {
        HashMap hashMap3 = new HashMap();
        for (Integer num : hashMap.keySet()) {
            num.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) hashMap.get(num)).iterator();
            if (!it.hasNext()) {
                f2.c.u("CaptureSession", "Skips to create instances for multi-resolution output. imageFormat: 0, streamInfos size: " + arrayList.size());
            } else {
                SurfaceUtil.a((Surface) hashMap2.get(((f0.i) it.next()).f3201a));
                p0.b();
                throw null;
            }
        }
        return hashMap3;
    }

    public static HashMap g(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            f0.i iVar = (f0.i) obj;
            int i11 = iVar.f3204d;
            if (i11 > 0 && iVar.f3202b.isEmpty()) {
                List list = (List) hashMap.get(Integer.valueOf(i11));
                if (list == null) {
                    list = new ArrayList();
                    hashMap.put(Integer.valueOf(i11), list);
                }
                list.add(iVar);
            }
        }
        HashMap hashMap2 = new HashMap();
        for (Integer num : hashMap.keySet()) {
            num.getClass();
            if (((List) hashMap.get(num)).size() >= 2) {
                hashMap2.put(num, (List) hashMap.get(num));
            }
        }
        return hashMap2;
    }

    public final int a(ArrayList arrayList, j jVar) {
        List<CaptureRequest> list;
        j jVar2 = new j(1);
        int size = arrayList.size();
        int i10 = -1;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            CaptureRequest captureRequest = (CaptureRequest) obj;
            k1 k1Var = this.e;
            Objects.requireNonNull(k1Var);
            r0 r0Var = k1Var.f8162f;
            r0Var.getClass();
            CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) ((l0.a) r0Var.Q).Q;
            if (cameraCaptureSession instanceof CameraConstrainedHighSpeedCaptureSession) {
                list = ((CameraConstrainedHighSpeedCaptureSession) cameraCaptureSession).createHighSpeedRequestList(captureRequest);
            } else {
                list = Collections.EMPTY_LIST;
            }
            Iterator<CaptureRequest> it = list.iterator();
            while (it.hasNext()) {
                jVar2.a(it.next(), Collections.singletonList(new d1(captureRequest, jVar)));
            }
            k1 k1Var2 = this.e;
            CameraCaptureSession.CaptureCallback b10 = k1Var2.f8176t.b(jVar2);
            f2.c.j("Need to call openCaptureSession before using this API.", k1Var2.f8162f);
            r0 r0Var2 = k1Var2.f8162f;
            i10 = ((CameraCaptureSession) ((l0.a) r0Var2.Q).Q).captureBurstRequests(list, k1Var2.f8160c, b10);
        }
        return i10;
    }

    public final void b() {
        synchronized (this.f8237a) {
            try {
                int h6 = y.h(this.f8245j);
                if (h6 != 0) {
                    if (h6 != 2) {
                        if (h6 != 3) {
                            if (h6 == 6 || h6 == 7) {
                                f2.c.j("The Opener shouldn't null in state:".concat(y.j(this.f8245j)), this.f8240d);
                                this.f8240d.q();
                                o(6);
                                this.f8251p.o();
                                this.f8241f = null;
                            }
                        } else {
                            f2.c.j("The Opener shouldn't null in state:".concat(y.j(this.f8245j)), this.f8240d);
                            this.f8240d.q();
                        }
                    }
                    o(2);
                } else {
                    throw new IllegalStateException("close() should not be possible in state: ".concat(y.j(this.f8245j)));
                }
            } finally {
            }
        }
    }

    public final void e() {
        if (this.f8245j == 2) {
            f2.c.q("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        o(2);
        this.e = null;
        z4.i iVar = this.f8247l;
        if (iVar != null) {
            iVar.a(null);
            this.f8247l = null;
        }
    }

    public final u.i f(f0.i iVar, HashMap hashMap, String str) {
        long j7;
        f0.w0 w0Var = iVar.f3201a;
        List list = iVar.f3202b;
        Surface surface = (Surface) hashMap.get(w0Var);
        f2.c.j("Surface in OutputConfig not found in configuredSurfaceMap.", surface);
        u.i iVar2 = new u.i(iVar.f3204d, surface);
        u.k kVar = iVar2.f8625a;
        if (str != null) {
            ((OutputConfiguration) kVar.a()).setPhysicalCameraId(str);
        } else {
            ((OutputConfiguration) kVar.a()).setPhysicalCameraId(null);
        }
        int i10 = iVar.f3203c;
        boolean z3 = true;
        if (i10 == 0) {
            kVar.d(1);
        } else if (i10 == 1) {
            kVar.d(2);
        }
        if (!list.isEmpty()) {
            ((OutputConfiguration) kVar.a()).enableSurfaceSharing();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Surface surface2 = (Surface) hashMap.get((f0.w0) it.next());
                f2.c.j("Surface in OutputConfig not found in configuredSurfaceMap.", surface2);
                ((OutputConfiguration) kVar.a()).addSurface(surface2);
            }
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            r0 r0Var = this.f8252q;
            r0Var.getClass();
            if (i11 < 33) {
                z3 = false;
            }
            f2.c.m("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", z3);
            DynamicRangeProfiles a10 = ((u.c) r0Var.Q).a();
            if (a10 != null) {
                z.w wVar = iVar.e;
                Long a11 = u.a.a(wVar, a10);
                if (a11 == null) {
                    f2.c.u("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + wVar);
                } else {
                    j7 = a11.longValue();
                    kVar.c(j7);
                    return iVar2;
                }
            }
        }
        j7 = 1;
        kVar.c(j7);
        return iVar2;
    }

    public final boolean h() {
        boolean z3;
        synchronized (this.f8237a) {
            int i10 = this.f8245j;
            if (i10 != 8 && i10 != 7) {
                z3 = false;
            }
            z3 = true;
        }
        return z3;
    }

    public final void i(ArrayList arrayList) {
        j jVar;
        ArrayList arrayList2;
        boolean z3;
        f0.t tVar;
        synchronized (this.f8237a) {
            try {
                if (this.f8245j != 8) {
                    f2.c.q("CaptureSession", "Skipping issueBurstCaptureRequest due to session closed");
                    return;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                try {
                    jVar = new j(1);
                    arrayList2 = new ArrayList();
                    f2.c.q("CaptureSession", "Issuing capture request.");
                    int size = arrayList.size();
                    z3 = false;
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        f0.r0 r0Var = (f0.r0) obj;
                        if (Collections.unmodifiableList(r0Var.f3271a).isEmpty()) {
                            f2.c.q("CaptureSession", "Skipping issuing empty capture request.");
                        } else {
                            Iterator it = Collections.unmodifiableList(r0Var.f3271a).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    f0.w0 w0Var = (f0.w0) it.next();
                                    if (!this.f8242g.containsKey(w0Var)) {
                                        f2.c.q("CaptureSession", "Skipping capture request with invalid surface: " + w0Var);
                                        break;
                                    }
                                } else {
                                    if (r0Var.f3273c == 2) {
                                        z3 = true;
                                    }
                                    f0.q0 q0Var = new f0.q0(r0Var);
                                    if (r0Var.f3273c == 5 && (tVar = r0Var.f3276g) != null) {
                                        q0Var.V = tVar;
                                    }
                                    g2 g2Var = this.f8241f;
                                    if (g2Var != null) {
                                        q0Var.e(g2Var.f3194g.f3272b);
                                    }
                                    q0Var.e(r0Var.f3272b);
                                    f0.r0 f10 = q0Var.f();
                                    k1 k1Var = this.e;
                                    k1Var.f8162f.getClass();
                                    CaptureRequest k10 = f2.g.k(f10, ((CameraCaptureSession) ((l0.a) k1Var.f8162f.Q).Q).getDevice(), this.f8242g, false, this.f8253r);
                                    if (k10 == null) {
                                        f2.c.q("CaptureSession", "Skipping issuing request without surface.");
                                        return;
                                    }
                                    ArrayList arrayList3 = new ArrayList();
                                    Iterator it2 = r0Var.f3274d.iterator();
                                    while (it2.hasNext()) {
                                        f2.c.R((f0.n) it2.next(), arrayList3);
                                    }
                                    jVar.a(k10, arrayList3);
                                    arrayList2.add(k10);
                                }
                            }
                        }
                    }
                } catch (CameraAccessException e) {
                    f2.c.u("CaptureSession", "Unable to access camera: " + e.getMessage());
                    Thread.dumpStack();
                }
                if (!arrayList2.isEmpty()) {
                    if (this.f8249n.c(arrayList2, z3)) {
                        k1 k1Var2 = this.e;
                        f2.c.j("Need to call openCaptureSession before using this API.", k1Var2.f8162f);
                        ((CameraCaptureSession) ((l0.a) k1Var2.f8162f.Q).Q).stopRepeating();
                        jVar.f8154c = new q0(this);
                    }
                    if (this.f8250o.b(arrayList2, z3)) {
                        jVar.a((CaptureRequest) arrayList2.get(arrayList2.size() - 1), Collections.singletonList(new d0(this)));
                    }
                    g2 g2Var2 = this.f8241f;
                    if (g2Var2 != null && g2Var2.f3195h == 1) {
                        a(arrayList2, jVar);
                        return;
                    }
                    k1 k1Var3 = this.e;
                    CameraCaptureSession.CaptureCallback b10 = k1Var3.f8176t.b(jVar);
                    f2.c.j("Need to call openCaptureSession before using this API.", k1Var3.f8162f);
                    ((CameraCaptureSession) ((l0.a) k1Var3.f8162f.Q).Q).captureBurstRequests(arrayList2, k1Var3.f8160c, b10);
                    return;
                }
                f2.c.q("CaptureSession", "Skipping issuing burst request due to no valid request elements");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x000b. Please report as an issue. */
    public final void j(List list) {
        synchronized (this.f8237a) {
            try {
                switch (y.h(this.f8245j)) {
                    case 0:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: ".concat(y.j(this.f8245j)));
                    case BuildConfig.VERSION_CODE /* 1 */:
                    case Logger.INFO /* 4 */:
                    case 5:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                    case Logger.VERBOSE /* 2 */:
                    case Logger.DEBUG /* 3 */:
                    case 6:
                        this.f8238b.addAll(list);
                        break;
                    case 7:
                        this.f8238b.addAll(list);
                        this.f8251p.c().a(new a3.a(28, this), f2.g.w());
                        break;
                }
            } finally {
            }
        }
    }

    public final void k(g2 g2Var) {
        List<CaptureRequest> list;
        synchronized (this.f8237a) {
            try {
            } catch (Throwable th) {
                throw th;
            }
            if (g2Var == null) {
                f2.c.q("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                return;
            }
            if (this.f8245j != 8) {
                f2.c.q("CaptureSession", "Skipping issueRepeatingCaptureRequests due to session closed");
                return;
            }
            f0.r0 r0Var = g2Var.f3194g;
            if (Collections.unmodifiableList(r0Var.f3271a).isEmpty()) {
                f2.c.q("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                try {
                    k1 k1Var = this.e;
                    f2.c.j("Need to call openCaptureSession before using this API.", k1Var.f8162f);
                    ((CameraCaptureSession) ((l0.a) k1Var.f8162f.Q).Q).stopRepeating();
                } catch (CameraAccessException e) {
                    f2.c.u("CaptureSession", "Unable to access camera: " + e.getMessage());
                    Thread.dumpStack();
                }
                return;
            }
            try {
                f2.c.q("CaptureSession", "Issuing request for session.");
                k1 k1Var2 = this.e;
                k1Var2.f8162f.getClass();
                CaptureRequest k10 = f2.g.k(r0Var, ((CameraCaptureSession) ((l0.a) k1Var2.f8162f.Q).Q).getDevice(), this.f8242g, true, this.f8253r);
                if (k10 == null) {
                    f2.c.q("CaptureSession", "Skipping issuing empty request for session.");
                    return;
                }
                CameraCaptureSession.CaptureCallback b10 = this.f8251p.b(c(r0Var.f3274d, new CameraCaptureSession.CaptureCallback[0]));
                if (g2Var.f3195h == 1) {
                    r0 r0Var2 = this.e.f8162f;
                    r0Var2.getClass();
                    CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) ((l0.a) r0Var2.Q).Q;
                    if (cameraCaptureSession instanceof CameraConstrainedHighSpeedCaptureSession) {
                        list = ((CameraConstrainedHighSpeedCaptureSession) cameraCaptureSession).createHighSpeedRequestList(k10);
                    } else {
                        list = Collections.EMPTY_LIST;
                    }
                    this.e.n(list, b10);
                    return;
                }
                this.e.o(k10, b10);
                return;
            } catch (CameraAccessException e10) {
                f2.c.u("CaptureSession", "Unable to access camera: " + e10.getMessage());
                Thread.dumpStack();
                return;
            }
            throw th;
        }
    }

    public final q6.a l(g2 g2Var, CameraDevice cameraDevice, k1 k1Var) {
        q6.a p5;
        synchronized (this.f8237a) {
            try {
                if (y.h(this.f8245j) != 2) {
                    f2.c.u("CaptureSession", "Open not allowed in state: ".concat(y.j(this.f8245j)));
                    return new i0.k(1, new IllegalStateException("open() should not allow the state: ".concat(y.j(this.f8245j))));
                }
                o(4);
                ArrayList arrayList = new ArrayList(g2Var.b());
                this.f8243h = arrayList;
                this.f8240d = k1Var;
                synchronized (k1Var.f8171o) {
                    k1Var.f8172p = arrayList;
                    p5 = k1Var.p(arrayList);
                }
                i0.b g5 = i0.i.g(i0.d.b(p5), new f0.x0(this, g2Var, cameraDevice), this.f8240d.f8160c);
                r0 r0Var = new r0(0, this);
                g5.a(new i0.h(0, g5, r0Var), this.f8240d.f8160c);
                return i0.i.d(g5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0011. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:4:0x0009, B:6:0x0011, B:8:0x006e, B:12:0x0015, B:14:0x0019, B:15:0x001f, B:17:0x003f, B:18:0x0043, B:20:0x0047, B:21:0x0052, B:22:0x0054, B:24:0x0056, B:25:0x006a, B:26:0x0072, B:27:0x0081), top: B:3:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0047 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:4:0x0009, B:6:0x0011, B:8:0x006e, B:12:0x0015, B:14:0x0019, B:15:0x001f, B:17:0x003f, B:18:0x0043, B:20:0x0047, B:21:0x0052, B:22:0x0054, B:24:0x0056, B:25:0x006a, B:26:0x0072, B:27:0x0081), top: B:3:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final q6.a m() {
        /*
            r5 = this;
            java.lang.String r0 = "release() should not be possible in state: "
            java.lang.String r1 = "The Opener shouldn't null in state:"
            java.lang.String r2 = "The Opener shouldn't null in state:"
            java.lang.Object r3 = r5.f8237a
            monitor-enter(r3)
            int r4 = r5.f8245j     // Catch: java.lang.Throwable -> L1d
            int r4 = s.y.h(r4)     // Catch: java.lang.Throwable -> L1d
            if (r4 == 0) goto L72
            switch(r4) {
                case 2: goto L6a;
                case 3: goto L56;
                case 4: goto L43;
                case 5: goto L15;
                case 6: goto L1f;
                case 7: goto L15;
                default: goto L14;
            }     // Catch: java.lang.Throwable -> L1d
        L14:
            goto L6e
        L15:
            s.k1 r0 = r5.e     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1f
            r0.i()     // Catch: java.lang.Throwable -> L1d
            goto L1f
        L1d:
            r5 = move-exception
            goto L82
        L1f:
            r0 = 5
            r5.o(r0)     // Catch: java.lang.Throwable -> L1d
            e0.i r0 = r5.f8251p     // Catch: java.lang.Throwable -> L1d
            r0.o()     // Catch: java.lang.Throwable -> L1d
            s.k1 r0 = r5.f8240d     // Catch: java.lang.Throwable -> L1d
            int r1 = r5.f8245j     // Catch: java.lang.Throwable -> L1d
            java.lang.String r1 = s.y.j(r1)     // Catch: java.lang.Throwable -> L1d
            java.lang.String r1 = r2.concat(r1)     // Catch: java.lang.Throwable -> L1d
            f2.c.j(r1, r0)     // Catch: java.lang.Throwable -> L1d
            s.k1 r0 = r5.f8240d     // Catch: java.lang.Throwable -> L1d
            boolean r0 = r0.q()     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L43
            r5.e()     // Catch: java.lang.Throwable -> L1d
            goto L6e
        L43:
            z4.l r0 = r5.f8246k     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto L52
            s.q0 r0 = new s.q0     // Catch: java.lang.Throwable -> L1d
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L1d
            z4.l r0 = f2.a.o(r0)     // Catch: java.lang.Throwable -> L1d
            r5.f8246k = r0     // Catch: java.lang.Throwable -> L1d
        L52:
            z4.l r5 = r5.f8246k     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            return r5
        L56:
            s.k1 r0 = r5.f8240d     // Catch: java.lang.Throwable -> L1d
            int r2 = r5.f8245j     // Catch: java.lang.Throwable -> L1d
            java.lang.String r2 = s.y.j(r2)     // Catch: java.lang.Throwable -> L1d
            java.lang.String r1 = r1.concat(r2)     // Catch: java.lang.Throwable -> L1d
            f2.c.j(r1, r0)     // Catch: java.lang.Throwable -> L1d
            s.k1 r0 = r5.f8240d     // Catch: java.lang.Throwable -> L1d
            r0.q()     // Catch: java.lang.Throwable -> L1d
        L6a:
            r0 = 2
            r5.o(r0)     // Catch: java.lang.Throwable -> L1d
        L6e:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            i0.k r5 = i0.k.R
            return r5
        L72:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1d
            int r5 = r5.f8245j     // Catch: java.lang.Throwable -> L1d
            java.lang.String r5 = s.y.j(r5)     // Catch: java.lang.Throwable -> L1d
            java.lang.String r5 = r0.concat(r5)     // Catch: java.lang.Throwable -> L1d
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L1d
            throw r1     // Catch: java.lang.Throwable -> L1d
        L82:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: s.t0.m():q6.a");
    }

    public final void n(g2 g2Var) {
        synchronized (this.f8237a) {
            try {
                switch (y.h(this.f8245j)) {
                    case 0:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: ".concat(y.j(this.f8245j)));
                    case BuildConfig.VERSION_CODE /* 1 */:
                    case Logger.INFO /* 4 */:
                    case 5:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                    case Logger.VERBOSE /* 2 */:
                    case Logger.DEBUG /* 3 */:
                    case 6:
                        this.f8241f = g2Var;
                        break;
                    case 7:
                        this.f8241f = g2Var;
                        if (g2Var == null) {
                            return;
                        }
                        if (!this.f8242g.keySet().containsAll(g2Var.b())) {
                            f2.c.u("CaptureSession", "Does not have the proper configured lists");
                            return;
                        } else {
                            f2.c.q("CaptureSession", "Attempting to submit CaptureRequest after setting");
                            k(this.f8241f);
                            break;
                        }
                }
            } finally {
            }
        }
    }

    public final void o(int i10) {
        if (y.h(i10) > y.h(this.f8244i)) {
            this.f8244i = i10;
        }
        this.f8245j = i10;
        if (k6.a.a() && y.h(this.f8244i) >= 3) {
            Trace.setCounter(f2.d.E("CX:C2State[" + String.format("CaptureSession@%x", Integer.valueOf(hashCode())) + "]"), y.h(i10));
        }
    }
}
