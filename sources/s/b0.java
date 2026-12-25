package s;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import f0.f2;
import f0.g2;
import f0.j2;
import f0.m2;
import f0.o2;
import f0.s1;
import f0.s2;
import f0.u2;
import f0.w2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 implements f0.c0 {
    public volatile int A0 = 3;
    public final b2.s P;
    public final t.d Q;
    public final h0.k R;
    public final h0.e S;
    public final a8.u0 T;
    public final l0.a U;
    public final l V;
    public final a0 W;
    public final c0 X;
    public CameraDevice Y;
    public int Z;

    /* renamed from: a0, reason: collision with root package name */
    public t0 f8057a0;

    /* renamed from: b0, reason: collision with root package name */
    public final AtomicInteger f8058b0;

    /* renamed from: c0, reason: collision with root package name */
    public q6.a f8059c0;

    /* renamed from: d0, reason: collision with root package name */
    public z4.i f8060d0;

    /* renamed from: e0, reason: collision with root package name */
    public final LinkedHashMap f8061e0;

    /* renamed from: f0, reason: collision with root package name */
    public int f8062f0;

    /* renamed from: g0, reason: collision with root package name */
    public final v f8063g0;

    /* renamed from: h0, reason: collision with root package name */
    public final x.a f8064h0;

    /* renamed from: i0, reason: collision with root package name */
    public final f0.l0 f8065i0;

    /* renamed from: j0, reason: collision with root package name */
    public final z.u f8066j0;

    /* renamed from: k0, reason: collision with root package name */
    public final boolean f8067k0;

    /* renamed from: l0, reason: collision with root package name */
    public final boolean f8068l0;

    /* renamed from: m0, reason: collision with root package name */
    public boolean f8069m0;

    /* renamed from: n0, reason: collision with root package name */
    public boolean f8070n0;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f8071o0;

    /* renamed from: p0, reason: collision with root package name */
    public b1 f8072p0;

    /* renamed from: q0, reason: collision with root package name */
    public final b1 f8073q0;

    /* renamed from: r0, reason: collision with root package name */
    public final b1 f8074r0;

    /* renamed from: s0, reason: collision with root package name */
    public final HashSet f8075s0;

    /* renamed from: t0, reason: collision with root package name */
    public f0.u f8076t0;

    /* renamed from: u0, reason: collision with root package name */
    public final Object f8077u0;
    public boolean v0;

    /* renamed from: w0, reason: collision with root package name */
    public final u0 f8078w0;

    /* renamed from: x0, reason: collision with root package name */
    public final r0 f8079x0;

    /* renamed from: y0, reason: collision with root package name */
    public final g1 f8080y0;

    /* renamed from: z0, reason: collision with root package name */
    public final l0.a f8081z0;

    public b0(Context context, t.d dVar, String str, c0 c0Var, x.a aVar, f0.l0 l0Var, Executor executor, Handler handler, u0 u0Var, long j7, z.u uVar) {
        androidx.lifecycle.a0 a0Var;
        a8.u0 u0Var2 = new a8.u0(5, (byte) 0);
        this.T = u0Var2;
        this.Z = 0;
        this.f8058b0 = new AtomicInteger(0);
        this.f8061e0 = new LinkedHashMap();
        this.f8062f0 = 0;
        this.f8069m0 = false;
        this.f8070n0 = false;
        this.f8071o0 = true;
        this.f8075s0 = new HashSet();
        this.f8076t0 = f0.x.f3311a;
        this.f8077u0 = new Object();
        this.v0 = false;
        this.f8081z0 = new l0.a(this);
        this.Q = dVar;
        this.f8064h0 = aVar;
        this.f8065i0 = l0Var;
        h0.e eVar = new h0.e(handler);
        this.S = eVar;
        h0.k kVar = new h0.k(executor);
        this.R = kVar;
        this.W = new a0(this, kVar, eVar, j7);
        this.P = new b2.s(str);
        ((androidx.lifecycle.b0) u0Var2.R).i(new f0.m1(f0.b0.S));
        l0.a aVar2 = new l0.a(l0Var);
        this.U = aVar2;
        b1 b1Var = new b1(kVar);
        this.f8073q0 = b1Var;
        this.f8078w0 = u0Var;
        this.f8066j0 = uVar;
        try {
            t.b a10 = dVar.a(str);
            l lVar = new l(a10, eVar, kVar, new w(this), c0Var.f8098h);
            this.V = lVar;
            this.X = c0Var;
            c0Var.a(lVar);
            androidx.lifecycle.b0 b0Var = (androidx.lifecycle.b0) aVar2.R;
            g0.e eVar2 = c0Var.f8096f;
            eVar2.getClass();
            s8.j.f("liveDataSource", b0Var);
            androidx.lifecycle.z zVar = eVar2.f3775o;
            if (zVar != null && (a0Var = (androidx.lifecycle.a0) eVar2.f3772l.b(zVar)) != null) {
                a0Var.b();
            }
            eVar2.f3775o = b0Var;
            f2.a.I(new a3.d(11, eVar2, b0Var));
            this.f8079x0 = r0.G(a10);
            this.f8057a0 = C();
            this.f8074r0 = new b1(handler, c0Var.f8098h, v.a.f8981a, eVar, kVar, b1Var);
            com.oxprobabillity.hardtack.i1 i1Var = c0Var.f8098h;
            this.f8067k0 = i1Var.g(LegacyCameraOutputConfigNullPointerQuirk.class) || i1Var.g(CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.class);
            this.f8068l0 = c0Var.f8098h.g(LegacyCameraSurfaceCleanupQuirk.class);
            v vVar = new v(this, str);
            this.f8063g0 = vVar;
            w wVar = new w(this);
            synchronized (l0Var.f3232b) {
                f2.c.m("Camera is already registered: " + this, !l0Var.e.containsKey(this));
                l0Var.e.put(this, new f0.k0(kVar, wVar, vVar));
            }
            ((CameraManager) dVar.f8546a.f7591a).registerAvailabilityCallback(kVar, vVar);
            this.f8080y0 = new g1(context, str, dVar, new e0.g(27), b0.b.f559a);
        } catch (t.a e) {
            throw new Exception(e);
        }
    }

    public static String A(z.p1 p1Var) {
        return p1Var.g() + p1Var.hashCode();
    }

    public static String y(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                return "UNKNOWN ERROR";
                            }
                            return "ERROR_CAMERA_SERVICE";
                        }
                        return "ERROR_CAMERA_DEVICE";
                    }
                    return "ERROR_CAMERA_DISABLED";
                }
                return "ERROR_MAX_CAMERAS_IN_USE";
            }
            return "ERROR_CAMERA_IN_USE";
        }
        return "ERROR_NONE";
    }

    public static String z(b1 b1Var) {
        StringBuilder sb2 = new StringBuilder("MeteringRepeating");
        b1Var.getClass();
        sb2.append(b1Var.hashCode());
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean B(b1 b1Var) {
        int i10;
        int i11;
        boolean z3;
        z.u uVar;
        b1Var.getClass();
        ArrayList arrayList = new ArrayList();
        synchronized (this.f8077u0) {
            try {
                i10 = 0;
                if (this.f8064h0.b() == 2) {
                    i11 = 1;
                } else {
                    i11 = 0;
                }
            } finally {
            }
        }
        b2.s sVar = this.P;
        sVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) sVar.R).entrySet()) {
            if (((s2) entry.getValue()).e) {
                arrayList2.add((s2) entry.getValue());
            }
        }
        for (s2 s2Var : Collections.unmodifiableCollection(arrayList2)) {
            List list = s2Var.f3282d;
            if (list == null || list.get(i10) != w2.U) {
                if (s2Var.f3281c == null || s2Var.f3282d == null) {
                    z3 = true;
                    f2.c.T("Camera2CameraImpl", "Invalid stream spec or capture types in " + s2Var);
                    break;
                }
                g2 g2Var = s2Var.f3279a;
                u2 u2Var = s2Var.f3280b;
                for (f0.w0 w0Var : g2Var.b()) {
                    g1 g1Var = this.f8080y0;
                    int u10 = u2Var.u();
                    Size size = w0Var.f3305h;
                    j2 j7 = u2Var.j();
                    f0.m l10 = g1Var.l(u10);
                    m2 m2Var = m2.Q;
                    j2 j2Var = o2.e;
                    o2 B = a.a.B(u10, size, l10, i11, m2Var, j7);
                    int u11 = u2Var.u();
                    Size size2 = w0Var.f3305h;
                    f0.l lVar = s2Var.f3281c;
                    z.w wVar = lVar.f3227c;
                    List list2 = s2Var.f3282d;
                    f0.t0 t0Var = lVar.f3229f;
                    int i12 = lVar.f3228d;
                    Range range = lVar.e;
                    Boolean bool = (Boolean) u2Var.i(u2.A, Boolean.FALSE);
                    Objects.requireNonNull(bool);
                    arrayList.add(new f0.e(B, u11, size2, wVar, list2, t0Var, i12, range, bool.booleanValue()));
                    i10 = i10;
                }
            }
        }
        boolean z10 = i10;
        z3 = true;
        HashMap hashMap = new HashMap();
        hashMap.put((a1) b1Var.f8085d, Collections.singletonList((Size) b1Var.e));
        try {
            this.f8080y0.j(i11, arrayList, hashMap, false, false, false);
            w("Surface combination with metering repeating supported!", null);
            uVar = this.f8066j0;
        } catch (IllegalArgumentException e) {
            w("Surface combination with metering repeating  not supported!", e);
        }
        if (uVar == null || ((Boolean) uVar.P.i(z.u.f10563b0, Boolean.TRUE)).booleanValue()) {
            return z10;
        }
        return z3;
    }

    public final t0 C() {
        t0 t0Var;
        synchronized (this.f8077u0) {
            try {
                z.u uVar = this.f8066j0;
                if (uVar != null) {
                    f0.g gVar = y.e.f9544a;
                    if (uVar.P.i(y.e.f9544a, null) != null) {
                        throw new ClassCastException();
                    }
                }
                t0Var = new t0(this.f8079x0, this.X.f8098h, false);
            } catch (Throwable th) {
                throw th;
            }
        }
        return t0Var;
    }

    public final void D(boolean z3) {
        if (!z3) {
            this.W.e.Q = -1L;
        }
        this.W.a();
        this.f8081z0.r();
        w("Opening camera.", null);
        G(9);
        try {
            t.d dVar = this.Q;
            String str = this.X.f8092a;
            h0.k kVar = this.R;
            CameraDevice.StateCallback v10 = v();
            t.e eVar = dVar.f8546a;
            eVar.getClass();
            try {
                ((CameraManager) eVar.f7591a).openCamera(str, kVar, v10);
            } catch (CameraAccessException e) {
                throw new t.a(e);
            }
        } catch (SecurityException e10) {
            w("Unable to open camera due to " + e10.getMessage(), null);
            G(8);
            this.W.b();
        } catch (RuntimeException e11) {
            w("Unexpected error occurred when opening camera.", e11);
            H(5, new z.e(6, null), true);
        } catch (t.a e12) {
            w("Unable to open camera due to " + e12.getMessage(), null);
            if (e12.P != 10001) {
                l0.a aVar = this.f8081z0;
                if (((b0) aVar.R).A0 != 9) {
                    ((b0) aVar.R).w("Don't need the onError timeout handler.", null);
                    return;
                }
                ((b0) aVar.R).w("Camera waiting for onError.", null);
                aVar.r();
                aVar.Q = new a8.u0(aVar);
                return;
            }
            H(3, new z.e(7, e12), true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x013e, code lost:
    
        f2.c.q("StreamUseCaseUtil", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E() {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.b0.E():void");
    }

    public final void F() {
        boolean z3;
        g2 g2Var;
        List unmodifiableList;
        if (this.f8057a0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        f2.c.m(null, z3);
        w("Resetting Capture Session", null);
        t0 t0Var = this.f8057a0;
        synchronized (t0Var.f8237a) {
            g2Var = t0Var.f8241f;
        }
        synchronized (t0Var.f8237a) {
            unmodifiableList = Collections.unmodifiableList(t0Var.f8238b);
        }
        t0 C = C();
        this.f8057a0 = C;
        C.n(g2Var);
        this.f8057a0.j(unmodifiableList);
        if (y.h(this.A0) != 9) {
            w("Skipping Capture Session state check due to current camera state: " + y.i(this.A0) + " and previous session status: " + t0Var.h(), null);
        } else if (this.f8067k0 && t0Var.h()) {
            w("Close camera before creating new session", null);
            G(7);
        }
        if (this.f8068l0 && t0Var.h()) {
            w("ConfigAndClose is required when close the camera.", null);
            this.f8069m0 = true;
        }
        t0Var.b();
        q6.a m10 = t0Var.m();
        w("Releasing session in state ".concat(y.g(this.A0)), null);
        this.f8061e0.put(t0Var, m10);
        int i10 = 0;
        m10.a(new i0.h(i10, m10, new u(this, t0Var, i10)), f2.g.w());
    }

    public final void G(int i10) {
        H(i10, null, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H(int r10, z.e r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.b0.H(int, z.e, boolean):void");
    }

    public final ArrayList I(ArrayList arrayList) {
        g2 g2Var;
        Size size;
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj = arrayList.get(i10);
            i10++;
            z.p1 p1Var = (z.p1) obj;
            boolean z3 = this.f8071o0;
            String A = A(p1Var);
            Class<?> cls = p1Var.getClass();
            if (z3) {
                g2Var = p1Var.f10532n;
            } else {
                g2Var = p1Var.f10533o;
            }
            g2 g2Var2 = g2Var;
            u2 u2Var = p1Var.f10525g;
            f0.l lVar = p1Var.f10526h;
            ArrayList arrayList3 = null;
            if (lVar != null) {
                size = lVar.f3225a;
            } else {
                size = null;
            }
            if (p1Var.c() != null) {
                arrayList3 = r0.d.G(p1Var);
            }
            arrayList2.add(new b(A, cls, g2Var2, u2Var, size, lVar, arrayList3));
        }
        return arrayList2;
    }

    public final void J(ArrayList arrayList) {
        boolean z3;
        boolean z10;
        s2 s2Var;
        Size size;
        boolean isEmpty = this.P.j().isEmpty();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        Rational rational = null;
        int i10 = 0;
        while (i10 < size2) {
            Object obj = arrayList.get(i10);
            i10++;
            b bVar = (b) obj;
            if (!this.P.n(bVar.f8051a)) {
                b2.s sVar = this.P;
                String str = bVar.f8051a;
                g2 g2Var = bVar.f8053c;
                u2 u2Var = bVar.f8054d;
                f0.l lVar = bVar.f8055f;
                List list = bVar.f8056g;
                LinkedHashMap linkedHashMap = (LinkedHashMap) sVar.R;
                s2 s2Var2 = (s2) linkedHashMap.get(str);
                if (s2Var2 == null) {
                    s2Var = new s2(g2Var, u2Var, lVar, list);
                    linkedHashMap.put(str, s2Var);
                } else {
                    s2Var = s2Var2;
                }
                s2Var.e = true;
                sVar.I(str, g2Var, u2Var, lVar, list);
                arrayList2.add(bVar.f8051a);
                if (bVar.f8052b == z.e1.class && (size = bVar.e) != null) {
                    rational = new Rational(size.getWidth(), size.getHeight());
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            w("Use cases [" + TextUtils.join(", ", arrayList2) + "] now ATTACHED", null);
            if (isEmpty) {
                z3 = true;
                this.V.m(true);
                l lVar2 = this.V;
                synchronized (lVar2.f8181d) {
                    lVar2.f8193q++;
                }
            } else {
                z3 = true;
            }
            s();
            O();
            N();
            M();
            F();
            if (this.A0 == 10) {
                E();
            } else {
                int h6 = y.h(this.A0);
                if (h6 != 2 && h6 != 3 && h6 != 4) {
                    if (h6 != 5) {
                        w("open() ignored due to being in state: ".concat(y.i(this.A0)), null);
                    } else {
                        G(8);
                        if (!this.f8061e0.isEmpty() && !this.f8070n0 && this.Z == 0) {
                            if (this.Y != null) {
                                z10 = z3;
                            } else {
                                z10 = false;
                            }
                            f2.c.m("Camera Device should be open if session close is not complete", z10);
                            G(10);
                            E();
                        }
                    }
                } else {
                    K(false);
                }
            }
            if (rational != null) {
                this.V.f8184h.getClass();
            }
        }
    }

    public final void K(boolean z3) {
        w("Attempting to force open the camera.", null);
        if (!this.f8065i0.d(this)) {
            w("No cameras available. Waiting for available camera before opening camera.", null);
            G(4);
        } else {
            D(z3);
        }
    }

    public final void L(boolean z3) {
        w("Attempting to open the camera.", null);
        if (this.f8063g0.f8264b && this.f8065i0.d(this)) {
            D(z3);
        } else {
            w("No cameras available. Waiting for available camera before opening camera.", null);
            G(4);
        }
    }

    public final void M() {
        f2 h6 = this.P.h();
        boolean c10 = h6.c();
        l lVar = this.V;
        if (c10) {
            int i10 = h6.b().f3194g.f3273c;
            lVar.f8199w = i10;
            lVar.f8184h.f8269c = i10;
            lVar.f8191o.getClass();
            h6.a(lVar.j());
            this.f8057a0.n(h6.b());
            return;
        }
        lVar.f8199w = 1;
        lVar.f8184h.f8269c = 1;
        lVar.f8191o.getClass();
        this.f8057a0.n(lVar.j());
    }

    public final void N() {
        if (e0.i.a(this.X.f8093b)) {
            f2 h6 = this.P.h();
            if (h6.c()) {
                int intValue = ((Integer) h6.b().f3194g.a().getUpper()).intValue();
                l lVar = this.V;
                if (intValue > 30) {
                    lVar.n(true);
                } else {
                    lVar.n(false);
                }
            }
        }
    }

    public final void O() {
        Iterator it = this.P.k().iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= ((Boolean) ((u2) it.next()).i(u2.B, Boolean.FALSE)).booleanValue();
        }
        p1 p1Var = this.V.f8189m;
        if (p1Var.f8228d != z3 && z3) {
            p1Var.b();
        }
        p1Var.f8228d = z3;
    }

    @Override // f0.c0
    public final q6.a a() {
        return f2.a.o(new o(this, 4));
    }

    @Override // f0.c0
    public final s1 c() {
        return this.T;
    }

    @Override // f0.c0
    public final void d(f0.u uVar) {
        if (uVar == null) {
            uVar = f0.x.f3311a;
        }
        uVar.o();
        this.f8076t0 = uVar;
        synchronized (this.f8077u0) {
        }
    }

    @Override // f0.c0
    public final void e(boolean z3) {
        this.R.execute(new s(this, z3, 0));
    }

    @Override // z.o1
    public final void f(z.p1 p1Var) {
        g2 g2Var;
        ArrayList G;
        String A = A(p1Var);
        if (this.f8071o0) {
            g2Var = p1Var.f10532n;
        } else {
            g2Var = p1Var.f10533o;
        }
        g2 g2Var2 = g2Var;
        u2 u2Var = p1Var.f10525g;
        f0.l lVar = p1Var.f10526h;
        if (p1Var.c() == null) {
            G = null;
        } else {
            G = r0.d.G(p1Var);
        }
        this.R.execute(new r(this, A, g2Var2, u2Var, lVar, G, 0));
    }

    @Override // z.o1
    public final void g(z.p1 p1Var) {
        this.R.execute(new a3.d(24, this, A(p1Var)));
    }

    @Override // f0.c0
    public final void h(Collection collection) {
        l lVar = this.V;
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        synchronized (lVar.f8181d) {
            lVar.f8193q++;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        HashSet hashSet = this.f8075s0;
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            z.p1 p1Var = (z.p1) obj;
            String A = A(p1Var);
            if (!hashSet.contains(A)) {
                hashSet.add(A);
                p1Var.t();
                p1Var.r();
            }
        }
        try {
            this.R.execute(new q(this, new ArrayList(I(arrayList)), 0));
        } catch (RejectedExecutionException e) {
            w("Unable to attach use cases.", e);
            lVar.i();
        }
    }

    @Override // f0.c0
    public final void j(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList3 = new ArrayList(I(arrayList2));
        ArrayList arrayList4 = new ArrayList(arrayList2);
        int size = arrayList4.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList4.get(i10);
            i10++;
            z.p1 p1Var = (z.p1) obj;
            String A = A(p1Var);
            HashSet hashSet = this.f8075s0;
            if (hashSet.contains(A)) {
                p1Var.u();
                hashSet.remove(A);
            }
        }
        this.R.execute(new q(this, arrayList3, 1));
    }

    @Override // f0.c0
    public final void k() {
        this.R.execute(new n(this, 1));
    }

    @Override // z.o1
    public final void m(z.p1 p1Var) {
        g2 g2Var;
        ArrayList G;
        String A = A(p1Var);
        if (this.f8071o0) {
            g2Var = p1Var.f10532n;
        } else {
            g2Var = p1Var.f10533o;
        }
        g2 g2Var2 = g2Var;
        u2 u2Var = p1Var.f10525g;
        f0.l lVar = p1Var.f10526h;
        if (p1Var.c() == null) {
            G = null;
        } else {
            G = r0.d.G(p1Var);
        }
        this.R.execute(new r(this, A, g2Var2, u2Var, lVar, G, 1));
    }

    @Override // f0.c0
    public final void n(boolean z3) {
        this.f8071o0 = z3;
    }

    @Override // f0.c0
    public final f0.a0 o() {
        return this.X;
    }

    @Override // z.o1
    public final void p(z.p1 p1Var) {
        g2 g2Var;
        ArrayList G;
        if (this.f8071o0) {
            g2Var = p1Var.f10532n;
        } else {
            g2Var = p1Var.f10533o;
        }
        g2 g2Var2 = g2Var;
        u2 u2Var = p1Var.f10525g;
        f0.l lVar = p1Var.f10526h;
        if (p1Var.c() == null) {
            G = null;
        } else {
            G = r0.d.G(p1Var);
        }
        this.R.execute(new r(this, A(p1Var), g2Var2, u2Var, lVar, G, 2));
    }

    @Override // f0.c0
    public final f0.z q() {
        return this.V;
    }

    @Override // f0.c0
    public final f0.u r() {
        return this.f8076t0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00be, code lost:
    
        if (r0 == false) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s() {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.b0.s():void");
    }

    public final void t() {
        boolean z3;
        ArrayList arrayList;
        int intValue;
        int i10 = 0;
        if (this.A0 != 6 && this.A0 != 2 && (this.A0 != 8 || this.Z == 0)) {
            z3 = false;
        } else {
            z3 = true;
        }
        f2.c.m("closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + y.i(this.A0) + " (error: " + y(this.Z) + ")", z3);
        F();
        t0 t0Var = this.f8057a0;
        synchronized (t0Var.f8237a) {
            try {
                if (!t0Var.f8238b.isEmpty()) {
                    arrayList = new ArrayList(t0Var.f8238b);
                    t0Var.f8238b.clear();
                } else {
                    arrayList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                f0.r0 r0Var = (f0.r0) obj;
                for (f0.n nVar : r0Var.f3274d) {
                    Object obj2 = r0Var.f3275f.f3267a.get("CAPTURE_CONFIG_ID_KEY");
                    if (obj2 == null) {
                        intValue = -1;
                    } else {
                        intValue = ((Integer) obj2).intValue();
                    }
                    nVar.a(intValue);
                }
            }
        }
    }

    public final String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.X.f8092a);
    }

    public final void u() {
        boolean z3;
        if (this.A0 != 2 && this.A0 != 6) {
            z3 = false;
        } else {
            z3 = true;
        }
        f2.c.m(null, z3);
        f2.c.m(null, this.f8061e0.isEmpty());
        if (!this.f8069m0) {
            x();
            return;
        }
        if (this.f8070n0) {
            w("Ignored since configAndClose is processing", null);
            return;
        }
        if (!this.f8063g0.f8264b) {
            this.f8069m0 = false;
            x();
            w("Ignore configAndClose and finish the close flow directly since camera is unavailable.", null);
        } else {
            w("Open camera to configAndClose", null);
            z4.l o10 = f2.a.o(new o(this, 0));
            this.f8070n0 = true;
            o10.Q.a(new n(this, 0), this.R);
        }
    }

    public final CameraDevice.StateCallback v() {
        ArrayList arrayList = new ArrayList(this.P.i().b().f3191c);
        arrayList.add((m0) this.f8073q0.f8087g);
        arrayList.add(this.W);
        return f2.h.K(arrayList);
    }

    public final void w(String str, Throwable th) {
        f2.c.r("Camera2CameraImpl", "{" + toString() + "} " + str, th);
    }

    public final void x() {
        boolean z3;
        if (this.A0 != 2 && this.A0 != 6) {
            z3 = false;
        } else {
            z3 = true;
        }
        f2.c.m(null, z3);
        f2.c.m(null, this.f8061e0.isEmpty());
        this.Y = null;
        if (this.A0 == 6) {
            G(3);
            return;
        }
        ((CameraManager) this.Q.f8546a.f7591a).unregisterAvailabilityCallback(this.f8063g0);
        G(1);
        z4.i iVar = this.f8060d0;
        if (iVar != null) {
            iVar.a(null);
            this.f8060d0 = null;
        }
    }
}
