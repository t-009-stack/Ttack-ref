package z;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk;
import f0.b2;
import f0.g2;
import f0.u2;
import f0.x2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class p1 {

    /* renamed from: d, reason: collision with root package name */
    public u2 f10523d;
    public final Object e;

    /* renamed from: f, reason: collision with root package name */
    public HashSet f10524f;

    /* renamed from: g, reason: collision with root package name */
    public u2 f10525g;

    /* renamed from: h, reason: collision with root package name */
    public f0.l f10526h;

    /* renamed from: i, reason: collision with root package name */
    public u2 f10527i;

    /* renamed from: j, reason: collision with root package name */
    public Rect f10528j;

    /* renamed from: l, reason: collision with root package name */
    public f0.c0 f10530l;

    /* renamed from: m, reason: collision with root package name */
    public f0.c0 f10531m;

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f10520a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final Object f10521b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public int f10522c = 2;

    /* renamed from: k, reason: collision with root package name */
    public Matrix f10529k = new Matrix();

    /* renamed from: n, reason: collision with root package name */
    public g2 f10532n = g2.a();

    /* renamed from: o, reason: collision with root package name */
    public g2 f10533o = g2.a();

    public p1(u2 u2Var) {
        this.e = u2Var;
        this.f10525g = u2Var;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [f0.u2, java.lang.Object] */
    public final void A(f0.c0 c0Var) {
        x();
        synchronized (this.f10521b) {
            try {
                f0.c0 c0Var2 = this.f10530l;
                if (c0Var == c0Var2) {
                    this.f10520a.remove(c0Var2);
                    this.f10530l = null;
                }
                f0.c0 c0Var3 = this.f10531m;
                if (c0Var == c0Var3) {
                    this.f10520a.remove(c0Var3);
                    this.f10531m = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f10526h = null;
        this.f10528j = null;
        this.f10525g = this.e;
        this.f10523d = null;
        this.f10527i = null;
    }

    public final void B(List list) {
        if (!list.isEmpty()) {
            this.f10532n = (g2) list.get(0);
            if (list.size() > 1) {
                this.f10533o = (g2) list.get(1);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                for (f0.w0 w0Var : ((g2) it.next()).b()) {
                    if (w0Var.f3307j == null) {
                        w0Var.f3307j = getClass();
                    }
                }
            }
        }
    }

    public final void a(b2 b2Var, f0.l lVar) {
        Range range = f0.l.f3224h;
        if (!range.equals(lVar.e)) {
            Range range2 = lVar.e;
            f0.q0 q0Var = b2Var.f3126b;
            q0Var.getClass();
            ((f0.o1) q0Var.S).t(f0.r0.f3270j, range2);
            return;
        }
        synchronized (this.f10521b) {
            try {
                f0.c0 c0Var = this.f10530l;
                c0Var.getClass();
                ArrayList k10 = c0Var.o().n().k(AeFpsRangeQuirk.class);
                boolean z3 = true;
                if (k10.size() > 1) {
                    z3 = false;
                }
                f2.c.d("There should not have more than one AeFpsRangeQuirk.", z3);
                if (!k10.isEmpty()) {
                    Range range3 = ((AeFpsRangeLegacyQuirk) ((AeFpsRangeQuirk) k10.get(0))).f390a;
                    if (range3 != null) {
                        range = range3;
                    }
                    f0.q0 q0Var2 = b2Var.f3126b;
                    q0Var2.getClass();
                    ((f0.o1) q0Var2.S).t(f0.r0.f3270j, range);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(f0.c0 c0Var, f0.c0 c0Var2, u2 u2Var, u2 u2Var2) {
        synchronized (this.f10521b) {
            this.f10530l = c0Var;
            this.f10531m = c0Var2;
            this.f10520a.add(c0Var);
            if (c0Var2 != null) {
                this.f10520a.add(c0Var2);
            }
        }
        this.f10523d = u2Var;
        this.f10527i = u2Var2;
        this.f10525g = n(c0Var.o(), this.f10523d, this.f10527i);
        q();
    }

    public final f0.c0 c() {
        f0.c0 c0Var;
        synchronized (this.f10521b) {
            c0Var = this.f10530l;
        }
        return c0Var;
    }

    public final f0.z d() {
        synchronized (this.f10521b) {
            try {
                f0.c0 c0Var = this.f10530l;
                if (c0Var == null) {
                    return f0.z.f3316a;
                }
                return c0Var.q();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String e() {
        f0.c0 c10 = c();
        f2.c.j("No camera attached to use case: " + this, c10);
        return c10.o().g();
    }

    public abstract u2 f(boolean z3, x2 x2Var);

    public final String g() {
        String str = (String) this.f10525g.i(j0.l.K, "<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(str);
        return str;
    }

    public final int h(f0.c0 c0Var, boolean z3) {
        int k10 = c0Var.o().k(((f0.e1) this.f10525g).l());
        if (!c0Var.l() && z3) {
            return g0.f.i(-k10);
        }
        return k10;
    }

    public final f0.c0 i() {
        f0.c0 c0Var;
        synchronized (this.f10521b) {
            c0Var = this.f10531m;
        }
        return c0Var;
    }

    public Set j(f0.a0 a0Var) {
        return null;
    }

    public Set k() {
        return Collections.EMPTY_SET;
    }

    public abstract r.a l(f0.t0 t0Var);

    public final boolean m(f0.c0 c0Var) {
        int intValue = ((Integer) ((f0.e1) this.f10525g).i(f0.e1.f3156m, -1)).intValue();
        if (intValue != -1 && intValue != 0) {
            if (intValue == 1) {
                return true;
            }
            if (intValue == 2) {
                return c0Var.i();
            }
            throw new AssertionError(s.y.c(intValue, "Unknown mirrorMode: "));
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [f0.t0, f0.z1, java.lang.Object] */
    public final u2 n(f0.a0 a0Var, u2 u2Var, u2 u2Var2) {
        f0.o1 m10;
        if (u2Var2 != null) {
            m10 = f0.o1.p(u2Var2);
            m10.P.remove(j0.l.K);
        } else {
            m10 = f0.o1.m();
        }
        TreeMap treeMap = m10.P;
        f0.g gVar = f0.e1.f3153j;
        ?? r22 = this.e;
        if (r22.a(gVar) || r22.a(f0.e1.f3157n)) {
            f0.g gVar2 = f0.e1.f3161r;
            if (treeMap.containsKey(gVar2)) {
                treeMap.remove(gVar2);
            }
        }
        f0.g gVar3 = f0.e1.f3161r;
        if (r22.a(gVar3)) {
            f0.g gVar4 = f0.e1.f3159p;
            if (treeMap.containsKey(gVar4) && ((q0.b) r22.b(gVar3)).f7633b != null) {
                treeMap.remove(gVar4);
            }
        }
        Iterator it = r22.e().iterator();
        while (it.hasNext()) {
            f0.t0.z(m10, m10, r22, (f0.g) it.next());
        }
        if (u2Var != null) {
            for (f0.g gVar5 : u2Var.e()) {
                if (!gVar5.f3182a.equals(j0.l.K.f3182a)) {
                    f0.t0.z(m10, m10, u2Var, gVar5);
                }
            }
        }
        if (treeMap.containsKey(f0.e1.f3157n)) {
            f0.g gVar6 = f0.e1.f3153j;
            if (treeMap.containsKey(gVar6)) {
                treeMap.remove(gVar6);
            }
        }
        f0.g gVar7 = f0.e1.f3161r;
        if (treeMap.containsKey(gVar7)) {
            ((q0.b) m10.b(gVar7)).getClass();
        }
        f2.c.q("UseCase", "applyFeaturesToConfig: mFeatureGroup = " + this.f10524f + ", this = " + this);
        HashSet<a0.b> hashSet = this.f10524f;
        if (hashSet != null) {
            int i10 = c0.a.f1174c;
            Range range = f0.l.f3224h;
            c0.e eVar = c0.f.f1183c;
            w wVar = w.f10565d;
            for (a0.b bVar : hashSet) {
                if (bVar instanceof c0.a) {
                    wVar = ((c0.a) bVar).f1175a;
                } else if (bVar instanceof c0.c) {
                    c0.c cVar = (c0.c) bVar;
                    range = new Range(Integer.valueOf(cVar.f1178a), Integer.valueOf(cVar.f1179b));
                } else if (bVar instanceof c0.f) {
                    eVar = ((c0.f) bVar).f1184a;
                }
            }
            if ((this instanceof e1) || j0.g.B(this)) {
                m10.t(f0.d1.f3142i, wVar);
            }
            m10.t(u2.f3294z, range);
            int ordinal = eVar.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        m10.t(u2.E, 2);
                        m10.t(u2.F, 0);
                    }
                } else {
                    m10.t(u2.E, 0);
                    m10.t(u2.F, 2);
                }
            } else {
                m10.t(u2.E, 1);
                m10.t(u2.F, 1);
            }
        }
        return s(a0Var, l(m10));
    }

    public final void o() {
        Iterator it = this.f10520a.iterator();
        while (it.hasNext()) {
            ((o1) it.next()).p(this);
        }
    }

    public final void p() {
        int h6 = s.y.h(this.f10522c);
        HashSet hashSet = this.f10520a;
        if (h6 != 0) {
            if (h6 == 1) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((o1) it.next()).g(this);
                }
                return;
            }
            return;
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            ((o1) it2.next()).m(this);
        }
    }

    public abstract u2 s(f0.a0 a0Var, r.a aVar);

    public abstract f0.l v(f0.t0 t0Var);

    public abstract f0.l w(f0.l lVar, f0.l lVar2);

    public abstract void x();

    public void y(Matrix matrix) {
        this.f10529k = new Matrix(matrix);
    }

    public void z(Rect rect) {
        this.f10528j = rect;
    }

    public void q() {
    }

    public void r() {
    }

    public void t() {
    }

    public void u() {
    }
}
