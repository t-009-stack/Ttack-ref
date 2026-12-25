package androidx.lifecycle;

import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import b1.e2;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class m0 {

    /* renamed from: a, reason: collision with root package name */
    public static final a4.a f478a = new a4.a(4);

    /* renamed from: b, reason: collision with root package name */
    public static final a4.a f479b = new a4.a(5);

    /* renamed from: c, reason: collision with root package name */
    public static final a4.a f480c = new a4.a(6);

    /* renamed from: d, reason: collision with root package name */
    public static final a4.a f481d = new a4.a(9);

    public static final void a(s0 s0Var, b2.s sVar, v vVar) {
        AutoCloseable autoCloseable;
        s8.j.f("registry", sVar);
        s8.j.f("lifecycle", vVar);
        a6.a aVar = s0Var.f490a;
        if (aVar != null) {
            synchronized (aVar.f127a) {
                autoCloseable = (AutoCloseable) aVar.f128b.get("androidx.lifecycle.savedstate.vm.tag");
            }
        } else {
            autoCloseable = null;
        }
        k0 k0Var = (k0) autoCloseable;
        if (k0Var != null && !k0Var.R) {
            k0Var.c(vVar, sVar);
            o oVar = vVar.f495c;
            if (oVar != o.Q && oVar.compareTo(o.S) < 0) {
                vVar.a(new g(vVar, sVar));
            } else {
                sVar.F();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.lifecycle.j0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.lifecycle.j0, java.lang.Object] */
    public static j0 b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            ?? obj = new Object();
            new LinkedHashMap();
            obj.f476a = new cc.a(d8.w.P);
            return obj;
        }
        ClassLoader classLoader = j0.class.getClassLoader();
        s8.j.c(classLoader);
        bundle.setClassLoader(classLoader);
        e8.g gVar = new e8.g(bundle.size());
        for (String str : bundle.keySet()) {
            s8.j.c(str);
            gVar.put(str, bundle.get(str));
        }
        e8.g D = d8.c0.D(gVar);
        ?? obj2 = new Object();
        new LinkedHashMap();
        obj2.f476a = new cc.a(D);
        return obj2;
    }

    public static final j0 c(z5.c cVar) {
        o0 o0Var;
        LinkedHashMap linkedHashMap = cVar.f10615a;
        e6.e eVar = (e6.e) linkedHashMap.get(f478a);
        if (eVar != null) {
            w0 w0Var = (w0) linkedHashMap.get(f479b);
            if (w0Var != null) {
                Bundle bundle = (Bundle) linkedHashMap.get(f480c);
                String str = (String) linkedHashMap.get(f481d);
                if (str != null) {
                    e6.d m10 = eVar.b().m();
                    Bundle bundle2 = null;
                    if (m10 instanceof o0) {
                        o0Var = (o0) m10;
                    } else {
                        o0Var = null;
                    }
                    if (o0Var != null) {
                        LinkedHashMap linkedHashMap2 = f(w0Var).f486b;
                        j0 j0Var = (j0) linkedHashMap2.get(str);
                        if (j0Var == null) {
                            o0Var.b();
                            Bundle bundle3 = o0Var.f484c;
                            if (bundle3 != null && bundle3.containsKey(str)) {
                                Bundle bundle4 = bundle3.getBundle(str);
                                if (bundle4 == null) {
                                    bundle4 = f2.c.c((c8.j[]) Arrays.copyOf(new c8.j[0], 0));
                                }
                                bundle3.remove(str);
                                if (bundle3.isEmpty()) {
                                    o0Var.f484c = null;
                                }
                                bundle2 = bundle4;
                            }
                            j0 b10 = b(bundle2, bundle);
                            linkedHashMap2.put(str, b10);
                            return b10;
                        }
                        return j0Var;
                    }
                    throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                }
                throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            }
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
    }

    public static final t d(View view) {
        t tVar;
        s8.j.f("<this>", view);
        while (view != null) {
            Object tag = view.getTag(2131296488);
            if (tag instanceof t) {
                tVar = (t) tag;
            } else {
                tVar = null;
            }
            if (tVar != null) {
                return tVar;
            }
            Object q8 = f2.f.q(view);
            if (q8 instanceof View) {
                view = (View) q8;
            } else {
                view = null;
            }
        }
        return null;
    }

    public static final w0 e(View view) {
        w0 w0Var;
        s8.j.f("<this>", view);
        while (view != null) {
            Object tag = view.getTag(2131296492);
            if (tag instanceof w0) {
                w0Var = (w0) tag;
            } else {
                w0Var = null;
            }
            if (w0Var != null) {
                return w0Var;
            }
            Object q8 = f2.f.q(view);
            if (q8 instanceof View) {
                view = (View) q8;
            } else {
                view = null;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, androidx.lifecycle.u0] */
    public static final p0 f(w0 w0Var) {
        z5.b bVar;
        Bundle bundle;
        ?? obj = new Object();
        if (w0Var instanceof j) {
            b.l lVar = (b.l) ((j) w0Var);
            bVar = new z5.c(z5.a.f10614b);
            Application application = lVar.getApplication();
            LinkedHashMap linkedHashMap = bVar.f10615a;
            if (application != null) {
                linkedHashMap.put(t0.T, lVar.getApplication());
            }
            linkedHashMap.put(f478a, lVar);
            linkedHashMap.put(f479b, lVar);
            Intent intent = lVar.getIntent();
            if (intent != null) {
                bundle = intent.getExtras();
            } else {
                bundle = null;
            }
            if (bundle != null) {
                linkedHashMap.put(f480c, bundle);
            }
        } else {
            bVar = z5.a.f10614b;
        }
        s8.j.f("extras", bVar);
        return (p0) new e2(((b.l) w0Var).e(), obj, bVar).m(s8.u.a(p0.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static final void g(View view, t tVar) {
        s8.j.f("<this>", view);
        view.setTag(2131296488, tVar);
    }
}
