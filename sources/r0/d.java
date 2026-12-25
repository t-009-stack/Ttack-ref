package r0;

import a8.u0;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.util.Log;
import android.util.Size;
import b1.z;
import com.oxprobabillity.hardtack.l0;
import f0.a0;
import f0.b2;
import f0.c0;
import f0.c2;
import f0.d1;
import f0.e1;
import f0.g2;
import f0.j2;
import f0.l;
import f0.o1;
import f0.q0;
import f0.r0;
import f0.t0;
import f0.t1;
import f0.u2;
import f0.x2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import n0.k;
import n0.m;
import n0.n;
import z.p1;
import z.v;
import z.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends p1 {
    public b2 A;
    public c2 B;

    /* renamed from: p, reason: collision with root package name */
    public final e f7847p;

    /* renamed from: q, reason: collision with root package name */
    public final g f7848q;

    /* renamed from: r, reason: collision with root package name */
    public final v f7849r;

    /* renamed from: s, reason: collision with root package name */
    public final v f7850s;

    /* renamed from: t, reason: collision with root package name */
    public u0 f7851t;

    /* renamed from: u, reason: collision with root package name */
    public cc.a f7852u;

    /* renamed from: v, reason: collision with root package name */
    public k f7853v;

    /* renamed from: w, reason: collision with root package name */
    public k f7854w;

    /* renamed from: x, reason: collision with root package name */
    public k f7855x;

    /* renamed from: y, reason: collision with root package name */
    public k f7856y;

    /* renamed from: z, reason: collision with root package name */
    public b2 f7857z;

    public d(c0 c0Var, c0 c0Var2, v vVar, v vVar2, HashSet hashSet, x2 x2Var) {
        super(H(hashSet));
        HashSet hashSet2;
        this.f7847p = H(hashSet);
        this.f7849r = vVar;
        this.f7850s = vVar2;
        this.f7848q = new g(c0Var, c0Var2, hashSet, x2Var, new z(16));
        HashSet hashSet3 = ((p1) hashSet.iterator().next()).f10524f;
        if (hashSet3 != null) {
            hashSet2 = new HashSet(hashSet3);
        } else {
            hashSet2 = null;
        }
        this.f10524f = hashSet2;
    }

    public static ArrayList G(p1 p1Var) {
        ArrayList arrayList = new ArrayList();
        if (p1Var instanceof d) {
            Iterator it = ((d) p1Var).f7848q.P.iterator();
            while (it.hasNext()) {
                arrayList.add(((p1) it.next()).f10525g.n());
            }
            return arrayList;
        }
        arrayList.add(p1Var.f10525g.n());
        return arrayList;
    }

    public static e H(HashSet hashSet) {
        o1 m10 = o1.m();
        new r.a(m10, 1);
        m10.t(d1.f3140g, 34);
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            p1 p1Var = (p1) it.next();
            if (p1Var.f10525g.a(u2.D)) {
                arrayList.add(p1Var.f10525g.n());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        m10.t(e.Q, arrayList);
        m10.t(e1.f3156m, 2);
        m10.t(u2.H, j2.U);
        return new e(t1.g(m10));
    }

    public final void C() {
        c2 c2Var = this.B;
        if (c2Var != null) {
            c2Var.b();
            this.B = null;
        }
        k kVar = this.f7853v;
        if (kVar != null) {
            kVar.b();
            this.f7853v = null;
        }
        k kVar2 = this.f7854w;
        if (kVar2 != null) {
            kVar2.b();
            this.f7854w = null;
        }
        k kVar3 = this.f7855x;
        if (kVar3 != null) {
            kVar3.b();
            this.f7855x = null;
        }
        k kVar4 = this.f7856y;
        if (kVar4 != null) {
            kVar4.b();
            this.f7856y = null;
        }
        u0 u0Var = this.f7851t;
        if (u0Var != null) {
            ((n0.d) u0Var.R).a();
            f2.a.I(new a3.a(19, u0Var));
            this.f7851t = null;
        }
        cc.a aVar = this.f7852u;
        if (aVar != null) {
            ((m) aVar.f1400a).a();
            f2.a.I(new a3.a(22, aVar));
            this.f7852u = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object, cc.a] */
    public final List D(String str, String str2, u2 u2Var, l lVar, l lVar2) {
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        w wVar = lVar.f3227c;
        f2.a.e();
        g gVar = this.f7848q;
        if (lVar2 == null) {
            k E = E(str, str2, u2Var, lVar, null);
            c0 c10 = c();
            Objects.requireNonNull(c10);
            u0 u0Var = new u0(c10, new n0.d(wVar));
            this.f7851t = u0Var;
            if (this.f10528j != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            int l10 = ((e1) this.f10525g).l();
            gVar.getClass();
            HashMap hashMap = new HashMap();
            Iterator it = gVar.P.iterator();
            while (it.hasNext()) {
                p1 p1Var = (p1) it.next();
                b bVar = gVar.Z;
                c0 c0Var = gVar.U;
                g gVar2 = gVar;
                boolean z14 = z12;
                p0.b s10 = gVar2.s(p1Var, bVar, c0Var, E, l10, z14);
                int k10 = gVar2.U.b().k(((e1) p1Var.f10525g).l());
                f fVar = (f) gVar2.R.get(p1Var);
                Objects.requireNonNull(fVar);
                fVar.R.f7860c = k10;
                hashMap.put(p1Var, s10);
                gVar = gVar2;
                z12 = z14;
            }
            g gVar3 = gVar;
            boolean z15 = z12;
            ArrayList arrayList = new ArrayList(hashMap.values());
            if (E != null) {
                f2.a.e();
                StringBuilder sb2 = new StringBuilder("SurfaceProcessorNode Transform (Processor=");
                n0.d dVar = (n0.d) u0Var.R;
                sb2.append(dVar);
                sb2.append("\n   inputEdge = ");
                sb2.append(E);
                f2.c.q("SurfaceProcessorNode", sb2.toString());
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    f2.c.q("SurfaceProcessorNode", "   outputConfig = " + ((p0.b) obj));
                }
                u0Var.S = new n(0);
                int size2 = arrayList.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayList.get(i11);
                    int i12 = i11 + 1;
                    p0.b bVar2 = (p0.b) obj2;
                    n nVar = (n) u0Var.S;
                    Rect rect = bVar2.f7513d;
                    int i13 = bVar2.f7514f;
                    boolean z16 = bVar2.f7515g;
                    ArrayList arrayList2 = arrayList;
                    Matrix matrix = new Matrix(E.f6694b);
                    RectF rectF = new RectF(rect);
                    int i14 = size2;
                    Size size3 = bVar2.e;
                    matrix.postConcat(g0.f.a(rectF, g0.f.h(size3), i13, z16));
                    f2.c.e(g0.f.d(g0.f.g(g0.f.f(rect), i13), false, size3));
                    HashMap hashMap2 = hashMap;
                    Rect rect2 = new Rect(0, 0, size3.getWidth(), size3.getHeight());
                    f0.k b10 = E.f6698g.b();
                    b10.f3213a = size3;
                    l a10 = b10.a();
                    int i15 = bVar2.f7511b;
                    int i16 = bVar2.f7512c;
                    int i17 = E.f6700i - i13;
                    if (E.e != z16) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    nVar.put(bVar2, new k(i15, i16, a10, matrix, false, rect2, i17, -1, z13));
                    arrayList = arrayList2;
                    size2 = i14;
                    i11 = i12;
                    hashMap = hashMap2;
                }
                HashMap hashMap3 = hashMap;
                dVar.b(E.c((c0) u0Var.Q, true));
                for (Map.Entry entry : ((n) u0Var.S).entrySet()) {
                    u0Var.f(E, entry);
                    k kVar = (k) entry.getValue();
                    l0 l0Var = new l0(u0Var, E, entry, 6);
                    kVar.getClass();
                    f2.a.e();
                    kVar.a();
                    kVar.f6704m.add(l0Var);
                }
                E.f6706o.add(new e0.d(1, (n) u0Var.S));
                n nVar2 = (n) u0Var.S;
                HashMap hashMap4 = new HashMap();
                for (Map.Entry entry2 : hashMap3.entrySet()) {
                    hashMap4.put((p1) entry2.getKey(), (k) nVar2.get(entry2.getValue()));
                }
                gVar3.y(hashMap4, gVar3.v(E, z15));
                Object[] objArr = {this.f7857z.c()};
                ArrayList arrayList3 = new ArrayList(1);
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                arrayList3.add(obj3);
                return Collections.unmodifiableList(arrayList3);
            }
            throw new NullPointerException("Null surfaceEdge");
        }
        k E2 = E(str, str2, u2Var, lVar, lVar2);
        Matrix matrix2 = this.f10529k;
        c0 i18 = i();
        Objects.requireNonNull(i18);
        boolean l11 = i18.l();
        Size size4 = lVar2.f3225a;
        Rect rect3 = this.f10528j;
        if (rect3 != null) {
            z3 = false;
        } else {
            z3 = false;
            rect3 = new Rect(0, 0, size4.getWidth(), size4.getHeight());
        }
        c0 i19 = i();
        Objects.requireNonNull(i19);
        int h6 = h(i19, z3);
        c0 i20 = i();
        Objects.requireNonNull(i20);
        k kVar2 = new k(3, 34, lVar2, matrix2, l11, rect3, h6, -1, m(i20));
        this.f7854w = kVar2;
        Objects.requireNonNull(i());
        this.f7856y = kVar2;
        b2 F = F(this.f7854w, u2Var, lVar2);
        this.A = F;
        c2 c2Var = this.B;
        if (c2Var != null) {
            c2Var.b();
        }
        c2 c2Var2 = new c2(new c(this, str, str2, u2Var, lVar, lVar2));
        this.B = c2Var2;
        F.f3129f = c2Var2;
        k kVar3 = this.f7856y;
        c0 c11 = c();
        c0 i21 = i();
        o0.e eVar = new o0.e(wVar, this.f7849r, this.f7850s);
        ?? obj4 = new Object();
        obj4.f1401b = c11;
        obj4.f1402c = i21;
        obj4.f1400a = eVar;
        this.f7852u = obj4;
        if (this.f10528j != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        int l12 = ((e1) this.f10525g).l();
        gVar.getClass();
        HashMap hashMap5 = new HashMap();
        Iterator it2 = gVar.P.iterator();
        while (it2.hasNext()) {
            p1 p1Var2 = (p1) it2.next();
            p0.b s11 = gVar.s(p1Var2, gVar.Z, gVar.U, E2, l12, z10);
            b bVar3 = gVar.f7858a0;
            Objects.requireNonNull(bVar3);
            c0 c0Var2 = gVar.V;
            Objects.requireNonNull(c0Var2);
            k kVar4 = kVar3;
            p0.b s12 = gVar.s(p1Var2, bVar3, c0Var2, kVar4, l12, z10);
            int k11 = gVar.U.b().k(((e1) p1Var2.f10525g).l());
            f fVar2 = (f) gVar.R.get(p1Var2);
            Objects.requireNonNull(fVar2);
            fVar2.R.f7860c = k11;
            hashMap5.put(p1Var2, new o0.a(s11, s12));
            kVar3 = kVar4;
        }
        k kVar5 = kVar3;
        cc.a aVar = this.f7852u;
        ArrayList arrayList4 = new ArrayList(hashMap5.values());
        o0.b bVar4 = new o0.b(E2, kVar5, arrayList4);
        aVar.getClass();
        f2.a.e();
        StringBuilder sb3 = new StringBuilder("DualSurfaceProcessorNode Transform Processor = ");
        m mVar = (m) aVar.f1400a;
        sb3.append(mVar);
        sb3.append("\n   primary input = ");
        sb3.append(E2);
        sb3.append("\n   secondary input = ");
        sb3.append(kVar5);
        f2.c.q("DualSurfaceProcessorNode", sb3.toString());
        int size5 = arrayList4.size();
        int i22 = 0;
        while (i22 < size5) {
            Object obj5 = arrayList4.get(i22);
            i22++;
            f2.c.q("SurfaceProcessorNode", "   outputConfig = " + ((o0.a) obj5));
        }
        aVar.e = bVar4;
        aVar.f1403d = new n(1);
        o0.b bVar5 = (o0.b) aVar.e;
        k kVar6 = bVar5.f6925a;
        k kVar7 = bVar5.f6926b;
        ArrayList arrayList5 = bVar5.f6927c;
        int size6 = arrayList5.size();
        int i23 = 0;
        while (i23 < size6) {
            Object obj6 = arrayList5.get(i23);
            int i24 = i23 + 1;
            o0.a aVar2 = (o0.a) obj6;
            n nVar3 = (n) aVar.f1403d;
            p0.b bVar6 = aVar2.f6923a;
            Rect rect4 = bVar6.f7513d;
            ArrayList arrayList6 = arrayList5;
            int i25 = bVar6.f7514f;
            int i26 = size6;
            boolean z17 = bVar6.f7515g;
            HashMap hashMap6 = hashMap5;
            Matrix matrix3 = new Matrix(kVar6.f6694b);
            RectF rectF2 = new RectF(rect4);
            Size size7 = bVar6.e;
            matrix3.postConcat(g0.f.a(rectF2, g0.f.h(size7), i25, z17));
            f2.c.e(g0.f.d(g0.f.g(g0.f.f(rect4), i25), false, size7));
            Rect rect5 = new Rect(0, 0, size7.getWidth(), size7.getHeight());
            f0.k b11 = kVar6.f6698g.b();
            b11.f3213a = size7;
            l a11 = b11.a();
            int i27 = bVar6.f7511b;
            int i28 = bVar6.f7512c;
            int i29 = kVar6.f6700i - i25;
            if (kVar6.e != z17) {
                z11 = true;
            } else {
                z11 = false;
            }
            nVar3.put(aVar2, new k(i27, i28, a11, matrix3, false, rect5, i29, -1, z11));
            size6 = i26;
            hashMap5 = hashMap6;
            i23 = i24;
            arrayList5 = arrayList6;
        }
        HashMap hashMap7 = hashMap5;
        mVar.b(kVar6.c((c0) aVar.f1401b, true));
        mVar.b(kVar7.c((c0) aVar.f1402c, false));
        c0 c0Var3 = (c0) aVar.f1401b;
        c0 c0Var4 = (c0) aVar.f1402c;
        for (Map.Entry entry3 : ((n) aVar.f1403d).entrySet()) {
            cc.a aVar3 = aVar;
            k kVar8 = kVar6;
            k kVar9 = kVar7;
            aVar3.n(c0Var3, c0Var4, kVar8, kVar9, entry3);
            k kVar10 = (k) entry3.getValue();
            c0 c0Var5 = c0Var4;
            c0 c0Var6 = c0Var3;
            o0.f fVar3 = new o0.f(aVar3, c0Var6, c0Var5, kVar8, kVar9, entry3, 0);
            c0Var3 = c0Var6;
            c0Var4 = c0Var5;
            kVar10.getClass();
            f2.a.e();
            kVar10.a();
            kVar10.f6704m.add(fVar3);
            aVar = aVar3;
            kVar6 = kVar8;
            kVar7 = kVar9;
        }
        n nVar4 = (n) aVar.f1403d;
        HashMap hashMap8 = new HashMap();
        for (Map.Entry entry4 : hashMap7.entrySet()) {
            hashMap8.put((p1) entry4.getKey(), (k) nVar4.get(entry4.getValue()));
        }
        gVar.y(hashMap8, gVar.v(E2, z10));
        Object[] objArr2 = {this.f7857z.c(), this.A.c()};
        ArrayList arrayList7 = new ArrayList(2);
        for (int i30 = 0; i30 < 2; i30++) {
            Object obj7 = objArr2[i30];
            Objects.requireNonNull(obj7);
            arrayList7.add(obj7);
        }
        return Collections.unmodifiableList(arrayList7);
    }

    public final k E(String str, String str2, u2 u2Var, l lVar, l lVar2) {
        Matrix matrix = this.f10529k;
        c0 c10 = c();
        Objects.requireNonNull(c10);
        boolean l10 = c10.l();
        Size size = lVar.f3225a;
        Rect rect = this.f10528j;
        if (rect == null) {
            rect = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        c0 c11 = c();
        Objects.requireNonNull(c11);
        int h6 = h(c11, false);
        c0 c12 = c();
        Objects.requireNonNull(c12);
        k kVar = new k(3, 34, lVar, matrix, l10, rect, h6, -1, m(c12));
        this.f7853v = kVar;
        Objects.requireNonNull(c());
        this.f7855x = kVar;
        b2 F = F(this.f7853v, u2Var, lVar);
        this.f7857z = F;
        c2 c2Var = this.B;
        if (c2Var != null) {
            c2Var.b();
        }
        c2 c2Var2 = new c2(new c(this, str, str2, u2Var, lVar, lVar2));
        this.B = c2Var2;
        F.f3129f = c2Var2;
        return this.f7855x;
    }

    public final b2 F(k kVar, u2 u2Var, l lVar) {
        b2 d10 = b2.d(u2Var, lVar.f3225a);
        q0 q0Var = d10.f3126b;
        g gVar = this.f7848q;
        Iterator it = gVar.P.iterator();
        int i10 = -1;
        while (it.hasNext()) {
            int i11 = ((g2) ((p1) it.next()).f10525g.b(u2.f3288t)).f3194g.f3273c;
            List list = g2.f3188j;
            if (list.indexOf(Integer.valueOf(i10)) < list.indexOf(Integer.valueOf(i11))) {
                i10 = i11;
            }
        }
        if (i10 != -1) {
            q0Var.P = i10;
        }
        Size size = lVar.f3225a;
        Iterator it2 = gVar.P.iterator();
        while (it2.hasNext()) {
            g2 c10 = b2.d(((p1) it2.next()).f10525g, size).c();
            r0 r0Var = c10.f3194g;
            q0Var.c(r0Var.f3274d);
            List<f0.n> list2 = c10.e;
            ArrayList arrayList = d10.e;
            for (f0.n nVar : list2) {
                q0Var.d(nVar);
                if (!arrayList.contains(nVar)) {
                    arrayList.add(nVar);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback : c10.f3192d) {
                ArrayList arrayList2 = d10.f3128d;
                if (!arrayList2.contains(stateCallback)) {
                    arrayList2.add(stateCallback);
                }
            }
            for (CameraDevice.StateCallback stateCallback2 : c10.f3191c) {
                ArrayList arrayList3 = d10.f3127c;
                if (!arrayList3.contains(stateCallback2)) {
                    arrayList3.add(stateCallback2);
                }
            }
            q0Var.e(r0Var.f3272b);
        }
        kVar.getClass();
        f2.a.e();
        kVar.a();
        f2.c.m("Consumer can only be linked once.", !kVar.f6701j);
        kVar.f6701j = true;
        d10.b(kVar.f6703l, lVar.f3227c, -1);
        q0Var.d(gVar.W);
        t0 t0Var = lVar.f3229f;
        if (t0Var != null) {
            q0Var.e(t0Var);
        }
        d10.f3131h = lVar.f3228d;
        a(d10, lVar);
        return d10;
    }

    @Override // z.p1
    public final u2 f(boolean z3, x2 x2Var) {
        e eVar = this.f7847p;
        t0 a10 = x2Var.a(eVar.n(), 1);
        if (z3) {
            a10 = t0.s(a10, eVar.P);
        }
        if (a10 == null) {
            return null;
        }
        return l(a10).d();
    }

    @Override // z.p1
    public final Set j(a0 a0Var) {
        HashSet hashSet = this.f7848q.P;
        HashSet hashSet2 = null;
        if (hashSet.isEmpty()) {
            return null;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Set j7 = ((p1) it.next()).j(a0Var);
            if (j7 != null) {
                if (hashSet2 == null) {
                    hashSet2 = new HashSet(j7);
                } else {
                    hashSet2.retainAll(j7);
                }
            }
        }
        return hashSet2;
    }

    @Override // z.p1
    public final Set k() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // z.p1
    public final r.a l(t0 t0Var) {
        return new r.a(o1.p(t0Var), 1);
    }

    @Override // z.p1
    public final void q() {
        g gVar = this.f7848q;
        Iterator it = gVar.P.iterator();
        while (it.hasNext()) {
            p1 p1Var = (p1) it.next();
            f fVar = (f) gVar.R.get(p1Var);
            Objects.requireNonNull(fVar);
            p1Var.b(fVar, null, null, p1Var.f(true, gVar.T));
        }
    }

    @Override // z.p1
    public final void r() {
        Iterator it = this.f7848q.P.iterator();
        while (it.hasNext()) {
            ((p1) it.next()).r();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x010d, code lost:
    
        if (r14 != false) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0213  */
    @Override // z.p1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final f0.u2 s(f0.a0 r18, r.a r19) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.d.s(f0.a0, r.a):f0.u2");
    }

    @Override // z.p1
    public final void t() {
        Iterator it = this.f7848q.P.iterator();
        while (it.hasNext()) {
            ((p1) it.next()).t();
        }
    }

    @Override // z.p1
    public final void u() {
        Iterator it = this.f7848q.P.iterator();
        while (it.hasNext()) {
            ((p1) it.next()).u();
        }
    }

    @Override // z.p1
    public final l v(t0 t0Var) {
        this.f7857z.a(t0Var);
        Object[] objArr = {this.f7857z.c()};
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
    public final l w(l lVar, l lVar2) {
        String g5;
        f2.c.q("StreamSharing", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + lVar + ", secondaryStreamSpec " + lVar2);
        String e = e();
        if (i() == null) {
            g5 = null;
        } else {
            g5 = i().o().g();
        }
        B(D(e, g5, this.f10525g, lVar, lVar2));
        this.f10522c = 1;
        p();
        return lVar;
    }

    @Override // z.p1
    public final void x() {
        C();
        g gVar = this.f7848q;
        Iterator it = gVar.P.iterator();
        while (it.hasNext()) {
            p1 p1Var = (p1) it.next();
            f fVar = (f) gVar.R.get(p1Var);
            Objects.requireNonNull(fVar);
            p1Var.A(fVar);
        }
    }
}
