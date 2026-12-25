package s;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Looper;
import android.util.ArrayMap;
import android.util.Size;
import android.view.Surface;
import f0.a2;
import f0.b2;
import f0.g2;
import f0.q1;
import f0.q2;
import f0.s2;
import f0.t1;
import f0.u2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements f0.z {

    /* renamed from: b, reason: collision with root package name */
    public final j f8179b;

    /* renamed from: c, reason: collision with root package name */
    public final h0.k f8180c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f8181d = new Object();
    public final t.b e;

    /* renamed from: f, reason: collision with root package name */
    public final w f8182f;

    /* renamed from: g, reason: collision with root package name */
    public final b2 f8183g;

    /* renamed from: h, reason: collision with root package name */
    public final v0 f8184h;

    /* renamed from: i, reason: collision with root package name */
    public final o1.t f8185i;

    /* renamed from: j, reason: collision with root package name */
    public final m1 f8186j;

    /* renamed from: k, reason: collision with root package name */
    public final e0.i f8187k;

    /* renamed from: l, reason: collision with root package name */
    public final e0.i f8188l;

    /* renamed from: m, reason: collision with root package name */
    public final p1 f8189m;

    /* renamed from: n, reason: collision with root package name */
    public final y.c f8190n;

    /* renamed from: o, reason: collision with root package name */
    public final e0.g f8191o;

    /* renamed from: p, reason: collision with root package name */
    public final r0 f8192p;

    /* renamed from: q, reason: collision with root package name */
    public int f8193q;

    /* renamed from: r, reason: collision with root package name */
    public volatile int f8194r;

    /* renamed from: s, reason: collision with root package name */
    public volatile int f8195s;

    /* renamed from: t, reason: collision with root package name */
    public volatile int f8196t;

    /* renamed from: u, reason: collision with root package name */
    public final j1.g0 f8197u;

    /* renamed from: v, reason: collision with root package name */
    public final AtomicLong f8198v;

    /* renamed from: w, reason: collision with root package name */
    public int f8199w;

    /* renamed from: x, reason: collision with root package name */
    public long f8200x;

    /* renamed from: y, reason: collision with root package name */
    public final i f8201y;

    /* JADX WARN: Type inference failed for: r0v1, types: [f0.a2, f0.b2] */
    public l(t.b bVar, h0.e eVar, h0.k kVar, w wVar, com.oxprobabillity.hardtack.i1 i1Var) {
        ?? a2Var = new a2();
        this.f8183g = a2Var;
        this.f8193q = 0;
        this.f8194r = 0;
        this.f8196t = 2;
        this.f8198v = new AtomicLong(0L);
        this.f8199w = 1;
        this.f8200x = 0L;
        i iVar = new i();
        iVar.f8149b = new HashSet();
        iVar.f8150c = new ArrayMap();
        this.f8201y = iVar;
        this.e = bVar;
        this.f8182f = wVar;
        this.f8180c = kVar;
        this.f8192p = new r0(kVar);
        j jVar = new j(kVar);
        this.f8179b = jVar;
        a2Var.f3126b.P = this.f8199w;
        a2Var.f3126b.d(new o0(jVar));
        a2Var.f3126b.d(iVar);
        this.f8188l = new e0.i(this);
        this.f8184h = new v0(this, kVar);
        this.f8185i = new o1.t(this, bVar);
        this.f8186j = new m1(this, bVar);
        this.f8195s = bVar.b();
        this.f8187k = new e0.i(this, bVar);
        this.f8189m = new p1(bVar, kVar);
        this.f8197u = new j1.g0(i1Var, 1);
        this.f8190n = new y.c(this, kVar);
        this.f8191o = new e0.g(this, bVar, i1Var, kVar, eVar);
    }

    public static int k(t.b bVar, int i10) {
        int[] iArr = (int[]) bVar.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (l(i10, iArr)) {
            return i10;
        }
        if (!l(1, iArr)) {
            return 0;
        }
        return 1;
    }

    public static boolean l(int i10, int[] iArr) {
        for (int i11 : iArr) {
            if (i10 == i11) {
                return true;
            }
        }
        return false;
    }

    @Override // f0.z
    public final f0.t0 a() {
        r0 r0Var;
        y.c cVar = this.f8190n;
        synchronized (cVar.e) {
            r.a aVar = cVar.f9542f;
            aVar.getClass();
            r0Var = new r0(26, t1.g(aVar.f7831b));
        }
        return r0Var;
    }

    @Override // f0.z
    public final void b(b2 b2Var) {
        StreamConfigurationMap streamConfigurationMap;
        int i10;
        HashMap hashMap;
        StreamConfigurationMap streamConfigurationMap2;
        int[] validOutputFormatsForInput;
        f0.q0 q0Var = b2Var.f3126b;
        p1 p1Var = this.f8189m;
        h0.k kVar = p1Var.f8226b;
        t.b bVar = p1Var.f8225a;
        p1Var.a();
        if (p1Var.f8228d) {
            q0Var.P = 1;
            return;
        }
        if (p1Var.f8229f) {
            q0Var.P = 1;
            return;
        }
        try {
            streamConfigurationMap = (StreamConfigurationMap) bVar.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e) {
            f2.c.u("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e.getMessage());
            streamConfigurationMap = null;
        }
        if (streamConfigurationMap == null || streamConfigurationMap.getInputFormats() == null) {
            i10 = 0;
            hashMap = new HashMap();
        } else {
            hashMap = new HashMap();
            for (int i11 : streamConfigurationMap.getInputFormats()) {
                Size[] inputSizes = streamConfigurationMap.getInputSizes(i11);
                if (inputSizes != null) {
                    Arrays.sort(inputSizes, new g0.c(true));
                    hashMap.put(Integer.valueOf(i11), inputSizes[0]);
                }
            }
            i10 = 0;
        }
        if (p1Var.e && !hashMap.isEmpty() && hashMap.containsKey(34) && (streamConfigurationMap2 = (StreamConfigurationMap) bVar.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) != null && (validOutputFormatsForInput = streamConfigurationMap2.getValidOutputFormatsForInput(34)) != null) {
            int length = validOutputFormatsForInput.length;
            for (int i12 = i10; i12 < length; i12++) {
                if (validOutputFormatsForInput[i12] == 256) {
                    Size size = (Size) hashMap.get(34);
                    z.a1 a1Var = new z.a1(size.getWidth(), size.getHeight(), 34, 9);
                    f0.q0 q0Var2 = new f0.q0(a1Var);
                    Surface surface = q0Var2.getSurface();
                    Objects.requireNonNull(surface);
                    f0.h1 h1Var = new f0.h1(surface, new Size(q0Var2.b(), q0Var2.a()), 34);
                    l0.a aVar = new l0.a(kVar);
                    p1Var.f8230g = q0Var2;
                    p1Var.f8231h = h1Var;
                    p1Var.f8232i = aVar;
                    q0Var2.i(new b.y(11, p1Var), f2.g.M());
                    i0.i.d(h1Var.e).a(new a3.d(27, q0Var2, aVar), kVar);
                    b2Var.b(h1Var, z.w.f10565d, -1);
                    e0.f fVar = a1Var.Q;
                    q0Var.d(fVar);
                    ArrayList arrayList = b2Var.e;
                    if (!arrayList.contains(fVar)) {
                        arrayList.add(fVar);
                    }
                    k0 k0Var = new k0(2, aVar);
                    ArrayList arrayList2 = b2Var.f3128d;
                    if (!arrayList2.contains(k0Var)) {
                        arrayList2.add(k0Var);
                    }
                    b2Var.f3130g = new InputConfiguration(q0Var2.b(), q0Var2.a(), q0Var2.h());
                    return;
                }
            }
        }
        q0Var.P = 1;
    }

    @Override // f0.z
    public final void c(f0.t0 t0Var) {
        y.c cVar = this.f8190n;
        r0 b10 = r.a.c(t0Var).b();
        synchronized (cVar.e) {
            r.a aVar = cVar.f9542f;
            aVar.getClass();
            f0.s0 s0Var = f0.s0.S;
            for (f0.g gVar : b10.e()) {
                aVar.f7831b.q(gVar, s0Var, b10.b(gVar));
            }
        }
        int i10 = 0;
        i0.i.d(f2.a.o(new y.a(cVar, i10))).a(new f(i10), f2.g.w());
    }

    @Override // f0.z
    public final void d() {
        y.c cVar = this.f8190n;
        synchronized (cVar.e) {
            cVar.f9542f = new r.a(0);
        }
        i0.i.d(f2.a.o(new y.a(cVar, 1))).a(new f(0), f2.g.w());
    }

    @Override // f0.z
    public final void f(int i10) {
        int i11;
        boolean z3;
        synchronized (this.f8181d) {
            i11 = this.f8193q;
        }
        if (i11 > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            f2.c.T("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.f8196t = i10;
        f2.c.q("Camera2CameraControlImp", "setFlashMode: mFlashMode = " + this.f8196t);
        p1 p1Var = this.f8189m;
        if (this.f8196t != 1) {
            int i12 = this.f8196t;
        }
        p1Var.getClass();
        i0.i.d(f2.a.o(new b.y(8, this)));
    }

    @Override // f0.z
    public final void g() {
        this.f8189m.a();
    }

    public final void h(k kVar) {
        ((HashSet) this.f8179b.f8153b).add(kVar);
    }

    public final void i() {
        synchronized (this.f8181d) {
            try {
                int i10 = this.f8193q;
                if (i10 != 0) {
                    this.f8193q = i10 - 1;
                } else {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c7, code lost:
    
        if (r4 != 2) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x004c, code lost:
    
        if (l(1, r7) != false) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x011b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final f0.g2 j() {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.l.j():f0.g2");
    }

    public final void m(boolean z3) {
        j0.a aVar;
        f2.c.q("Camera2CameraControlImp", "setActive: isActive = " + z3);
        v0 v0Var = this.f8184h;
        if (z3 != v0Var.f8268b) {
            v0Var.f8268b = z3;
            if (!v0Var.f8268b) {
                l lVar = v0Var.f8267a;
                ((HashSet) lVar.f8179b.f8153b).remove(null);
                ((HashSet) lVar.f8179b.f8153b).remove(null);
                if (v0Var.f8270d.length > 0 && v0Var.f8268b) {
                    f0.q0 q0Var = new f0.q0();
                    q0Var.Q = true;
                    q0Var.P = v0Var.f8269c;
                    f0.o1 m10 = f0.o1.m();
                    m10.t(r.b.K(CaptureRequest.CONTROL_AF_TRIGGER), 2);
                    q0Var.e(new r0(26, t1.g(m10)));
                    v0Var.f8267a.o(Collections.singletonList(q0Var.f()));
                }
                MeteringRectangle[] meteringRectangleArr = v0.f8266h;
                v0Var.f8270d = meteringRectangleArr;
                v0Var.e = meteringRectangleArr;
                v0Var.f8271f = meteringRectangleArr;
                lVar.p();
            }
        }
        o1.t tVar = this.f8185i;
        if (tVar.f7033a != z3) {
            tVar.f7033a = z3;
            if (!z3) {
                synchronized (((e3.a) tVar.f7035c)) {
                    ((e3.a) tVar.f7035c).g();
                    e3.a aVar2 = (e3.a) tVar.f7035c;
                    aVar = new j0.a(aVar2.d(), aVar2.b(), aVar2.c(), aVar2.a());
                }
                androidx.lifecycle.b0 b0Var = (androidx.lifecycle.b0) tVar.f7036d;
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    b0Var.h(aVar);
                } else {
                    b0Var.i(aVar);
                }
                ((o1) tVar.e).B();
                ((l) tVar.f7034b).p();
            }
        }
        e0.i iVar = this.f8187k;
        if (iVar.P != z3) {
            iVar.P = z3;
        }
        m1 m1Var = this.f8186j;
        int i10 = m1Var.e;
        if (m1Var.f8220d != z3) {
            m1Var.f8220d = z3;
            if (!z3) {
                if (m1Var.f8222g) {
                    m1Var.f8222g = false;
                    l lVar2 = m1Var.f8217a;
                    lVar2.f8194r = 0;
                    f0.q0 q0Var2 = new f0.q0();
                    q0Var2.P = lVar2.f8199w;
                    q0Var2.Q = true;
                    f0.o1 m11 = f0.o1.m();
                    m11.t(r.b.K(CaptureRequest.CONTROL_AE_MODE), Integer.valueOf(k(lVar2.e, 1)));
                    m11.t(r.b.K(CaptureRequest.FLASH_MODE), 0);
                    q0Var2.e(new r0(26, t1.g(m11)));
                    lVar2.o(Collections.singletonList(q0Var2.f()));
                    lVar2.p();
                    m1Var.getClass();
                    androidx.lifecycle.b0 b0Var2 = m1Var.f8218b;
                    Integer valueOf = Integer.valueOf(1 ^ 1);
                    if (f2.a.E()) {
                        b0Var2.h(valueOf);
                    } else {
                        b0Var2.i(valueOf);
                    }
                    androidx.lifecycle.b0 b0Var3 = m1Var.f8219c;
                    Integer valueOf2 = Integer.valueOf(i10);
                    if (f2.a.E()) {
                        b0Var3.h(valueOf2);
                    } else {
                        b0Var3.i(valueOf2);
                    }
                }
                z4.i iVar2 = m1Var.f8221f;
                if (iVar2 != null) {
                    iVar2.b(new a7.q("Camera is not active.", 4));
                    m1Var.f8221f = null;
                }
            }
        }
        e0.i iVar3 = this.f8188l;
        if (z3 != iVar3.P) {
            iVar3.P = z3;
            if (!z3) {
                synchronized (((g.a) iVar3.Q).f3743a) {
                }
            }
        }
        y.c cVar = this.f8190n;
        cVar.f9541d.execute(new s(cVar, z3, 1));
        if (!z3) {
            ((AtomicInteger) this.f8192p.Q).set(0);
            f2.c.q("VideoUsageControl", "resetDirectly: mVideoUsage reset!");
        }
    }

    public final void n(boolean z3) {
        synchronized (this.f8187k.Q) {
            try {
                if (!z3) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(List list) {
        f0.t tVar;
        int c10;
        int b10;
        f0.t tVar2;
        b0 b0Var = this.f8182f.f8273a;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f0.r0 r0Var = (f0.r0) it.next();
            HashSet hashSet = new HashSet();
            f0.o1.m();
            ArrayList arrayList2 = new ArrayList();
            q1.a();
            hashSet.addAll(r0Var.f3271a);
            f0.o1 p5 = f0.o1.p(r0Var.f3272b);
            int i10 = r0Var.f3273c;
            arrayList2.addAll(r0Var.f3274d);
            boolean z3 = r0Var.e;
            q2 q2Var = r0Var.f3275f;
            ArrayMap arrayMap = new ArrayMap();
            for (String str : q2Var.f3267a.keySet()) {
                arrayMap.put(str, q2Var.f3267a.get(str));
            }
            q2 q2Var2 = new q2(arrayMap);
            if (r0Var.f3273c == 5 && (tVar2 = r0Var.f3276g) != null) {
                tVar = tVar2;
            } else {
                tVar = null;
            }
            if (Collections.unmodifiableList(r0Var.f3271a).isEmpty() && r0Var.e) {
                if (!hashSet.isEmpty()) {
                    f2.c.T("Camera2CameraImpl", "The capture config builder already has surface inside.");
                } else {
                    b2.s sVar = b0Var.P;
                    sVar.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    for (Map.Entry entry : ((LinkedHashMap) sVar.R).entrySet()) {
                        s2 s2Var = (s2) entry.getValue();
                        if (s2Var.f3283f && s2Var.e) {
                            arrayList3.add(((s2) entry.getValue()).f3279a);
                        }
                    }
                    Iterator it2 = Collections.unmodifiableCollection(arrayList3).iterator();
                    while (it2.hasNext()) {
                        f0.r0 r0Var2 = ((g2) it2.next()).f3194g;
                        List unmodifiableList = Collections.unmodifiableList(r0Var2.f3271a);
                        if (!unmodifiableList.isEmpty()) {
                            if (r0Var2.b() != 0 && (b10 = r0Var2.b()) != 0) {
                                p5.t(u2.E, Integer.valueOf(b10));
                            }
                            if (r0Var2.c() != 0 && (c10 = r0Var2.c()) != 0) {
                                p5.t(u2.F, Integer.valueOf(c10));
                            }
                            Iterator it3 = unmodifiableList.iterator();
                            while (it3.hasNext()) {
                                hashSet.add((f0.w0) it3.next());
                            }
                        }
                    }
                    if (hashSet.isEmpty()) {
                        f2.c.T("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList(hashSet);
            t1 g5 = t1.g(p5);
            ArrayList arrayList5 = new ArrayList(arrayList2);
            q2 q2Var3 = q2.f3266b;
            ArrayMap arrayMap2 = new ArrayMap();
            ArrayMap arrayMap3 = q2Var2.f3267a;
            for (String str2 : arrayMap3.keySet()) {
                arrayMap2.put(str2, arrayMap3.get(str2));
            }
            arrayList.add(new f0.r0(arrayList4, g5, i10, arrayList5, z3, new q2(arrayMap2), tVar));
        }
        b0Var.w("Issue capture request", null);
        b0Var.f8057a0.j(arrayList);
    }

    public final long p() {
        this.f8200x = this.f8198v.getAndIncrement();
        this.f8182f.f8273a.M();
        return this.f8200x;
    }

    @Override // f0.z
    public final void e(z.p0 p0Var) {
    }
}
