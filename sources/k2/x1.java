package k2;

import android.util.Log;
import com.oxprobabillity.hardtack.zl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x1 extends w {

    /* renamed from: a, reason: collision with root package name */
    public final e f5694a;

    /* renamed from: b, reason: collision with root package name */
    public final a8.u0 f5695b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f5696c;

    /* renamed from: d, reason: collision with root package name */
    public d9.b1 f5697d;
    public Throwable e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f5698f;

    /* renamed from: g, reason: collision with root package name */
    public Object f5699g;

    /* renamed from: h, reason: collision with root package name */
    public y0.i0 f5700h;

    /* renamed from: i, reason: collision with root package name */
    public final m2.e f5701i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f5702j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f5703k;

    /* renamed from: l, reason: collision with root package name */
    public final y0.h0 f5704l;

    /* renamed from: m, reason: collision with root package name */
    public final b2.s f5705m;

    /* renamed from: n, reason: collision with root package name */
    public final y0.h0 f5706n;

    /* renamed from: o, reason: collision with root package name */
    public final y0.h0 f5707o;

    /* renamed from: p, reason: collision with root package name */
    public ArrayList f5708p;

    /* renamed from: q, reason: collision with root package name */
    public LinkedHashSet f5709q;

    /* renamed from: r, reason: collision with root package name */
    public d9.k f5710r;

    /* renamed from: s, reason: collision with root package name */
    public h3.c f5711s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5712t;

    /* renamed from: u, reason: collision with root package name */
    public final g9.d0 f5713u;

    /* renamed from: v, reason: collision with root package name */
    public final a8.u0 f5714v;

    /* renamed from: w, reason: collision with root package name */
    public final d9.d1 f5715w;

    /* renamed from: x, reason: collision with root package name */
    public final h8.h f5716x;

    /* renamed from: y, reason: collision with root package name */
    public final f f5717y;

    /* renamed from: z, reason: collision with root package name */
    public static final g9.d0 f5693z = g9.u.b(q2.b.S);
    public static final AtomicReference A = new AtomicReference(Boolean.FALSE);

    public x1(h8.h hVar) {
        e eVar = new e(new u1(this, 0));
        this.f5694a = eVar;
        this.f5695b = new a8.u0(new u1(this, 1));
        this.f5696c = new Object();
        this.f5698f = new ArrayList();
        this.f5700h = new y0.i0();
        this.f5701i = new m2.e(new z[16]);
        this.f5702j = new ArrayList();
        this.f5703k = new ArrayList();
        this.f5704l = new y0.h0();
        this.f5705m = new b2.s(26);
        this.f5706n = new y0.h0();
        this.f5707o = new y0.h0();
        this.f5713u = g9.u.b(v1.R);
        this.f5714v = new a8.u0(24, (byte) 0);
        d9.d1 d1Var = new d9.d1((d9.b1) hVar.C(d9.u.Q));
        d1Var.m(new h2.k1(7, this));
        this.f5715w = d1Var;
        this.f5716x = hVar.G(eVar).G(d1Var);
        this.f5717y = new f(9);
    }

    public static final void G(ArrayList arrayList, x1 x1Var, z zVar) {
        arrayList.clear();
        synchronized (x1Var.f5696c) {
            Iterator it = x1Var.f5703k.iterator();
            if (it.hasNext()) {
                ((y0) it.next()).getClass();
                throw null;
            }
        }
    }

    public static void w(w2.b bVar) {
        try {
            if (!(bVar.w() instanceof w2.g)) {
            } else {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        } finally {
            bVar.c();
        }
    }

    public final boolean A() {
        if (this.f5701i.R == 0 && !z() && !B() && !this.f5704l.j()) {
            return false;
        }
        return true;
    }

    public final boolean B() {
        if (!this.f5712t && (((s2.a) ((cc.a) this.f5695b.Q).f1402c).get() & 134217727) > 0) {
            return true;
        }
        return false;
    }

    public final boolean C() {
        boolean z3;
        synchronized (this.f5696c) {
            if (!this.f5700h.h() && this.f5701i.R == 0 && !z()) {
                if (!B()) {
                    z3 = false;
                }
            }
            z3 = true;
        }
        return z3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List, java.lang.Object] */
    public final List D() {
        List arrayList;
        ?? r02 = this.f5699g;
        if (r02 != 0) {
            return r02;
        }
        ArrayList arrayList2 = this.f5698f;
        if (arrayList2.isEmpty()) {
            arrayList = d8.v.P;
        } else {
            arrayList = new ArrayList(arrayList2);
        }
        this.f5699g = arrayList;
        return arrayList;
    }

    public final void E() {
        d9.j y5;
        synchronized (this.f5696c) {
            y5 = y();
            if (((v1) this.f5713u.getValue()).compareTo(v1.Q) <= 0) {
                Throwable th = this.e;
                CancellationException cancellationException = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");
                cancellationException.initCause(th);
                throw cancellationException;
            }
        }
        if (y5 != null) {
            ((d9.k) y5).q(c8.a0.f1343a);
        }
    }

    public final void F(z zVar) {
        synchronized (this.f5696c) {
            ArrayList arrayList = this.f5703k;
            if (arrayList.size() > 0) {
                ((y0) arrayList.get(0)).getClass();
                throw null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x013a, code lost:
    
        r3 = r10.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x013f, code lost:
    
        if (r4 >= r3) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0149, code lost:
    
        if (((c8.j) r10.get(r4)).Q == null) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x014b, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x014e, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x015c, code lost:
    
        if (r8 >= r4) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x015e, code lost:
    
        r11 = (c8.j) r10.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0166, code lost:
    
        if (r11.Q != null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0168, code lost:
    
        r11 = (k2.y0) r11.P;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x016f, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0172, code lost:
    
        r4 = r17.f5696c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0174, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0175, code lost:
    
        d8.t.W(r3, r17.f5703k);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x017a, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x017b, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0189, code lost:
    
        if (r8 >= r4) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x018b, code lost:
    
        r11 = r10.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0194, code lost:
    
        if (((c8.j) r11).Q == null) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0196, code lost:
    
        r3.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0199, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x019c, code lost:
    
        r10 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List H(java.util.List r18, y0.i0 r19) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.x1.H(java.util.List, y0.i0):java.util.List");
    }

    public final z I(z zVar, y0.i0 i0Var) {
        w2.b bVar;
        w2.b C;
        if (zVar.f5728k0.F || zVar.f5729l0 == 3) {
            return null;
        }
        LinkedHashSet linkedHashSet = this.f5709q;
        if (linkedHashSet == null || !linkedHashSet.contains(zVar)) {
            h2.k1 k1Var = new h2.k1(6, zVar);
            d2.d0 d0Var = new d2.d0(20, zVar, i0Var);
            w2.f j7 = w2.l.j();
            if (j7 instanceof w2.b) {
                bVar = (w2.b) j7;
            } else {
                bVar = null;
            }
            if (bVar != null && (C = bVar.C(k1Var, d0Var)) != null) {
                try {
                    w2.f j9 = C.j();
                    if (i0Var != null) {
                        try {
                            if (i0Var.h()) {
                                zl zlVar = new zl(14, i0Var, zVar);
                                r rVar = zVar.f5728k0;
                                if (rVar.F) {
                                    u.a("Preparing a composition while composing is not supported");
                                }
                                rVar.F = true;
                                try {
                                    zlVar.a();
                                    rVar.F = false;
                                } catch (Throwable th) {
                                    rVar.F = false;
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            w2.f.q(j9);
                            throw th2;
                        }
                    }
                    boolean x10 = zVar.x();
                    w2.f.q(j9);
                    if (x10) {
                        return zVar;
                    }
                } finally {
                    w(C);
                }
            } else {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
        }
        return null;
    }

    public final void J(Throwable th, z zVar) {
        if (((Boolean) A.get()).booleanValue() && !(th instanceof l)) {
            synchronized (this.f5696c) {
                try {
                    Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", th);
                    this.f5702j.clear();
                    this.f5701i.g();
                    this.f5700h = new y0.i0();
                    this.f5703k.clear();
                    this.f5704l.a();
                    this.f5706n.a();
                    this.f5711s = new h3.c(5, th);
                    if (zVar != null) {
                        L(zVar);
                    }
                    y();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        synchronized (this.f5696c) {
            Log.e("ComposeInternal", "Error was captured in composition.", th);
            h3.c cVar = this.f5711s;
            if (cVar == null) {
                this.f5711s = new h3.c(5, th);
            } else {
                throw ((Throwable) cVar.Q);
            }
        }
        throw th;
    }

    public final boolean K() {
        boolean A2;
        synchronized (this.f5696c) {
            if (this.f5700h.g()) {
                return A();
            }
            List D = D();
            m2.h hVar = new m2.h(this.f5700h);
            this.f5700h = new y0.i0();
            try {
                int size = D.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((z) D.get(i10)).y(hVar);
                    if (((v1) this.f5713u.getValue()).compareTo(v1.Q) <= 0) {
                        break;
                    }
                }
                synchronized (this.f5696c) {
                    if (y() == null) {
                        A2 = A();
                    } else {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                }
                return A2;
            } catch (Throwable th) {
                synchronized (this.f5696c) {
                    y0.i0 i0Var = this.f5700h;
                    i0Var.getClass();
                    Iterator<E> it = hVar.iterator();
                    while (it.hasNext()) {
                        i0Var.j(it.next());
                    }
                    throw th;
                }
            }
        }
    }

    public final void L(z zVar) {
        ArrayList arrayList = this.f5708p;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f5708p = arrayList;
        }
        if (!arrayList.contains(zVar)) {
            arrayList.add(zVar);
        }
        if (this.f5698f.remove(zVar)) {
            this.f5699g = null;
        }
    }

    @Override // k2.w
    public final void a(z zVar, r8.e eVar) {
        v1 v1Var;
        boolean z3;
        w2.b bVar;
        w2.b C;
        boolean z10 = zVar.f5728k0.F;
        synchronized (this.f5696c) {
            v1 v1Var2 = (v1) this.f5713u.getValue();
            v1Var = v1.Q;
            z3 = true;
            if (v1Var2.compareTo(v1Var) > 0) {
                z3 = true ^ D().contains(zVar);
            }
        }
        try {
            h2.k1 k1Var = new h2.k1(6, zVar);
            d2.d0 d0Var = new d2.d0(20, zVar, (Object) null);
            w2.f j7 = w2.l.j();
            if (j7 instanceof w2.b) {
                bVar = (w2.b) j7;
            } else {
                bVar = null;
            }
            if (bVar != null && (C = bVar.C(k1Var, d0Var)) != null) {
                try {
                    w2.f j9 = C.j();
                    try {
                        zVar.j(eVar);
                        synchronized (this.f5696c) {
                            if (((v1) this.f5713u.getValue()).compareTo(v1Var) > 0 && !D().contains(zVar)) {
                                this.f5698f.add(zVar);
                                this.f5699g = null;
                            }
                        }
                        if (!z10) {
                            w2.l.j().m();
                        }
                        try {
                            F(zVar);
                            try {
                                zVar.d();
                                zVar.f();
                                if (!z10) {
                                    w2.l.j().m();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                J(th, null);
                                return;
                            }
                        } catch (Throwable th2) {
                            J(th2, zVar);
                            return;
                        }
                    } finally {
                        w2.f.q(j9);
                    }
                } finally {
                    w(C);
                }
            }
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
        } catch (Throwable th3) {
            if (z3) {
                synchronized (this.f5696c) {
                }
            }
            J(th3, zVar);
        }
    }

    @Override // k2.w
    public final y0.i0 b(z zVar, b1.z zVar2, r8.e eVar) {
        a8.u0 u0Var = this.f5714v;
        try {
            b1.z zVar3 = zVar.f5722e0;
            zVar.f5722e0 = zVar2;
            try {
                a(zVar, eVar);
                y0.i0 i0Var = (y0.i0) u0Var.m();
                if (i0Var == null) {
                    i0Var = y0.p0.f9598a;
                    s8.j.d("null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>", i0Var);
                }
                return i0Var;
            } finally {
                zVar.f5722e0 = zVar3;
            }
        } finally {
            u0Var.K(null);
        }
    }

    @Override // k2.w
    public final boolean d() {
        return ((Boolean) A.get()).booleanValue();
    }

    @Override // k2.w
    public final boolean e() {
        return false;
    }

    @Override // k2.w
    public final boolean f() {
        return false;
    }

    @Override // k2.w
    public final long g() {
        return 1000;
    }

    @Override // k2.w
    public final v h() {
        return null;
    }

    @Override // k2.w
    public final h8.h j() {
        return this.f5716x;
    }

    @Override // k2.w
    public final boolean k() {
        return false;
    }

    @Override // k2.w
    public final void l(z zVar) {
        d9.j jVar;
        synchronized (this.f5696c) {
            if (!this.f5701i.h(zVar)) {
                this.f5701i.b(zVar);
                jVar = y();
            } else {
                jVar = null;
            }
        }
        if (jVar != null) {
            ((d9.k) jVar).q(c8.a0.f1343a);
        }
    }

    @Override // k2.w
    public final x0 m(y0 y0Var) {
        x0 x0Var;
        synchronized (this.f5696c) {
            x0Var = (x0) this.f5706n.k(y0Var);
        }
        return x0Var;
    }

    @Override // k2.w
    public final y0.i0 n(z zVar, b1.z zVar2, y0.i0 i0Var) {
        a8.u0 u0Var = this.f5714v;
        try {
            K();
            zVar.y(new m2.h(i0Var));
            b1.z zVar3 = zVar.f5722e0;
            zVar.f5722e0 = zVar2;
            try {
                z I = I(zVar, null);
                if (I != null) {
                    F(zVar);
                    I.d();
                    I.f();
                }
                y0.i0 i0Var2 = (y0.i0) u0Var.m();
                if (i0Var2 == null) {
                    i0Var2 = y0.p0.f9598a;
                    s8.j.d("null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>", i0Var2);
                }
                return i0Var2;
            } finally {
                zVar.f5722e0 = zVar3;
            }
        } finally {
            u0Var.K(null);
        }
    }

    @Override // k2.w
    public final void q(t1 t1Var) {
        a8.u0 u0Var = this.f5714v;
        y0.i0 i0Var = (y0.i0) u0Var.m();
        if (i0Var == null) {
            y0.i0 i0Var2 = y0.p0.f9598a;
            i0Var = new y0.i0();
            u0Var.K(i0Var);
        }
        i0Var.a(t1Var);
    }

    @Override // k2.w
    public final void r(z zVar) {
        synchronized (this.f5696c) {
            try {
                LinkedHashSet linkedHashSet = this.f5709q;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f5709q = linkedHashSet;
                }
                linkedHashSet.add(zVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [s2.b, java.lang.Object, k2.b1] */
    @Override // k2.w
    public final g s(a1.c0 c0Var) {
        a8.u0 u0Var = this.f5695b;
        cc.a aVar = (cc.a) u0Var.Q;
        ?? obj = new Object();
        obj.f5539a = c0Var;
        return aVar.d(obj, (zl) u0Var.S);
    }

    @Override // k2.w
    public final void v(z zVar) {
        synchronized (this.f5696c) {
            if (this.f5698f.remove(zVar)) {
                this.f5699g = null;
            }
            this.f5701i.j(zVar);
            this.f5702j.remove(zVar);
        }
    }

    public final void x() {
        synchronized (this.f5696c) {
            if (((v1) this.f5713u.getValue()).compareTo(v1.T) >= 0) {
                g9.d0 d0Var = this.f5713u;
                v1 v1Var = v1.Q;
                d0Var.getClass();
                d0Var.h(null, v1Var);
            }
        }
        this.f5715w.e(null);
    }

    public final d9.j y() {
        v1 v1Var;
        g9.d0 d0Var = this.f5713u;
        int compareTo = ((v1) d0Var.getValue()).compareTo(v1.Q);
        ArrayList arrayList = this.f5703k;
        ArrayList arrayList2 = this.f5702j;
        m2.e eVar = this.f5701i;
        if (compareTo <= 0) {
            List D = D();
            int size = D.size();
            for (int i10 = 0; i10 < size; i10++) {
            }
            this.f5698f.clear();
            this.f5699g = d8.v.P;
            this.f5700h = new y0.i0();
            eVar.g();
            arrayList2.clear();
            arrayList.clear();
            this.f5708p = null;
            d9.k kVar = this.f5710r;
            if (kVar != null) {
                kVar.t(null);
            }
            this.f5710r = null;
            this.f5711s = null;
            return null;
        }
        if (this.f5711s != null) {
            v1Var = v1.R;
        } else if (this.f5697d == null) {
            this.f5700h = new y0.i0();
            eVar.g();
            if (!z() && !B()) {
                v1Var = v1.R;
            } else {
                v1Var = v1.S;
            }
        } else if (eVar.R == 0 && !this.f5700h.h() && arrayList2.isEmpty() && arrayList.isEmpty() && !z() && !B() && !this.f5704l.j()) {
            v1Var = v1.T;
        } else {
            v1Var = v1.U;
        }
        d0Var.getClass();
        d0Var.h(null, v1Var);
        if (v1Var != v1.U) {
            return null;
        }
        d9.k kVar2 = this.f5710r;
        this.f5710r = null;
        return kVar2;
    }

    public final boolean z() {
        if (!this.f5712t && (((s2.a) ((cc.a) this.f5694a.R).f1402c).get() & 134217727) > 0) {
            return true;
        }
        return false;
    }

    @Override // k2.w
    public final void o(Set set) {
    }
}
