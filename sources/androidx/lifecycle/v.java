package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f493a;

    /* renamed from: b, reason: collision with root package name */
    public o.a f494b;

    /* renamed from: c, reason: collision with root package name */
    public o f495c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f496d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f497f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f498g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f499h;

    /* renamed from: i, reason: collision with root package name */
    public final g9.d0 f500i;

    public v(t tVar, boolean z3) {
        new AtomicReference(null);
        this.f493a = z3;
        this.f494b = new o.a();
        o oVar = o.Q;
        this.f495c = oVar;
        this.f499h = new ArrayList();
        this.f496d = new WeakReference(tVar);
        this.f500i = g9.u.b(oVar);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.u, java.lang.Object] */
    public final void a(s sVar) {
        r gVar;
        Object obj;
        t tVar;
        n nVar;
        s8.j.f("observer", sVar);
        c("addObserver");
        o oVar = this.f495c;
        o oVar2 = o.P;
        if (oVar != oVar2) {
            oVar2 = o.Q;
        }
        ?? obj2 = new Object();
        HashMap hashMap = w.f502a;
        boolean z3 = sVar instanceof r;
        boolean z10 = sVar instanceof e;
        boolean z11 = false;
        int i10 = 1;
        if (z3 && z10) {
            gVar = new g((e) sVar, (r) sVar);
        } else if (z10) {
            gVar = new g((e) sVar, (r) null);
        } else if (z3) {
            gVar = (r) sVar;
        } else {
            Class<?> cls = sVar.getClass();
            if (w.b(cls) == 2) {
                Object obj3 = w.f503b.get(cls);
                s8.j.c(obj3);
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    i[] iVarArr = new i[size];
                    if (size <= 0) {
                        gVar = new e6.b(i10, iVarArr);
                    } else {
                        w.a((Constructor) list.get(0), sVar);
                        throw null;
                    }
                } else {
                    w.a((Constructor) list.get(0), sVar);
                    throw null;
                }
            } else {
                gVar = new g(sVar);
            }
        }
        obj2.f492b = gVar;
        obj2.f491a = oVar2;
        o.a aVar = this.f494b;
        o.c a10 = aVar.a(sVar);
        if (a10 != null) {
            obj = a10.Q;
        } else {
            HashMap hashMap2 = aVar.T;
            o.c cVar = new o.c(sVar, obj2);
            aVar.S++;
            o.c cVar2 = aVar.Q;
            if (cVar2 == null) {
                aVar.P = cVar;
                aVar.Q = cVar;
            } else {
                cVar2.R = cVar;
                cVar.S = cVar2;
                aVar.Q = cVar;
            }
            hashMap2.put(sVar, cVar);
            obj = null;
        }
        if (((u) obj) != null || (tVar = (t) this.f496d.get()) == null) {
            return;
        }
        if (this.e != 0 || this.f497f) {
            z11 = true;
        }
        o b10 = b(sVar);
        this.e++;
        while (obj2.f491a.compareTo(b10) < 0 && this.f494b.T.containsKey(sVar)) {
            o oVar3 = obj2.f491a;
            ArrayList arrayList = this.f499h;
            arrayList.add(oVar3);
            l lVar = n.Companion;
            o oVar4 = obj2.f491a;
            lVar.getClass();
            s8.j.f("state", oVar4);
            int ordinal = oVar4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        nVar = null;
                    } else {
                        nVar = n.ON_RESUME;
                    }
                } else {
                    nVar = n.ON_START;
                }
            } else {
                nVar = n.ON_CREATE;
            }
            if (nVar != null) {
                obj2.a(tVar, nVar);
                arrayList.remove(arrayList.size() - 1);
                b10 = b(sVar);
            } else {
                throw new IllegalStateException("no event up from " + obj2.f491a);
            }
        }
        if (!z11) {
            g();
        }
        this.e--;
    }

    public final o b(s sVar) {
        o.c cVar;
        o oVar;
        HashMap hashMap = this.f494b.T;
        o oVar2 = null;
        if (hashMap.containsKey(sVar)) {
            cVar = ((o.c) hashMap.get(sVar)).S;
        } else {
            cVar = null;
        }
        if (cVar != null) {
            oVar = ((u) cVar.Q).f491a;
        } else {
            oVar = null;
        }
        ArrayList arrayList = this.f499h;
        if (!arrayList.isEmpty()) {
            oVar2 = (o) arrayList.get(arrayList.size() - 1);
        }
        o oVar3 = this.f495c;
        s8.j.f("state1", oVar3);
        if (oVar == null || oVar.compareTo(oVar3) >= 0) {
            oVar = oVar3;
        }
        if (oVar2 != null && oVar2.compareTo(oVar) < 0) {
            return oVar2;
        }
        return oVar;
    }

    public final void c(String str) {
        if (this.f493a) {
            n.a.G().f6672h.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            } else {
                throw new IllegalStateException(e2.a.t("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void d(n nVar) {
        s8.j.f("event", nVar);
        c("handleLifecycleEvent");
        e(nVar.a());
    }

    public final void e(o oVar) {
        if (this.f495c != oVar) {
            t tVar = (t) this.f496d.get();
            o oVar2 = this.f495c;
            s8.j.f("current", oVar2);
            if (oVar2 == o.Q && oVar == o.P) {
                throw new IllegalStateException(("State must be at least '" + o.R + "' to be moved to '" + oVar + "' in component " + tVar).toString());
            }
            o oVar3 = o.P;
            if (oVar2 == oVar3 && oVar2 != oVar) {
                throw new IllegalStateException(("State is '" + oVar3 + "' and cannot be moved to `" + oVar + "` in component " + tVar).toString());
            }
            this.f495c = oVar;
            if (!this.f497f && this.e == 0) {
                this.f497f = true;
                g();
                this.f497f = false;
                if (this.f495c == oVar3) {
                    this.f494b = new o.a();
                    return;
                }
                return;
            }
            this.f498g = true;
        }
    }

    public final void f(s sVar) {
        s8.j.f("observer", sVar);
        c("removeObserver");
        this.f494b.b(sVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r12.f498g = false;
        r12.f500i.g(r12.f495c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.v.g():void");
    }
}
