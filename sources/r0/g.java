package r0;

import android.graphics.Rect;
import android.util.Size;
import b1.z;
import f0.c0;
import f0.d2;
import f0.e1;
import f0.g2;
import f0.u2;
import f0.v0;
import f0.w0;
import f0.x2;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import n0.j;
import n0.k;
import z.o1;
import z.p1;
import z.r0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g implements o1 {
    public final HashSet P;
    public final x2 T;
    public final c0 U;
    public final c0 V;
    public final HashSet X;
    public final HashMap Y;
    public final b Z;

    /* renamed from: a0, reason: collision with root package name */
    public final b f7858a0;
    public final HashMap Q = new HashMap();
    public final HashMap R = new HashMap();
    public final HashMap S = new HashMap();
    public final e0.f W = new e0.f(this);

    public g(c0 c0Var, c0 c0Var2, HashSet hashSet, x2 x2Var, z zVar) {
        this.U = c0Var;
        this.V = c0Var2;
        this.T = x2Var;
        this.P = hashSet;
        HashMap hashMap = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            p1 p1Var = (p1) it.next();
            hashMap.put(p1Var, p1Var.n(c0Var.o(), null, p1Var.f(true, x2Var)));
        }
        this.Y = hashMap;
        HashSet hashSet2 = new HashSet(hashMap.values());
        this.X = hashSet2;
        this.Z = new b(c0Var, hashSet2);
        if (this.V != null) {
            this.f7858a0 = new b(this.V, hashSet2);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            p1 p1Var2 = (p1) it2.next();
            this.S.put(p1Var2, Boolean.FALSE);
            this.R.put(p1Var2, new f(c0Var, this, zVar));
        }
    }

    public static void t(k kVar, w0 w0Var, g2 g2Var) {
        kVar.d();
        try {
            f2.a.e();
            kVar.a();
            j jVar = kVar.f6703l;
            Objects.requireNonNull(jVar);
            jVar.g(w0Var, new n0.f(jVar, 0));
        } catch (v0 unused) {
            d2 d2Var = g2Var.f3193f;
            if (d2Var != null) {
                d2Var.a(g2Var);
            }
        }
    }

    public static w0 u(p1 p1Var) {
        List unmodifiableList;
        boolean z3;
        if (p1Var instanceof r0) {
            unmodifiableList = p1Var.f10532n.b();
        } else {
            unmodifiableList = Collections.unmodifiableList(p1Var.f10532n.f3194g.f3271a);
        }
        if (unmodifiableList.size() <= 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        f2.c.m(null, z3);
        if (unmodifiableList.size() != 1) {
            return null;
        }
        return (w0) unmodifiableList.get(0);
    }

    @Override // z.o1
    public final void f(p1 p1Var) {
        f2.a.e();
        if (!x(p1Var)) {
            return;
        }
        k w10 = w(p1Var);
        w0 u10 = u(p1Var);
        if (u10 != null) {
            t(w10, u10, p1Var.f10532n);
            return;
        }
        f2.a.e();
        w10.a();
        w10.f6703l.a();
    }

    @Override // z.o1
    public final void g(p1 p1Var) {
        f2.a.e();
        if (!x(p1Var)) {
            return;
        }
        this.S.put(p1Var, Boolean.FALSE);
        k w10 = w(p1Var);
        f2.a.e();
        w10.a();
        w10.f6703l.a();
    }

    @Override // z.o1
    public final void m(p1 p1Var) {
        f2.a.e();
        if (!x(p1Var)) {
            this.S.put(p1Var, Boolean.TRUE);
            w0 u10 = u(p1Var);
            if (u10 != null) {
                t(w(p1Var), u10, p1Var.f10532n);
            }
        }
    }

    @Override // z.o1
    public final void p(p1 p1Var) {
        w0 u10;
        f2.a.e();
        k w10 = w(p1Var);
        if (x(p1Var) && (u10 = u(p1Var)) != null) {
            t(w10, u10, p1Var.f10532n);
        }
    }

    public final p0.b s(p1 p1Var, b bVar, c0 c0Var, k kVar, int i10, boolean z3) {
        int i11;
        int i12;
        int k10 = c0Var.b().k(i10);
        boolean e = g0.f.e(kVar.f6694b);
        u2 u2Var = (u2) this.Y.get(p1Var);
        Objects.requireNonNull(u2Var);
        a b10 = bVar.b(u2Var, kVar.f6696d, g0.f.b(kVar.f6694b), z3);
        Rect rect = b10.f7832a;
        Size size = b10.f7833b;
        int i13 = g0.f.i((kVar.f6700i + c0Var.b().k(((e1) p1Var.f10525g).l())) - k10);
        boolean m10 = p1Var.m(c0Var) ^ e;
        if (p1Var instanceof z.e1) {
            i11 = 1;
        } else if (p1Var instanceof r0) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i11;
        if (p1Var instanceof r0) {
            i12 = 256;
        } else {
            i12 = 34;
        }
        return new p0.b(UUID.randomUUID(), i14, i12, rect, g0.f.g(size, i13), i13, m10);
    }

    public final HashMap v(k kVar, boolean z3) {
        HashMap hashMap = new HashMap();
        Iterator it = this.P.iterator();
        while (it.hasNext()) {
            p1 p1Var = (p1) it.next();
            u2 u2Var = (u2) this.Y.get(p1Var);
            Objects.requireNonNull(u2Var);
            Size size = this.Z.b(u2Var, kVar.f6696d, g0.f.b(kVar.f6694b), z3).f7834c;
            hashMap.put(p1Var, size);
            f2.c.q("VirtualCameraAdapter", "Selected child size: " + size + ", useCase: " + p1Var);
        }
        return hashMap;
    }

    public final k w(p1 p1Var) {
        k kVar = (k) this.Q.get(p1Var);
        Objects.requireNonNull(kVar);
        return kVar;
    }

    public final boolean x(p1 p1Var) {
        Boolean bool = (Boolean) this.S.get(p1Var);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    public final void y(HashMap hashMap, HashMap hashMap2) {
        HashMap hashMap3 = this.Q;
        hashMap3.clear();
        hashMap3.putAll(hashMap);
        for (Map.Entry entry : hashMap3.entrySet()) {
            p1 p1Var = (p1) entry.getKey();
            k kVar = (k) entry.getValue();
            p1Var.z(kVar.f6696d);
            p1Var.y(kVar.f6694b);
            f0.k b10 = kVar.f6698g.b();
            Size size = (Size) hashMap2.get(p1Var);
            if (size != null) {
                b10.f3214b = size;
            }
            p1Var.f10526h = p1Var.w(b10.a(), null);
            p1Var.p();
        }
    }
}
