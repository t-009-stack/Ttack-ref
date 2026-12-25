package androidx.lifecycle;

import android.os.Looper;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class z {

    /* renamed from: k, reason: collision with root package name */
    public static final Object f508k = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Object f509a;

    /* renamed from: b, reason: collision with root package name */
    public final o.f f510b;

    /* renamed from: c, reason: collision with root package name */
    public int f511c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f512d;
    public volatile Object e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Object f513f;

    /* renamed from: g, reason: collision with root package name */
    public int f514g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f515h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f516i;

    /* renamed from: j, reason: collision with root package name */
    public final x f517j;

    public z(Object obj) {
        this.f509a = new Object();
        this.f510b = new o.f();
        this.f511c = 0;
        this.f513f = f508k;
        this.f517j = new x(0, this);
        this.e = obj;
        this.f514g = 0;
    }

    public static void a(String str) {
        n.a.G().f6672h.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
        } else {
            throw new IllegalStateException(e2.a.t("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(y yVar) {
        if (this.f515h) {
            this.f516i = true;
            return;
        }
        this.f515h = true;
        do {
            this.f516i = false;
            if (yVar != null) {
                if (yVar.f505b) {
                    int i10 = yVar.f506c;
                    int i11 = this.f514g;
                    if (i10 < i11) {
                        yVar.f506c = i11;
                        yVar.f504a.a(this.e);
                    }
                }
                yVar = null;
            } else {
                o.f fVar = this.f510b;
                fVar.getClass();
                o.d dVar = new o.d(fVar);
                fVar.R.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    y yVar2 = (y) ((Map.Entry) dVar.next()).getValue();
                    if (yVar2.f505b) {
                        int i12 = yVar2.f506c;
                        int i13 = this.f514g;
                        if (i12 < i13) {
                            yVar2.f506c = i13;
                            yVar2.f504a.a(this.e);
                        }
                    }
                    if (this.f516i) {
                        break;
                    }
                }
            }
        } while (this.f516i);
        this.f515h = false;
    }

    public Object c() {
        Object obj = this.e;
        if (obj != f508k) {
            return obj;
        }
        return null;
    }

    public final void d(c0 c0Var) {
        Object obj;
        a("observeForever");
        y yVar = new y(this, c0Var);
        o.f fVar = this.f510b;
        o.c a10 = fVar.a(c0Var);
        if (a10 != null) {
            obj = a10.Q;
        } else {
            o.c cVar = new o.c(c0Var, yVar);
            fVar.S++;
            o.c cVar2 = fVar.Q;
            if (cVar2 == null) {
                fVar.P = cVar;
                fVar.Q = cVar;
            } else {
                cVar2.R = cVar;
                cVar.S = cVar2;
                fVar.Q = cVar;
            }
            obj = null;
        }
        if (((y) obj) != null) {
            return;
        }
        yVar.a(true);
    }

    public final void g(c0 c0Var) {
        a("removeObserver");
        y yVar = (y) this.f510b.b(c0Var);
        if (yVar == null) {
            return;
        }
        yVar.a(false);
    }

    public abstract void h(Object obj);

    public z() {
        this.f509a = new Object();
        this.f510b = new o.f();
        this.f511c = 0;
        Object obj = f508k;
        this.f513f = obj;
        this.f517j = new x(0, this);
        this.e = obj;
        this.f514g = -1;
    }

    public void e() {
    }

    public void f() {
    }
}
