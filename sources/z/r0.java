package z;

import android.util.Log;
import android.util.Pair;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import b1.e2;
import f0.b2;
import f0.c2;
import f0.t1;
import f0.u2;
import f0.x2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r0 extends p1 {

    /* renamed from: y, reason: collision with root package name */
    public static final o0 f10534y = new Object();

    /* renamed from: p, reason: collision with root package name */
    public final int f10535p;

    /* renamed from: q, reason: collision with root package name */
    public final AtomicReference f10536q;

    /* renamed from: r, reason: collision with root package name */
    public final int f10537r;

    /* renamed from: s, reason: collision with root package name */
    public final j0.i f10538s;

    /* renamed from: t, reason: collision with root package name */
    public b2 f10539t;

    /* renamed from: u, reason: collision with root package name */
    public e2 f10540u;

    /* renamed from: v, reason: collision with root package name */
    public e0.j f10541v;

    /* renamed from: w, reason: collision with root package name */
    public c2 f10542w;

    /* renamed from: x, reason: collision with root package name */
    public final t6.e f10543x;

    public r0(f0.c1 c1Var) {
        super(c1Var);
        this.f10536q = new AtomicReference(null);
        this.f10537r = -1;
        this.f10543x = new t6.e(this);
        f0.c1 c1Var2 = (f0.c1) this.f10525g;
        f0.g gVar = f0.c1.Q;
        if (c1Var2.a(gVar)) {
            this.f10535p = ((Integer) c1Var2.b(gVar)).intValue();
        } else {
            this.f10535p = 1;
        }
        ((Integer) c1Var2.i(f0.c1.W, 0)).getClass();
        this.f10538s = new j0.i((p0) c1Var2.i(f0.c1.X, null));
    }

    public static boolean F(List list, int i10) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) ((Pair) it.next()).first).equals(Integer.valueOf(i10))) {
                return true;
            }
        }
        return false;
    }

    public final void C(boolean z3) {
        e0.j jVar;
        Log.d("ImageCapture", "clearPipeline");
        f2.a.e();
        c2 c2Var = this.f10542w;
        if (c2Var != null) {
            c2Var.b();
            this.f10542w = null;
        }
        e2 e2Var = this.f10540u;
        if (e2Var != null) {
            e2Var.g();
            this.f10540u = null;
        }
        if (!z3 && (jVar = this.f10541v) != null) {
            jVar.a();
            this.f10541v = null;
        }
        d().g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0168 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00b9  */
    /* JADX WARN: Type inference failed for: r6v18, types: [b1.e2, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final f0.b2 D(java.lang.String r21, f0.c1 r22, f0.l r23) {
        /*
            Method dump skipped, instructions count: 1129
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z.r0.D(java.lang.String, f0.c1, f0.l):f0.b2");
    }

    public final int E() {
        int i10;
        synchronized (this.f10536q) {
            i10 = this.f10537r;
            if (i10 == -1) {
                i10 = ((Integer) ((f0.c1) this.f10525g).i(f0.c1.R, 2)).intValue();
            }
        }
        return i10;
    }

    @Override // z.p1
    public final u2 f(boolean z3, x2 x2Var) {
        f10534y.getClass();
        f0.c1 c1Var = o0.f10516a;
        f0.t0 a10 = x2Var.a(c1Var.n(), this.f10535p);
        if (z3) {
            a10 = f0.t0.s(a10, c1Var);
        }
        if (a10 == null) {
            return null;
        }
        return new f0.c1(t1.g(l(a10).f7831b));
    }

    @Override // z.p1
    public final Set k() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    @Override // z.p1
    public final r.a l(f0.t0 t0Var) {
        return new r.a(f0.o1.p(t0Var), 5);
    }

    @Override // z.p1
    public final void q() {
        int i10;
        f2.c.j("Attached camera cannot be null", c());
        if (E() == 3) {
            f0.c0 c10 = c();
            if (c10 != null) {
                i10 = c10.b().f();
            } else {
                i10 = -1;
            }
            if (i10 != 0) {
                throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
            }
        }
    }

    @Override // z.p1
    public final void r() {
        f2.c.q("ImageCapture", "onCameraControlReady");
        synchronized (this.f10536q) {
            try {
                if (this.f10536q.get() == null) {
                    d().f(E());
                }
            } finally {
            }
        }
        d().e(this.f10538s);
    }

    @Override // z.p1
    public final u2 s(f0.a0 a0Var, r.a aVar) {
        int i10 = 35;
        HashSet<a0.b> hashSet = this.f10524f;
        boolean z3 = false;
        if (hashSet != null) {
            int i11 = 0;
            for (a0.b bVar : hashSet) {
                if (bVar instanceof c0.d) {
                    i11 = ((c0.d) bVar).f1181a;
                }
            }
            ((f0.o1) aVar.a()).t(f0.c1.T, Integer.valueOf(i11));
        }
        if (a0Var.n().g(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            f0.t0 a10 = aVar.a();
            f0.g gVar = f0.c1.V;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(((t1) a10).i(gVar, bool2))) {
                f2.c.T("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                f2.c.I("ImageCapture", "Requesting software JPEG due to device quirk.");
                ((f0.o1) aVar.a()).t(gVar, bool2);
            }
        }
        f0.t0 a11 = aVar.a();
        Boolean bool3 = Boolean.TRUE;
        f0.g gVar2 = f0.c1.V;
        Boolean bool4 = Boolean.FALSE;
        t1 t1Var = (t1) a11;
        if (bool3.equals(t1Var.i(gVar2, bool4))) {
            if (c() != null) {
                c().r().o();
            }
            Integer num = (Integer) t1Var.i(f0.c1.S, null);
            if (num != null && num.intValue() != 256) {
                f2.c.T("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            } else {
                z3 = true;
            }
            if (!z3) {
                f2.c.T("ImageCapture", "Unable to support software JPEG. Disabling.");
                ((f0.o1) a11).t(gVar2, bool4);
            }
        }
        Integer num2 = (Integer) ((t1) aVar.a()).i(f0.c1.S, null);
        if (num2 != null) {
            if (c() != null) {
                c().r().o();
            }
            f0.n1 a12 = aVar.a();
            f0.g gVar3 = f0.d1.f3140g;
            if (!z3) {
                i10 = num2.intValue();
            }
            ((f0.o1) a12).t(gVar3, Integer.valueOf(i10));
        } else {
            f0.t0 a13 = aVar.a();
            f0.g gVar4 = f0.c1.T;
            if (Objects.equals(((t1) a13).i(gVar4, null), 2)) {
                ((f0.o1) aVar.a()).t(f0.d1.f3140g, 32);
            } else if (Objects.equals(((t1) aVar.a()).i(gVar4, null), 3)) {
                ((f0.o1) aVar.a()).t(f0.d1.f3140g, 32);
                ((f0.o1) aVar.a()).t(f0.d1.f3141h, 256);
            } else if (Objects.equals(((t1) aVar.a()).i(gVar4, null), 1)) {
                ((f0.o1) aVar.a()).t(f0.d1.f3140g, 4101);
                ((f0.o1) aVar.a()).t(f0.d1.f3142i, w.f10564c);
            } else if (z3) {
                ((f0.o1) aVar.a()).t(f0.d1.f3140g, 35);
            } else {
                List list = (List) ((t1) aVar.a()).i(f0.e1.f3160q, null);
                if (list == null) {
                    ((f0.o1) aVar.a()).t(f0.d1.f3140g, 256);
                } else if (F(list, 256)) {
                    ((f0.o1) aVar.a()).t(f0.d1.f3140g, 256);
                } else if (F(list, 35)) {
                    ((f0.o1) aVar.a()).t(f0.d1.f3140g, 35);
                }
            }
        }
        return aVar.d();
    }

    public final String toString() {
        return "ImageCapture:".concat(g());
    }

    @Override // z.p1
    public final void u() {
        j0.i iVar = this.f10538s;
        iVar.b();
        iVar.a();
        e0.j jVar = this.f10541v;
        if (jVar != null) {
            jVar.a();
        }
    }

    @Override // z.p1
    public final f0.l v(f0.t0 t0Var) {
        this.f10539t.a(t0Var);
        Object[] objArr = {this.f10539t.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        B(Collections.unmodifiableList(arrayList));
        f0.k b10 = this.f10526h.b();
        b10.f3217f = t0Var;
        return b10.a();
    }

    @Override // z.p1
    public final f0.l w(f0.l lVar, f0.l lVar2) {
        f2.c.q("ImageCapture", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + lVar + ", secondaryStreamSpec " + lVar2);
        b2 D = D(e(), (f0.c1) this.f10525g, lVar);
        this.f10539t = D;
        Object[] objArr = {D.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        B(Collections.unmodifiableList(arrayList));
        this.f10522c = 1;
        p();
        return lVar;
    }

    @Override // z.p1
    public final void x() {
        j0.i iVar = this.f10538s;
        iVar.b();
        iVar.a();
        e0.j jVar = this.f10541v;
        if (jVar != null) {
            jVar.a();
        }
        C(false);
        d().e(null);
    }
}
