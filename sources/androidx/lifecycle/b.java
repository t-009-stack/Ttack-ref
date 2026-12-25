package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f468a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f469b;

    public b(HashMap hashMap) {
        this.f469b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            n nVar = (n) entry.getValue();
            List list = (List) this.f468a.get(nVar);
            if (list == null) {
                list = new ArrayList();
                this.f468a.put(nVar, list);
            }
            list.add((c) entry.getKey());
        }
    }

    public static void a(List list, t tVar, n nVar, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                c cVar = (c) list.get(size);
                Method method = cVar.f471b;
                try {
                    int i10 = cVar.f470a;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            if (i10 == 2) {
                                method.invoke(obj, tVar, nVar);
                            }
                        } else {
                            method.invoke(obj, tVar);
                        }
                    } else {
                        method.invoke(obj, null);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e10) {
                    throw new RuntimeException("Failed to call observer method", e10.getCause());
                }
            }
        }
    }
}
