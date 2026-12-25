package gb;

import android.content.Context;
import android.os.Trace;
import android.view.MotionEvent;
import androidx.lifecycle.t;
import b1.e2;
import f0.a0;
import f0.c0;
import f0.l0;
import f0.w;
import f0.x;
import f0.x2;
import f0.z0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import z.p1;
import z.s;
import z.v;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3942a;

    /* renamed from: b, reason: collision with root package name */
    public Object f3943b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3944c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f3945d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public Object f3946f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f3947g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f3948h;

    public a() {
        t0.f fVar;
        this.f3942a = new Object();
        this.f3944c = i0.k.R;
        synchronized (t0.f.f8550f) {
            try {
                if (t0.f.f8551g == null) {
                    t0.f.f8551g = new t0.f();
                }
                fVar = t0.f.f8551g;
            } catch (Throwable th) {
                throw th;
            }
        }
        s8.j.e("getInstance(...)", fVar);
        this.f3945d = fVar;
        this.f3947g = new HashMap();
        this.f3948h = new HashSet();
    }

    public static final w a(a aVar, z.p pVar) {
        Iterator it = pVar.f10519a.iterator();
        s8.j.e("iterator(...)", it);
        while (it.hasNext()) {
            Object next = it.next();
            s8.j.e("next(...)", next);
            f0.h hVar = z.n.f10496a;
            if (!s8.j.b(hVar, hVar)) {
                synchronized (z0.f3317a) {
                }
                s8.j.c((Context) aVar.f3946f);
            }
        }
        return x.f3311a;
    }

    public static final void b(a aVar, int i10) {
        int i11;
        boolean z3;
        s sVar = (s) aVar.e;
        if (sVar != null) {
            s.m mVar = sVar.f10551g;
            if (mVar != null) {
                x.a aVar2 = mVar.f8204b;
                synchronized (aVar2.f9223a) {
                    try {
                        int i12 = aVar2.f9228g;
                        if (i10 == i12) {
                            return;
                        }
                        aVar2.f9228g = i10;
                        ArrayList arrayList = new ArrayList(aVar2.f9225c);
                        if (i12 == 2 && i10 != 2) {
                            aVar2.f9227f.clear();
                        }
                        int size = arrayList.size();
                        int i13 = 0;
                        while (i13 < size) {
                            Object obj = arrayList.get(i13);
                            i13++;
                            l0 l0Var = (l0) obj;
                            synchronized (l0Var.f3232b) {
                                boolean z10 = true;
                                if (i10 == 2) {
                                    i11 = 2;
                                } else {
                                    i11 = 1;
                                }
                                l0Var.f3233c = i11;
                                if (i12 != 2 && i10 == 2) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (i12 != 2 || i10 == 2) {
                                    z10 = false;
                                }
                                if (z3 || z10) {
                                    l0Var.b();
                                }
                            }
                        }
                        return;
                    } finally {
                    }
                }
            }
            throw new IllegalStateException("CameraX not initialized yet.");
        }
    }

    public static t0.b c(a aVar, t tVar, z.p pVar, d6.a aVar2) {
        t0.b bVar;
        Collection unmodifiableCollection;
        boolean contains;
        v vVar = v.S;
        Trace.beginSection(f2.d.E("CX:bindToLifecycle-internal"));
        try {
            f2.a.e();
            s sVar = (s) aVar.e;
            s8.j.c(sVar);
            c0 c10 = pVar.c(sVar.f10546a.c());
            s8.j.e("select(...)", c10);
            c10.n(true);
            f0.c d10 = aVar.d(pVar);
            f0.h hVar = ((w) d10.f3135c).P;
            s8.j.e("getCompatibilityId(...)", hVar);
            String g5 = d10.f3124a.g();
            s8.j.e("getCameraId(...)", g5);
            z.o oVar = new z.o(z.c.L(g5), hVar);
            t0.f fVar = (t0.f) aVar.f3945d;
            synchronized (fVar.f8552a) {
                bVar = (t0.b) fVar.f8553b.get(new t0.a(System.identityHashCode(tVar), oVar));
            }
            t0.f fVar2 = (t0.f) aVar.f3945d;
            synchronized (fVar2.f8552a) {
                unmodifiableCollection = Collections.unmodifiableCollection(fVar2.f8553b.values());
            }
            for (p1 p1Var : (List) aVar2.U) {
                for (Object obj : unmodifiableCollection) {
                    s8.j.e("next(...)", obj);
                    t0.b bVar2 = (t0.b) obj;
                    synchronized (bVar2.P) {
                        contains = ((ArrayList) bVar2.R.z()).contains(p1Var);
                    }
                    if (contains && !s8.j.b(bVar2.m(), tVar)) {
                        throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{p1Var}, 1)));
                    }
                }
            }
            if (bVar == null) {
                t0.f fVar3 = (t0.f) aVar.f3945d;
                s sVar2 = (s) aVar.e;
                s8.j.c(sVar2);
                e2 e2Var = sVar2.f10555k;
                if (e2Var != null) {
                    bVar = fVar3.b(tVar, new j0.g(c10, null, d10, null, vVar, vVar, (x.a) e2Var.Q, (b2.s) e2Var.S, (x2) e2Var.R));
                } else {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
            }
            if (!((List) aVar2.U).isEmpty()) {
                t0.f fVar4 = (t0.f) aVar.f3945d;
                s sVar3 = (s) aVar.e;
                s8.j.c(sVar3);
                s.m mVar = sVar3.f10551g;
                if (mVar != null) {
                    fVar4.a(bVar, aVar2, mVar.f8204b);
                    ((HashSet) aVar.f3948h).add(new t0.a(System.identityHashCode(tVar), oVar));
                } else {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
            }
            return bVar;
        } finally {
            Trace.endSection();
        }
    }

    public f0.c d(z.p pVar) {
        Object obj;
        Trace.beginSection(f2.d.E("CX:getCameraInfo"));
        try {
            s sVar = (s) this.e;
            s8.j.c(sVar);
            a0 o10 = pVar.c(sVar.f10546a.c()).o();
            s8.j.e("getCameraInfoInternal(...)", o10);
            w a10 = a(this, pVar);
            String g5 = o10.g();
            s8.j.e("getCameraId(...)", g5);
            z.o oVar = new z.o(z.c.L(g5), a10.P);
            synchronized (this.f3942a) {
                obj = ((HashMap) this.f3947g).get(oVar);
                if (obj == null) {
                    obj = new f0.c(o10, a10);
                    ((HashMap) this.f3947g).put(oVar, obj);
                }
            }
            return (f0.c) obj;
        } finally {
            Trace.endSection();
        }
    }

    public boolean e(MotionEvent motionEvent) {
        ArrayList arrayList = (ArrayList) this.f3943b;
        int size = arrayList.size();
        boolean z3 = false;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            b bVar = (b) obj;
            MotionEvent motionEvent2 = bVar.e;
            if (motionEvent2 != null) {
                motionEvent2.recycle();
                bVar.e = null;
            }
            MotionEvent motionEvent3 = bVar.f3952d;
            if (motionEvent3 != null) {
                bVar.e = MotionEvent.obtain(motionEvent3);
                bVar.f3952d.recycle();
                bVar.f3952d = null;
            }
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            bVar.f3952d = obtain;
            bVar.f3953f = obtain.getEventTime() - bVar.f3952d.getDownTime();
            if (bVar.a(motionEvent)) {
                z3 = true;
            }
        }
        return z3;
    }

    public void f() {
        Trace.beginSection(f2.d.E("CX:unbindAll"));
        try {
            f2.a.e();
            b(this, 0);
            ((t0.f) this.f3945d).i((HashSet) this.f3948h);
        } finally {
            Trace.endSection();
        }
    }

    public a(Context context) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.f3942a = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.f3943b = arrayList3;
        arrayList2.addAll(arrayList);
        i iVar = new i(context, this);
        this.e = iVar;
        q qVar = new q(context, this);
        this.f3945d = qVar;
        i iVar2 = new i(context, this);
        this.f3946f = iVar2;
        i iVar3 = new i(context, this);
        f fVar = new f(context, this);
        this.f3947g = fVar;
        d dVar = new d(context, this);
        this.f3948h = dVar;
        o oVar = new o(context, this);
        this.f3944c = oVar;
        arrayList3.add(iVar);
        arrayList3.add(qVar);
        arrayList3.add(iVar2);
        arrayList3.add(iVar3);
        arrayList3.add(fVar);
        arrayList3.add(dVar);
        arrayList3.add(oVar);
        int size = arrayList3.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList3.get(i10);
            i10++;
            b bVar = (b) obj;
            if (bVar instanceof f) {
                f fVar2 = (f) bVar;
                fVar2.f3970j = fVar2.f3949a.getResources().getDimension(2131099746);
            }
            if (bVar instanceof q) {
                q qVar2 = (q) bVar;
                qVar2.E = qVar2.f3949a.getResources().getDimension(2131099743);
            }
            if (bVar instanceof k) {
                k kVar = (k) bVar;
                kVar.f3993w = kVar.f3949a.getResources().getDimension(2131099744);
                kVar.f3992v = 20.0f;
            }
            if (bVar instanceof l) {
                l lVar = (l) bVar;
                lVar.f3997w = lVar.f3949a.getResources().getDimension(2131099744);
                lVar.f3996v = 20.0f;
            }
            if (bVar instanceof g) {
                g gVar = (g) bVar;
                gVar.f3977q = gVar.f3949a.getResources().getDimension(2131099742);
                gVar.f3976p = 150L;
            }
            if (bVar instanceof j) {
                ((j) bVar).f3988v = 15.3f;
            }
        }
    }
}
