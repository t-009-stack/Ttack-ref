package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t0 extends a4.a {
    public static t0 S;
    public static final a4.a T = new a4.a(7);
    public final Application R;

    public t0(Application application) {
        super(8);
        this.R = application;
    }

    @Override // a4.a, androidx.lifecycle.u0
    public final s0 a(Class cls) {
        Application application = this.R;
        if (application != null) {
            return t(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // a4.a, androidx.lifecycle.u0
    public final s0 e(Class cls, z5.c cVar) {
        if (this.R != null) {
            return a(cls);
        }
        Application application = (Application) cVar.f10615a.get(T);
        if (application != null) {
            return t(cls, application);
        }
        if (!a.class.isAssignableFrom(cls)) {
            return d8.h0.a(cls);
        }
        throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
    }

    public final s0 t(Class cls, Application application) {
        if (a.class.isAssignableFrom(cls)) {
            try {
                s0 s0Var = (s0) cls.getConstructor(Application.class).newInstance(application);
                s8.j.c(s0Var);
                return s0Var;
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (NoSuchMethodException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            }
        }
        return d8.h0.a(cls);
    }
}
