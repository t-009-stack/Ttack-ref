package j6;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import f2.d;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static volatile a f5491d;
    public static final Object e = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final Context f5494c;

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f5493b = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f5492a = new HashMap();

    public a(Context context) {
        this.f5494c = context.getApplicationContext();
    }

    public static a c(Context context) {
        if (f5491d == null) {
            synchronized (e) {
                try {
                    if (f5491d == null) {
                        f5491d = new a(context);
                    }
                } finally {
                }
            }
        }
        return f5491d;
    }

    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f5494c.getString(2131623965);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    hashSet = this.f5493b;
                    if (!hasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final Object b(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = this.f5492a;
        if (k6.a.a()) {
            try {
                Trace.beginSection(d.E(cls.getSimpleName()));
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                try {
                    b bVar = (b) cls.getDeclaredConstructor(null).newInstance(null);
                    List<Class> a10 = bVar.a();
                    if (!a10.isEmpty()) {
                        for (Class cls2 : a10) {
                            if (!hashMap.containsKey(cls2)) {
                                b(cls2, hashSet);
                            }
                        }
                    }
                    obj = bVar.b(this.f5494c);
                    hashSet.remove(cls);
                    hashMap.put(cls, obj);
                } catch (Throwable th) {
                    throw new RuntimeException(th);
                }
            } else {
                obj = hashMap.get(cls);
            }
            return obj;
        }
        throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
    }
}
