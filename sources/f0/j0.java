package f0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j0 implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3207a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f3208b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f3209c = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public z4.l f3210d;
    public z4.i e;

    /* renamed from: f, reason: collision with root package name */
    public s.m f3211f;

    @Override // f0.i1
    public final void a(List list) {
        HashSet hashSet;
        HashMap hashMap = new HashMap();
        synchronized (this.f3207a) {
            hashSet = new HashSet(list);
            hashSet.removeAll(this.f3208b.keySet());
        }
        try {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                hashMap.put(str, this.f3211f.c(str));
            }
            synchronized (this.f3207a) {
                try {
                    HashSet hashSet2 = new HashSet(this.f3208b.keySet());
                    hashSet2.removeAll(list);
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = hashSet2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add((c0) this.f3208b.get((String) it2.next()));
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ArrayList arrayList2 = (ArrayList) list;
                    int size = arrayList2.size();
                    int i10 = 0;
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj = arrayList2.get(i11);
                        i11++;
                        String str2 = (String) obj;
                        if (this.f3208b.containsKey(str2)) {
                            linkedHashMap.put(str2, (c0) this.f3208b.get(str2));
                        } else {
                            linkedHashMap.put(str2, (c0) hashMap.get(str2));
                        }
                    }
                    this.f3208b.clear();
                    this.f3208b.putAll(linkedHashMap);
                    int size2 = arrayList.size();
                    while (i10 < size2) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        c0 c0Var = (c0) obj2;
                        if (c0Var != null) {
                            c0Var.k();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (z.q e) {
            throw new Exception("Failed to create CameraInternal", e);
        }
    }

    public final c0 b(String str) {
        c0 c0Var;
        synchronized (this.f3207a) {
            try {
                c0Var = (c0) this.f3208b.get(str);
                if (c0Var == null) {
                    throw new IllegalArgumentException("Invalid camera: " + str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0Var;
    }

    public final LinkedHashSet c() {
        LinkedHashSet linkedHashSet;
        synchronized (this.f3207a) {
            linkedHashSet = new LinkedHashSet(this.f3208b.values());
        }
        return linkedHashSet;
    }

    public final void d(s.m mVar) {
        this.f3211f = mVar;
        synchronized (this.f3207a) {
            try {
                for (String str : mVar.a()) {
                    f2.c.q("CameraRepository", "Added camera: " + str);
                    c0 c0Var = (c0) this.f3208b.put(str, mVar.c(str));
                    if (c0Var != null) {
                        c0Var.a();
                    }
                }
            } catch (z.q e) {
                throw new Exception(e);
            }
        }
    }
}
