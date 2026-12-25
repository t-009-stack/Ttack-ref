package f0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f3167a;

    /* renamed from: c, reason: collision with root package name */
    public s.m f3169c;

    /* renamed from: d, reason: collision with root package name */
    public j0 f3170d;
    public d6.a e;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3168b = new Object();

    /* renamed from: f, reason: collision with root package name */
    public final e0 f3171f = new e0(0, this);

    /* renamed from: g, reason: collision with root package name */
    public volatile Object f3172g = d8.v.P;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f3173h = new AtomicBoolean(false);

    /* renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f3174i = new CopyOnWriteArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final CopyOnWriteArrayList f3175j = new CopyOnWriteArrayList();

    /* renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f3176k = new LinkedHashMap();

    public f0(Executor executor) {
        this.f3167a = executor;
    }

    public final void a(String str) {
        j0 j0Var = this.f3170d;
        if (j0Var == null) {
            return;
        }
        try {
            a0 o10 = j0Var.b(str).o();
            s8.j.e("getCameraInfoInternal(...)", o10);
            d(o10);
        } catch (IllegalArgumentException unused) {
            f2.c.T("CameraPresencePrvdr", "CameraInternal not found for " + str + ". Cannot setup state observer.");
        }
    }

    public final void b(Set set, Set set2) {
        boolean isEmpty = set.isEmpty();
        CopyOnWriteArrayList copyOnWriteArrayList = this.f3175j;
        if (!isEmpty) {
            f2.c.I("CameraPresencePrvdr", "Notifying " + set.size() + " cameras added.");
            Iterator it = copyOnWriteArrayList.iterator();
            if (it.hasNext()) {
                throw a1.a.k(it);
            }
        }
        if (!set2.isEmpty()) {
            f2.c.I("CameraPresencePrvdr", "Notifying " + set2.size() + " cameras removed.");
            Iterator it2 = copyOnWriteArrayList.iterator();
            if (it2.hasNext()) {
                throw a1.a.k(it2);
            }
        }
    }

    public final void c(String str) {
        synchronized (this.f3168b) {
            androidx.lifecycle.c0 c0Var = (androidx.lifecycle.c0) this.f3176k.remove(str);
            j0 j0Var = this.f3170d;
            if (c0Var != null && j0Var != null) {
                try {
                    f2.g.N().execute(new a3.d(5, j0Var.b(str), c0Var));
                    f2.c.q("CameraPresencePrvdr", "Removed state observer for: " + str);
                } catch (IllegalArgumentException unused) {
                }
            }
        }
    }

    public final void d(a0 a0Var) {
        final String g5 = a0Var.g();
        s8.j.e("getCameraId(...)", g5);
        if (!this.f3173h.get()) {
            return;
        }
        synchronized (this.f3168b) {
            if (this.f3176k.containsKey(g5)) {
                return;
            }
            androidx.lifecycle.c0 c0Var = new androidx.lifecycle.c0() { // from class: f0.d0
                @Override // androidx.lifecycle.c0
                public final void a(Object obj) {
                    z.e eVar;
                    int i10;
                    z.d dVar = (z.d) obj;
                    f0 f0Var = f0.this;
                    if (!f0Var.f3173h.get()) {
                        f2.c.q("CameraPresencePrvdr", "Ignore camera state change handling since already stop monitoring");
                        return;
                    }
                    Integer num = null;
                    if (dVar != null) {
                        eVar = dVar.f10441b;
                    } else {
                        eVar = null;
                    }
                    if (eVar == null) {
                        if (dVar != null) {
                            i10 = dVar.f10440a;
                        } else {
                            i10 = 0;
                        }
                        if (i10 != 5) {
                            return;
                        }
                    }
                    StringBuilder m10 = e2.a.m("Camera ", g5, " state changed to ");
                    m10.append(e2.a.u(dVar.f10440a));
                    m10.append(" with error: ");
                    z.e eVar2 = dVar.f10441b;
                    if (eVar2 != null) {
                        num = Integer.valueOf(eVar2.f10443a);
                    }
                    m10.append(num);
                    m10.append(". Triggering refresh.");
                    f2.c.T("CameraPresencePrvdr", m10.toString());
                    d6.a aVar = f0Var.e;
                    if (aVar != null) {
                        aVar.f();
                    }
                }
            };
            f2.g.N().execute(new a3.d(6, a0Var, c0Var));
            this.f3176k.put(g5, c0Var);
            f2.c.q("CameraPresencePrvdr", "Registered state observer for camera: ".concat(g5));
        }
    }

    public final void e() {
        if (!this.f3173h.getAndSet(false)) {
            f2.c.q("CameraPresencePrvdr", "Shutdown called when not monitoring. Ignoring.");
            return;
        }
        f2.c.I("CameraPresencePrvdr", "Shutting down CameraPresenceProvider monitoring.");
        d6.a aVar = this.e;
        if (aVar != null) {
            aVar.a(this.f3171f);
        }
        synchronized (this.f3168b) {
            if (!this.f3176k.isEmpty()) {
                Map N = d8.c0.N(this.f3176k);
                this.f3176k.clear();
                j0 j0Var = this.f3170d;
                if (j0Var != null) {
                    LinkedHashSet c10 = j0Var.c();
                    ArrayList arrayList = new ArrayList(d8.p.T(c10, 10));
                    Iterator it = c10.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((c0) it.next()).o());
                    }
                    f2.c.q("CameraPresencePrvdr", "Clearing all " + N.size() + " state observers.");
                    ArrayList arrayList2 = new ArrayList(N.size());
                    for (Map.Entry entry : N.entrySet()) {
                        f2.g.N().execute(new com.oxprobabillity.hardtack.l0(arrayList, (androidx.lifecycle.c0) entry.getValue(), (String) entry.getKey(), 3));
                        arrayList2.add(c8.a0.f1343a);
                    }
                }
            }
        }
        this.f3174i.clear();
        this.f3175j.clear();
        this.f3172g = d8.v.P;
        this.f3169c = null;
        this.f3170d = null;
    }

    public final void f(s.m mVar, j0 j0Var) {
        s8.j.f("cameraFactory", mVar);
        s8.j.f("cameraRepository", j0Var);
        if (this.f3173h.compareAndSet(false, true)) {
            f2.c.I("CameraPresencePrvdr", "Starting CameraPresenceProvider monitoring.");
            LinkedHashSet<String> a10 = mVar.a();
            ArrayList arrayList = new ArrayList(d8.p.T(a10, 10));
            for (String str : a10) {
                s8.j.c(str);
                arrayList.add(new z.o(z.c.L(str), null));
            }
            this.f3172g = arrayList;
            this.f3169c = mVar;
            this.f3170d = j0Var;
            d6.a aVar = mVar.f8211j;
            this.e = aVar;
            if (aVar != null) {
                aVar.c(this.f3167a, this.f3171f);
            }
        }
    }
}
