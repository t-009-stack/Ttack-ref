package j8;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a implements h8.c, d, Serializable {
    public final h8.c P;

    public a(h8.c cVar) {
        this.P = cVar;
    }

    public d f() {
        h8.c cVar = this.P;
        if (cVar instanceof d) {
            return (d) cVar;
        }
        return null;
    }

    public h8.c m(h8.c cVar, Object obj) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public StackTraceElement n() {
        int i10;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        Object obj;
        Integer num;
        int i11;
        e eVar = (e) getClass().getAnnotation(e.class);
        String str2 = null;
        if (eVar == null || eVar.v() < 1) {
            return null;
        }
        int i12 = -1;
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(this);
            if (obj2 instanceof Integer) {
                num = (Integer) obj2;
            } else {
                num = null;
            }
            if (num != null) {
                i11 = num.intValue();
            } else {
                i11 = 0;
            }
            i10 = i11 - 1;
        } catch (Exception unused) {
            i10 = -1;
        }
        if (i10 >= 0) {
            i12 = eVar.l()[i10];
        }
        da.i iVar = f.f5496b;
        da.i iVar2 = f.f5495a;
        if (iVar == null) {
            try {
                da.i iVar3 = new da.i(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                f.f5496b = iVar3;
                iVar = iVar3;
            } catch (Exception unused2) {
                f.f5496b = iVar2;
                iVar = iVar2;
            }
        }
        if (iVar != iVar2 && (method = iVar.f2990a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = iVar.f2991b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = iVar.f2992c;
            if (method3 != null) {
                obj = method3.invoke(invoke2, null);
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str2 = (String) obj;
            }
        }
        if (str2 == null) {
            str = eVar.c();
        } else {
            str = str2 + '/' + eVar.c();
        }
        return new StackTraceElement(str, eVar.m(), eVar.f(), i12);
    }

    public abstract Object o(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h8.c
    public final void q(Object obj) {
        while (true) {
            a aVar = this;
            h8.c cVar = aVar.P;
            j.c(cVar);
            try {
                obj = aVar.o(obj);
                if (obj == i8.a.P) {
                    return;
                }
            } catch (Throwable th) {
                obj = za.b.d(th);
            }
            aVar.p();
            if (cVar instanceof a) {
                this = cVar;
            } else {
                cVar.q(obj);
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Continuation at ");
        Object n9 = n();
        if (n9 == null) {
            n9 = getClass().getName();
        }
        sb2.append(n9);
        return sb2.toString();
    }

    public void p() {
    }
}
