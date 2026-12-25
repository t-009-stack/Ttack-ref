package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import com.oxprobabillity.hardtack.MainActivity;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q0 implements u0 {
    public final Application P;
    public final t0 Q;
    public final Bundle R;
    public final v S;
    public final b2.s T;

    public q0(Application application, MainActivity mainActivity, Bundle bundle) {
        t0 t0Var;
        this.T = (b2.s) mainActivity.S.R;
        this.S = mainActivity.P;
        this.R = bundle;
        this.P = application;
        if (application != null) {
            if (t0.S == null) {
                t0.S = new t0(application);
            }
            t0Var = t0.S;
            s8.j.c(t0Var);
        } else {
            t0Var = new t0(null);
        }
        this.Q = t0Var;
    }

    @Override // androidx.lifecycle.u0
    public final s0 a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public final s0 b(Class cls, String str) {
        Constructor a10;
        s0 b10;
        AutoCloseable autoCloseable;
        Application application;
        v vVar = this.S;
        if (vVar != null) {
            boolean isAssignableFrom = a.class.isAssignableFrom(cls);
            if (isAssignableFrom && this.P != null) {
                a10 = r0.a(cls, r0.f488a);
            } else {
                a10 = r0.a(cls, r0.f489b);
            }
            if (a10 == null) {
                if (this.P != null) {
                    return this.Q.a(cls);
                }
                if (a4.a.Q == null) {
                    a4.a.Q = new a4.a(8);
                }
                s8.j.c(a4.a.Q);
                return d8.h0.a(cls);
            }
            b2.s sVar = this.T;
            s8.j.c(sVar);
            j0 b11 = m0.b(sVar.g(str), this.R);
            k0 k0Var = new k0(str, b11);
            k0Var.c(vVar, sVar);
            o oVar = vVar.f495c;
            if (oVar != o.Q && oVar.compareTo(o.S) < 0) {
                vVar.a(new g(vVar, sVar));
            } else {
                sVar.F();
            }
            if (isAssignableFrom && (application = this.P) != null) {
                b10 = r0.b(cls, a10, application, b11);
            } else {
                b10 = r0.b(cls, a10, b11);
            }
            b10.getClass();
            a6.a aVar = b10.f490a;
            if (aVar != null) {
                if (aVar.f130d) {
                    a6.a.a(k0Var);
                    return b10;
                }
                synchronized (aVar.f127a) {
                    autoCloseable = (AutoCloseable) aVar.f128b.put("androidx.lifecycle.savedstate.vm.tag", k0Var);
                }
                a6.a.a(autoCloseable);
                return b10;
            }
            return b10;
        }
        throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.u0
    public final s0 e(Class cls, z5.c cVar) {
        Constructor a10;
        a4.a aVar = m0.f481d;
        LinkedHashMap linkedHashMap = cVar.f10615a;
        String str = (String) linkedHashMap.get(aVar);
        if (str != null) {
            if (linkedHashMap.get(m0.f478a) != null && linkedHashMap.get(m0.f479b) != null) {
                Application application = (Application) linkedHashMap.get(t0.T);
                boolean isAssignableFrom = a.class.isAssignableFrom(cls);
                if (isAssignableFrom && application != null) {
                    a10 = r0.a(cls, r0.f488a);
                } else {
                    a10 = r0.a(cls, r0.f489b);
                }
                if (a10 == null) {
                    return this.Q.e(cls, cVar);
                }
                if (isAssignableFrom && application != null) {
                    return r0.b(cls, a10, application, m0.c(cVar));
                }
                return r0.b(cls, a10, m0.c(cVar));
            }
            if (this.S != null) {
                return b(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    @Override // androidx.lifecycle.u0
    public final s0 f(s8.e eVar, z5.c cVar) {
        return e(f2.b.j(eVar), cVar);
    }
}
