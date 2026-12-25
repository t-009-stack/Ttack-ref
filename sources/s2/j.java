package s2;

import android.os.Trace;
import com.oxprobabillity.hardtack.zl;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;
import k2.a2;
import k2.b2;
import y0.i0;
import y0.p0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public Object f8475a;

    /* renamed from: b, reason: collision with root package name */
    public Object f8476b;

    /* renamed from: c, reason: collision with root package name */
    public Object f8477c;

    /* renamed from: d, reason: collision with root package name */
    public Object f8478d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public Object f8479f;

    /* renamed from: g, reason: collision with root package name */
    public Object f8480g;

    /* renamed from: h, reason: collision with root package name */
    public Object f8481h;

    /* renamed from: i, reason: collision with root package name */
    public Object f8482i;

    /* renamed from: j, reason: collision with root package name */
    public Object f8483j;

    /* renamed from: k, reason: collision with root package name */
    public Serializable f8484k;

    public j() {
        m2.e eVar = new m2.e(new b2[16]);
        this.f8477c = eVar;
        i0 i0Var = p0.f9598a;
        this.f8480g = new i0();
        this.f8478d = eVar;
        this.e = new m2.e(new Object[16]);
        this.f8479f = new m2.e(new r8.a[16]);
    }

    public static final boolean f(b2 b2Var, m2.e eVar) {
        Object[] objArr = eVar.P;
        int i10 = eVar.R;
        for (int i11 = 0; i11 < i10; i11++) {
            a2 a2Var = ((b2) objArr[i11]).f5540a;
            if (a2Var instanceof f) {
                m2.e eVar2 = ((f) a2Var).Q;
                if (eVar2.j(b2Var) || f(b2Var, eVar2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void a() {
        this.f8475a = null;
        this.f8476b = null;
        m2.e eVar = (m2.e) this.f8477c;
        eVar.g();
        ((i0) this.f8480g).b();
        this.f8478d = eVar;
        ((m2.e) this.e).g();
        ((m2.e) this.f8479f).g();
        this.f8481h = null;
        this.f8483j = null;
        this.f8484k = null;
    }

    public void b() {
        Set set = (Set) this.f8475a;
        if (set != null && !set.isEmpty()) {
            Trace.beginSection("Compose:abandons");
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    a2 a2Var = (a2) it.next();
                    it.remove();
                    a2Var.b();
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    public void c() {
        m2.e eVar = (m2.e) this.f8477c;
        m2.e eVar2 = (m2.e) this.e;
        Set set = (Set) this.f8475a;
        if (set != null) {
            this.f8482i = null;
            if (eVar2.R != 0) {
                Trace.beginSection("Compose:onForgotten");
                try {
                    i0 i0Var = (i0) this.f8481h;
                    int i10 = eVar2.R;
                    while (true) {
                        i10--;
                        if (-1 >= i10) {
                            break;
                        }
                        Object obj = eVar2.P[i10];
                        try {
                            if (obj instanceof b2) {
                                a2 a2Var = ((b2) obj).f5540a;
                                set.remove(a2Var);
                                a2Var.d();
                            }
                            if (obj instanceof k2.i) {
                                if (i0Var != null && i0Var.c(obj)) {
                                    ((k2.i) obj).f();
                                } else {
                                    ((k2.i) obj).g();
                                }
                            }
                        } catch (Throwable th) {
                            x2.d dVar = (x2.d) this.f8476b;
                            if (dVar != null) {
                                f2.b.H(th, new zl(28, dVar, obj));
                            }
                            throw th;
                        }
                    }
                } finally {
                    Trace.endSection();
                }
            }
            if (eVar.R != 0) {
                Trace.beginSection("Compose:onRemembered");
                try {
                    Set set2 = (Set) this.f8475a;
                    if (set2 != null) {
                        Object[] objArr = eVar.P;
                        int i11 = eVar.R;
                        for (int i12 = 0; i12 < i11; i12++) {
                            b2 b2Var = (b2) objArr[i12];
                            a2 a2Var2 = b2Var.f5540a;
                            set2.remove(a2Var2);
                            try {
                                a2Var2.a();
                            } catch (Throwable th2) {
                                x2.d dVar2 = (x2.d) this.f8476b;
                                if (dVar2 != null) {
                                    f2.b.H(th2, new zl(28, dVar2, b2Var));
                                }
                                throw th2;
                            }
                        }
                    }
                } finally {
                }
            }
        }
    }

    public void d() {
        m2.e eVar = (m2.e) this.f8479f;
        if (eVar.R != 0) {
            Trace.beginSection("Compose:sideeffects");
            try {
                Object[] objArr = eVar.P;
                int i10 = eVar.R;
                for (int i11 = 0; i11 < i10; i11++) {
                    ((r8.a) objArr[i11]).a();
                }
                eVar.g();
            } finally {
                Trace.endSection();
            }
        }
    }

    public void e(b2 b2Var) {
        m2.e eVar = (m2.e) this.f8477c;
        if (((i0) this.f8480g).c(b2Var)) {
            ((i0) this.f8480g).l(b2Var);
            if (!((m2.e) this.f8478d).j(b2Var) && !eVar.j(b2Var)) {
                f(b2Var, eVar);
            }
            Set set = (Set) this.f8475a;
            if (set != null) {
                set.add(b2Var.f5540a);
                return;
            }
            return;
        }
        i0 i0Var = (i0) this.f8482i;
        if (i0Var != null && i0Var.c(b2Var)) {
            return;
        }
        ((m2.e) this.e).b(b2Var);
    }

    public String g() {
        if (((String) this.f8475a).length() > 0) {
            return (String) this.f8475a;
        }
        if (((String) this.f8476b).length() > 0) {
            return (String) this.f8476b;
        }
        if (((String) this.f8479f).length() > 0) {
            return (String) this.f8479f;
        }
        if (((String) this.f8480g).length() > 0) {
            return (String) this.f8480g;
        }
        if (((String) this.f8477c).length() > 0) {
            return (String) this.f8477c;
        }
        if (((String) this.e).length() > 0) {
            return (String) this.e;
        }
        if (((String) this.f8483j).length() > 0) {
            return (String) this.f8483j;
        }
        if (((String) this.f8484k).length() > 0) {
            return (String) this.f8484k;
        }
        if (((String) this.f8481h).length() > 0) {
            return (String) this.f8481h;
        }
        return "poi";
    }

    public void h(Set set, x2.d dVar) {
        a();
        this.f8475a = set;
        this.f8476b = dVar;
    }
}
