package j0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import b2.s;
import f0.a0;
import f0.c0;
import f0.c1;
import f0.d1;
import f0.e1;
import f0.g2;
import f0.o1;
import f0.s0;
import f0.t0;
import f0.t1;
import f0.u;
import f0.u1;
import f0.u2;
import f0.w;
import f0.w2;
import f0.x2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import z.o;
import z.o0;
import z.p1;
import z.r0;
import z.v;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g implements z.k {
    public final f0.d P;
    public final f0.d Q;
    public final x2 R;
    public final o S;
    public final x.a V;
    public final u Y;

    /* renamed from: c0, reason: collision with root package name */
    public p1 f4914c0;

    /* renamed from: d0, reason: collision with root package name */
    public r0.d f4915d0;

    /* renamed from: e0, reason: collision with root package name */
    public final v f4916e0;

    /* renamed from: f0, reason: collision with root package name */
    public final v f4917f0;

    /* renamed from: h0, reason: collision with root package name */
    public final s f4919h0;
    public final ArrayList T = new ArrayList();
    public final ArrayList U = new ArrayList();
    public List W = Collections.EMPTY_LIST;
    public Range X = f0.l.f3224h;
    public final Object Z = new Object();

    /* renamed from: a0, reason: collision with root package name */
    public boolean f4912a0 = true;

    /* renamed from: b0, reason: collision with root package name */
    public t0 f4913b0 = null;

    /* renamed from: g0, reason: collision with root package name */
    public final l0.a f4918g0 = new l0.a(0);

    public g(c0 c0Var, c0 c0Var2, f0.c cVar, f0.c cVar2, v vVar, v vVar2, x.a aVar, s sVar, x2 x2Var) {
        u uVar = cVar.f3135c;
        this.Y = uVar;
        this.P = new f0.d(c0Var, cVar);
        if (c0Var2 != null && cVar2 != null) {
            this.Q = new f0.d(c0Var2, cVar2);
        } else {
            this.Q = null;
        }
        this.f4916e0 = vVar;
        this.f4917f0 = vVar2;
        this.V = aVar;
        this.R = x2Var;
        String g5 = cVar2 != null ? cVar2.f3124a.g() : null;
        f0.h hVar = ((w) uVar).P;
        s8.j.e("getCompatibilityId(...)", hVar);
        String g10 = cVar.f3124a.g();
        s8.j.e("getCameraId(...)", g10);
        ArrayList L = z.c.L(g10);
        if (g5 != null) {
            L.add(g5);
        }
        this.S = new o(L, hVar);
        this.f4919h0 = sVar;
    }

    public static boolean B(p1 p1Var) {
        if (p1Var != null) {
            if (p1Var.f10525g.a(u2.D)) {
                if (p1Var.f10525g.n() != w2.S) {
                    return false;
                }
                return true;
            }
            Log.e("CameraUseCaseAdapter", p1Var + " UseCase does not have capture type.");
        }
        return false;
    }

    public static void D(HashMap hashMap) {
        HashSet hashSet;
        for (Map.Entry entry : hashMap.entrySet()) {
            p1 p1Var = (p1) entry.getKey();
            Set set = (Set) entry.getValue();
            if (set != null) {
                p1Var.getClass();
                hashSet = new HashSet(set);
            } else {
                hashSet = null;
            }
            p1Var.f10524f = hashSet;
        }
    }

    public static ArrayList E(ArrayList arrayList, List list) {
        ArrayList arrayList2 = new ArrayList(list);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((p1) obj).getClass();
            Iterator it = list.iterator();
            if (it.hasNext()) {
                throw a1.a.k(it);
            }
        }
        return arrayList2;
    }

    public static HashMap m(LinkedHashSet linkedHashSet, b0.c cVar) {
        LinkedHashSet linkedHashSet2;
        HashMap hashMap = new HashMap();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            p1 p1Var = (p1) it.next();
            hashMap.put(p1Var, p1Var.f10524f);
            HashSet hashSet = null;
            if (cVar != null) {
                linkedHashSet2 = cVar.f560a;
            } else {
                linkedHashSet2 = null;
            }
            if (linkedHashSet2 != null) {
                hashSet = new HashSet(linkedHashSet2);
            }
            p1Var.f10524f = hashSet;
        }
        return hashMap;
    }

    public static Matrix t(Rect rect, Size size) {
        boolean z3;
        if (rect.width() > 0 && rect.height() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        f2.c.d("Cannot compute viewport crop rects zero sized sensor rect.", z3);
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    public static r0 u() {
        r.a aVar = new r.a(5);
        f0.g gVar = l.K;
        o1 o1Var = aVar.f7831b;
        o1Var.t(gVar, "ImageCapture-Extra");
        Integer num = (Integer) o1Var.i(c1.S, null);
        if (num != null) {
            o1Var.t(d1.f3140g, num);
        } else {
            o0 o0Var = r0.f10534y;
            f0.g gVar2 = c1.T;
            if (Objects.equals(o1Var.i(gVar2, null), 2)) {
                o1Var.t(d1.f3140g, 32);
            } else if (Objects.equals(o1Var.i(gVar2, null), 3)) {
                o1Var.t(d1.f3140g, 32);
                o1Var.t(d1.f3141h, 256);
            } else if (Objects.equals(o1Var.i(gVar2, null), 1)) {
                o1Var.t(d1.f3140g, 4101);
                o1Var.t(d1.f3142i, z.w.f10564c);
            } else {
                o1Var.t(d1.f3140g, 256);
            }
        }
        c1 c1Var = new c1(t1.g(o1Var));
        e1.k(c1Var);
        r0 r0Var = new r0(c1Var);
        Size size = (Size) o1Var.i(e1.f3157n, null);
        if (size != null) {
            new Rational(size.getWidth(), size.getHeight());
        }
        f2.c.j("The IO executor can't be null", (Executor) o1Var.i(h.J, f2.g.M()));
        f0.g gVar3 = c1.R;
        if (o1Var.P.containsKey(gVar3)) {
            Integer num2 = (Integer) o1Var.b(gVar3);
            if (num2 != null && (num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                if (num2.intValue() == 3 && o1Var.i(c1.X, null) == null) {
                    throw new IllegalArgumentException("A ScreenFlash instance is required for FLASH_MODE_SCREEN but was not found. If value from PreviewView.getScreenFlash() is set to ImageCapture.setScreenFlash(), ensure PreviewView.setScreenFlashWindow() is invoked first.");
                }
            } else {
                throw new IllegalArgumentException("The flash mode is not allowed to set: " + num2);
            }
        }
        return r0Var;
    }

    /* JADX WARN: Type inference failed for: r6v10, types: [z.e1, z.p1] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object, j0.f] */
    public static HashMap x(ArrayList arrayList, x2 x2Var, x2 x2Var2, Range range) {
        u2 f10;
        o1 m10;
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            p1 p1Var = (p1) obj;
            if (p1Var instanceof r0.d) {
                r0.d dVar = (r0.d) p1Var;
                u1 u1Var = new u1(t1.g(new r.a(6).f7831b));
                e1.k(u1Var);
                ?? p1Var2 = new p1(u1Var);
                p1Var2.f10448q = z.e1.f10446x;
                u2 f11 = p1Var2.f(false, x2Var);
                if (f11 == null) {
                    f10 = null;
                } else {
                    o1 p5 = o1.p(f11);
                    p5.P.remove(l.L);
                    f10 = dVar.l(p5).d();
                }
            } else {
                f10 = p1Var.f(false, x2Var);
            }
            u2 f12 = p1Var.f(true, x2Var2);
            if (f12 != null) {
                m10 = o1.p(f12);
            } else {
                m10 = o1.m();
            }
            m10.t(u2.f3293y, 0);
            if (!f0.l.f3224h.equals(range)) {
                m10.q(u2.f3294z, s0.Q, range);
                m10.t(u2.A, Boolean.TRUE);
            }
            u2 d10 = p1Var.l(m10).d();
            ?? obj2 = new Object();
            obj2.f4910a = f10;
            obj2.f4911b = d10;
            hashMap.put(p1Var, obj2);
        }
        return hashMap;
    }

    public final void A() {
        synchronized (this.Z) {
            this.Y.o();
        }
    }

    public final void C(ArrayList arrayList) {
        synchronized (this.Z) {
            int size = arrayList.size();
            boolean z3 = false;
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((p1) obj).f10524f = null;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.T);
            linkedHashSet.removeAll(arrayList);
            if (this.Q != null) {
                z3 = true;
            }
            g(s(linkedHashSet, z3));
        }
    }

    @Override // z.k
    public final a0 b() {
        return this.P.Q;
    }

    public final void f(Collection collection, b0.c cVar) {
        boolean z3;
        f2.c.q("CameraUseCaseAdapter", "addUseCases: appUseCasesToAdd = " + collection + ", featureGroup = " + cVar);
        synchronized (this.Z) {
            try {
                f0.d dVar = this.P;
                u uVar = this.Y;
                dVar.d(uVar);
                f0.d dVar2 = this.Q;
                if (dVar2 != null) {
                    dVar2.d(uVar);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.T);
                linkedHashSet.addAll(collection);
                HashMap m10 = m(linkedHashSet, cVar);
                try {
                    if (this.Q != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    g(s(linkedHashSet, z3));
                } catch (IllegalArgumentException e) {
                    D(m10);
                    throw new Exception(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(b bVar) {
        int i10;
        Map map = bVar.f4904i.f4923a;
        ArrayList arrayList = bVar.f4898b;
        synchronized (this.Z) {
            try {
                int size = arrayList.size();
                i10 = 0;
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    p1 p1Var = (p1) obj;
                    Rect p5 = this.P.Q.f3124a.p();
                    f0.l lVar = (f0.l) map.get(p1Var);
                    lVar.getClass();
                    p1Var.y(t(p5, lVar.f3225a));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        List list = this.W;
        ArrayList arrayList2 = bVar.f4898b;
        LinkedHashSet linkedHashSet = bVar.f4897a;
        ArrayList E = E(arrayList2, list);
        ArrayList arrayList3 = new ArrayList(linkedHashSet);
        arrayList3.removeAll(arrayList2);
        ArrayList E2 = E(arrayList3, E);
        if (!E2.isEmpty()) {
            f2.c.T("CameraUseCaseAdapter", "Unused effects: " + E2);
        }
        ArrayList arrayList4 = bVar.e;
        int size2 = arrayList4.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj2 = arrayList4.get(i12);
            i12++;
            ((p1) obj2).A(this.P);
        }
        this.P.j(bVar.e);
        if (this.Q != null) {
            ArrayList arrayList5 = bVar.e;
            int size3 = arrayList5.size();
            int i13 = 0;
            while (i13 < size3) {
                Object obj3 = arrayList5.get(i13);
                i13++;
                f0.d dVar = this.Q;
                Objects.requireNonNull(dVar);
                ((p1) obj3).A(dVar);
            }
            f0.d dVar2 = this.Q;
            Objects.requireNonNull(dVar2);
            dVar2.j(bVar.e);
        }
        if (bVar.e.isEmpty()) {
            ArrayList arrayList6 = bVar.f4900d;
            int size4 = arrayList6.size();
            int i14 = 0;
            while (i14 < size4) {
                Object obj4 = arrayList6.get(i14);
                i14++;
                p1 p1Var2 = (p1) obj4;
                Map map2 = bVar.f4904i.f4923a;
                if (map2.containsKey(p1Var2)) {
                    f0.l lVar2 = (f0.l) map2.get(p1Var2);
                    Objects.requireNonNull(lVar2);
                    t0 t0Var = lVar2.f3229f;
                    if (t0Var != null) {
                        g2 g2Var = p1Var2.f10532n;
                        t1 t1Var = g2Var.f3194g.f3272b;
                        Objects.requireNonNull(t0Var);
                        if (t0Var.e().size() == g2Var.f3194g.f3272b.e().size()) {
                            for (f0.g gVar : t0Var.e()) {
                                if (t1Var.P.containsKey(gVar) && Objects.equals(t1Var.b(gVar), t0Var.b(gVar))) {
                                }
                            }
                        }
                        p1Var2.f10526h = p1Var2.v(t0Var);
                        if (this.f4912a0) {
                            this.P.f(p1Var2);
                            f0.d dVar3 = this.Q;
                            if (dVar3 != null) {
                                dVar3.f(p1Var2);
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList7 = bVar.f4899c;
        int size5 = arrayList7.size();
        int i15 = 0;
        while (i15 < size5) {
            Object obj5 = arrayList7.get(i15);
            i15++;
            p1 p1Var3 = (p1) obj5;
            f fVar = (f) bVar.f4903h.get(p1Var3);
            Objects.requireNonNull(fVar);
            f0.d dVar4 = this.Q;
            if (dVar4 != null) {
                p1Var3.b(this.P, dVar4, fVar.f4910a, fVar.f4911b);
                f0.l lVar3 = (f0.l) bVar.f4904i.f4923a.get(p1Var3);
                lVar3.getClass();
                j jVar = bVar.f4905j;
                jVar.getClass();
                p1Var3.f10526h = p1Var3.w(lVar3, (f0.l) jVar.f4923a.get(p1Var3));
            } else {
                p1Var3.b(this.P, null, fVar.f4910a, fVar.f4911b);
                f0.l lVar4 = (f0.l) bVar.f4904i.f4923a.get(p1Var3);
                lVar4.getClass();
                p1Var3.f10526h = p1Var3.w(lVar4, null);
            }
        }
        if (this.f4912a0) {
            this.P.h(bVar.f4899c);
            f0.d dVar5 = this.Q;
            if (dVar5 != null) {
                dVar5.h(bVar.f4899c);
            }
        }
        ArrayList arrayList8 = bVar.f4899c;
        int size6 = arrayList8.size();
        while (i10 < size6) {
            Object obj6 = arrayList8.get(i10);
            i10++;
            ((p1) obj6).p();
        }
        this.T.clear();
        this.T.addAll(bVar.f4897a);
        this.U.clear();
        this.U.addAll(bVar.f4898b);
        this.f4914c0 = bVar.f4902g;
        this.f4915d0 = bVar.f4901f;
    }

    public final void p() {
        synchronized (this.Z) {
            try {
                if (!this.f4912a0) {
                    if (!this.U.isEmpty()) {
                        this.P.d(this.Y);
                        f0.d dVar = this.Q;
                        if (dVar != null) {
                            dVar.d(this.Y);
                        }
                    }
                    this.P.h(this.U);
                    f0.d dVar2 = this.Q;
                    if (dVar2 != null) {
                        dVar2.h(this.U);
                    }
                    synchronized (this.Z) {
                        try {
                            t0 t0Var = this.f4913b0;
                            if (t0Var != null) {
                                this.P.R.c(t0Var);
                            }
                        } finally {
                        }
                    }
                    ArrayList arrayList = this.U;
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        ((p1) obj).p();
                    }
                    this.f4912a0 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007f, code lost:
    
        throw new java.lang.IllegalArgumentException("Ultra HDR image and Raw capture does not support for use with CameraEffect.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x016c, code lost:
    
        return s(r25, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0166, code lost:
    
        if (r3 != false) goto L90;
     */
    /* JADX WARN: Type inference failed for: r7v10, types: [z.e1, z.p1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final j0.b s(java.util.LinkedHashSet r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.g.s(java.util.LinkedHashSet, boolean):j0.b");
    }

    public final void v() {
        synchronized (this.Z) {
            try {
                if (this.f4912a0) {
                    this.P.j(new ArrayList(this.U));
                    f0.d dVar = this.Q;
                    if (dVar != null) {
                        dVar.j(new ArrayList(this.U));
                    }
                    synchronized (this.Z) {
                        f0.b bVar = this.P.R;
                        this.f4913b0 = bVar.f3133b.a();
                        bVar.d();
                    }
                    this.f4912a0 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int w() {
        synchronized (this.Z) {
            try {
                if (this.V.b() == 2) {
                    return 1;
                }
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final HashSet y(LinkedHashSet linkedHashSet, boolean z3) {
        int i10;
        HashSet hashSet = new HashSet();
        synchronized (this.Z) {
            Iterator it = this.W.iterator();
            if (!it.hasNext()) {
                if (z3) {
                    i10 = 3;
                } else {
                    i10 = 0;
                }
            } else {
                if (it.next() == null) {
                    throw null;
                }
                throw new ClassCastException();
            }
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            p1 p1Var = (p1) it2.next();
            f2.c.d("Only support one level of sharing for now.", !(p1Var instanceof r0.d));
            Iterator it3 = p1Var.k().iterator();
            while (true) {
                if (it3.hasNext()) {
                    int intValue = ((Integer) it3.next()).intValue();
                    if ((i10 & intValue) == intValue) {
                        hashSet.add(p1Var);
                        break;
                    }
                }
            }
        }
        return hashSet;
    }

    public final List z() {
        ArrayList arrayList;
        synchronized (this.Z) {
            arrayList = new ArrayList(this.T);
        }
        return arrayList;
    }
}
