package t0;

import androidx.lifecycle.o;
import androidx.lifecycle.t;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f {

    /* renamed from: f, reason: collision with root package name */
    public static final Object f8550f = new Object();

    /* renamed from: g, reason: collision with root package name */
    public static f f8551g;

    /* renamed from: a, reason: collision with root package name */
    public final Object f8552a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f8553b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f8554c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f8555d = new ArrayDeque();
    public x.a e;

    public final void a(b bVar, d6.a aVar, x.a aVar2) {
        boolean z3;
        synchronized (this.f8552a) {
            try {
                boolean z10 = true;
                f2.c.e(!((List) aVar.U).isEmpty());
                this.e = aVar2;
                t m10 = bVar.m();
                e c10 = c(m10);
                if (c10 == null) {
                    return;
                }
                Set set = (Set) this.f8554c.get(c10);
                x.a aVar3 = this.e;
                if (aVar3 == null || aVar3.b() != 2) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        b bVar2 = (b) this.f8553b.get((a) it.next());
                        bVar2.getClass();
                        if (!bVar2.equals(bVar) && !bVar2.p().isEmpty()) {
                            synchronized (bVar2.P) {
                                d6.a aVar4 = bVar2.T;
                                if (aVar4 == null) {
                                    z3 = false;
                                } else {
                                    z3 = aVar4.P;
                                }
                            }
                            if (!z3 && !aVar.P) {
                                bVar2.t();
                            } else {
                                throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner. Please unbind first.");
                            }
                        }
                    }
                }
                try {
                    bVar.f(aVar);
                    if (m10.g().f495c.compareTo(o.S) < 0) {
                        z10 = false;
                    }
                    if (z10) {
                        f(m10);
                    }
                } catch (j0.e e) {
                    throw new IllegalArgumentException(e);
                }
            } finally {
            }
        }
    }

    public final b b(t tVar, j0.g gVar) {
        boolean z3;
        synchronized (this.f8552a) {
            try {
                if (this.f8553b.get(new a(System.identityHashCode(tVar), gVar.S)) == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                f2.c.d("LifecycleCamera already exists for the given LifecycleOwner and set of cameras", z3);
                b bVar = new b(tVar, gVar);
                if (((ArrayList) gVar.z()).isEmpty()) {
                    bVar.s();
                }
                if (tVar.g().f495c == o.P) {
                    return bVar;
                }
                e(bVar);
                return bVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final e c(t tVar) {
        synchronized (this.f8552a) {
            try {
                for (e eVar : this.f8554c.keySet()) {
                    if (tVar.equals(eVar.Q)) {
                        return eVar;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d(t tVar) {
        synchronized (this.f8552a) {
            try {
                e c10 = c(tVar);
                if (c10 == null) {
                    return false;
                }
                Iterator it = ((Set) this.f8554c.get(c10)).iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.f8553b.get((a) it.next());
                    bVar.getClass();
                    if (!bVar.p().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(b bVar) {
        Set hashSet;
        synchronized (this.f8552a) {
            try {
                t m10 = bVar.m();
                a aVar = new a(System.identityHashCode(m10), bVar.R.S);
                e c10 = c(m10);
                if (c10 != null) {
                    hashSet = (Set) this.f8554c.get(c10);
                } else {
                    hashSet = new HashSet();
                }
                hashSet.add(aVar);
                this.f8553b.put(aVar, bVar);
                if (c10 == null) {
                    e eVar = new e(m10, this);
                    this.f8554c.put(eVar, hashSet);
                    m10.g().a(eVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(t tVar) {
        synchronized (this.f8552a) {
            try {
                if (!d(tVar)) {
                    return;
                }
                if (this.f8555d.isEmpty()) {
                    this.f8555d.push(tVar);
                } else {
                    x.a aVar = this.e;
                    if (aVar == null || aVar.b() != 2) {
                        t tVar2 = (t) this.f8555d.peek();
                        if (!tVar.equals(tVar2)) {
                            h(tVar2);
                            this.f8555d.remove(tVar);
                            this.f8555d.push(tVar);
                        }
                    }
                }
                l(tVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(t tVar) {
        synchronized (this.f8552a) {
            try {
                this.f8555d.remove(tVar);
                h(tVar);
                if (!this.f8555d.isEmpty()) {
                    l((t) this.f8555d.peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(t tVar) {
        synchronized (this.f8552a) {
            try {
                e c10 = c(tVar);
                if (c10 == null) {
                    return;
                }
                Iterator it = ((Set) this.f8554c.get(c10)).iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.f8553b.get((a) it.next());
                    bVar.getClass();
                    bVar.s();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Set] */
    public final void i(HashSet hashSet) {
        HashSet hashSet2 = hashSet;
        synchronized (this.f8552a) {
            if (hashSet == null) {
                try {
                    hashSet2 = this.f8553b.keySet();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = hashSet2.iterator();
            while (it.hasNext()) {
                b bVar = (b) this.f8553b.get((a) it.next());
                if (bVar != null) {
                    bVar.t();
                    g(bVar.m());
                }
            }
        }
    }

    public final void j(b bVar) {
        synchronized (this.f8552a) {
            try {
                t m10 = bVar.m();
                a aVar = new a(System.identityHashCode(m10), bVar.R.S);
                this.f8553b.remove(aVar);
                HashSet hashSet = new HashSet();
                for (e eVar : this.f8554c.keySet()) {
                    if (m10.equals(eVar.Q)) {
                        Set set = (Set) this.f8554c.get(eVar);
                        set.remove(aVar);
                        if (set.isEmpty()) {
                            hashSet.add(eVar.Q);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    k((t) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(t tVar) {
        synchronized (this.f8552a) {
            try {
                e c10 = c(tVar);
                if (c10 == null) {
                    return;
                }
                g(tVar);
                Iterator it = ((Set) this.f8554c.get(c10)).iterator();
                while (it.hasNext()) {
                    this.f8553b.remove((a) it.next());
                }
                this.f8554c.remove(c10);
                c10.Q.g().f(c10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(t tVar) {
        synchronized (this.f8552a) {
            try {
                Iterator it = ((Set) this.f8554c.get(c(tVar))).iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.f8553b.get((a) it.next());
                    bVar.getClass();
                    if (!bVar.p().isEmpty()) {
                        bVar.u();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
