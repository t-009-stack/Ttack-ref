package k2;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p extends w {

    /* renamed from: a, reason: collision with root package name */
    public final long f5619a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5620b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f5621c;

    /* renamed from: d, reason: collision with root package name */
    public HashSet f5622d;
    public final LinkedHashSet e = new LinkedHashSet();

    /* renamed from: f, reason: collision with root package name */
    public final j1 f5623f = new j1(s2.h.S, f.T);

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f5624g;

    public p(r rVar, long j7, boolean z3, boolean z10, h3.c cVar) {
        this.f5624g = rVar;
        this.f5619a = j7;
        this.f5620b = z3;
        this.f5621c = z10;
    }

    @Override // k2.w
    public final void a(z zVar, r8.e eVar) {
        this.f5624g.f5633b.a(zVar, eVar);
    }

    @Override // k2.w
    public final y0.i0 b(z zVar, b1.z zVar2, r8.e eVar) {
        return this.f5624g.f5633b.b(zVar, zVar2, eVar);
    }

    @Override // k2.w
    public final void c() {
        r rVar = this.f5624g;
        rVar.A--;
    }

    @Override // k2.w
    public final boolean d() {
        return this.f5624g.f5633b.d();
    }

    @Override // k2.w
    public final boolean e() {
        return this.f5620b;
    }

    @Override // k2.w
    public final boolean f() {
        return this.f5621c;
    }

    @Override // k2.w
    public final long g() {
        return this.f5619a;
    }

    @Override // k2.w
    public final v h() {
        return this.f5624g.f5638h;
    }

    @Override // k2.w
    public final o1 i() {
        return (o1) this.f5623f.getValue();
    }

    @Override // k2.w
    public final h8.h j() {
        return this.f5624g.f5633b.j();
    }

    @Override // k2.w
    public final boolean k() {
        return this.f5624g.f5633b.k();
    }

    @Override // k2.w
    public final void l(z zVar) {
        r rVar = this.f5624g;
        rVar.f5633b.l(rVar.f5638h);
        rVar.f5633b.l(zVar);
    }

    @Override // k2.w
    public final x0 m(y0 y0Var) {
        return this.f5624g.f5633b.m(y0Var);
    }

    @Override // k2.w
    public final y0.i0 n(z zVar, b1.z zVar2, y0.i0 i0Var) {
        return this.f5624g.f5633b.n(zVar, zVar2, i0Var);
    }

    @Override // k2.w
    public final void o(Set set) {
        HashSet hashSet = this.f5622d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f5622d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // k2.w
    public final void p(r rVar) {
        this.e.add(rVar);
    }

    @Override // k2.w
    public final void q(t1 t1Var) {
        this.f5624g.f5633b.q(t1Var);
    }

    @Override // k2.w
    public final void r(z zVar) {
        this.f5624g.f5633b.r(zVar);
    }

    @Override // k2.w
    public final g s(a1.c0 c0Var) {
        return this.f5624g.f5633b.s(c0Var);
    }

    @Override // k2.w
    public final void t() {
        this.f5624g.A++;
    }

    @Override // k2.w
    public final void u(r rVar) {
        HashSet hashSet = this.f5622d;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Set set = (Set) it.next();
                s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl", rVar);
                set.remove(rVar.z());
            }
        }
        LinkedHashSet linkedHashSet = this.e;
        if ((linkedHashSet instanceof t8.a) && !(linkedHashSet instanceof t8.b)) {
            s8.w.f("kotlin.collections.MutableCollection", linkedHashSet);
            throw null;
        }
        linkedHashSet.remove(rVar);
    }

    @Override // k2.w
    public final void v(z zVar) {
        this.f5624g.f5633b.v(zVar);
    }

    public final void w() {
        LinkedHashSet<r> linkedHashSet = this.e;
        if (!linkedHashSet.isEmpty()) {
            HashSet hashSet = this.f5622d;
            if (hashSet != null) {
                for (r rVar : linkedHashSet) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((Set) it.next()).remove(rVar.z());
                    }
                }
            }
            linkedHashSet.clear();
        }
    }
}
