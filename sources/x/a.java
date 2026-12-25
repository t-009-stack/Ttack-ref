package x;

import f0.a0;
import f0.i1;
import f0.m0;
import f2.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import s.c0;
import t.d;
import z.z0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements i1 {

    /* renamed from: b, reason: collision with root package name */
    public final d f9224b;

    /* renamed from: a, reason: collision with root package name */
    public final Object f9223a = new Object();

    /* renamed from: d, reason: collision with root package name */
    public HashMap f9226d = new HashMap();
    public HashSet e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f9227f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public int f9228g = 0;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f9225c = new ArrayList();

    public a(d dVar) {
        this.f9224b = dVar;
        try {
            a(Arrays.asList(dVar.b()));
        } catch (m0 | t.a e) {
            c.v("Camera2CameraCoordinator", "Failed to get concurrent camera ids", e);
        }
    }

    @Override // f0.i1
    public final void a(List list) {
        HashMap hashMap = new HashMap();
        HashSet hashSet = new HashSet();
        try {
            for (Set set : this.f9224b.f8546a.b()) {
                if (list.containsAll(set)) {
                    ArrayList arrayList = new ArrayList(set);
                    if (arrayList.size() >= 2) {
                        String str = (String) arrayList.get(0);
                        String str2 = (String) arrayList.get(1);
                        try {
                            if (f2.a.C(str, this.f9224b) && f2.a.C(str2, this.f9224b)) {
                                hashSet.add(new HashSet(Arrays.asList(str, str2)));
                                if (!hashMap.containsKey(str)) {
                                    hashMap.put(str, new ArrayList());
                                }
                                ((List) hashMap.get(str)).add(str2);
                                if (!hashMap.containsKey(str2)) {
                                    hashMap.put(str2, new ArrayList());
                                }
                                ((List) hashMap.get(str2)).add(str);
                            }
                        } catch (z0 unused) {
                            c.q("Camera2CameraCoordinator", "Concurrent camera id pair: (" + str + ", " + str + ") is not backward compatible");
                        }
                    }
                }
            }
            synchronized (this.f9223a) {
                this.f9226d = hashMap;
                this.e = hashSet;
                c.q("Camera2CameraCoordinator", "Updated concurrent camera map: " + this.f9226d);
            }
        } catch (t.a e) {
            throw new Exception("Failed to retrieve concurrent camera id info.", e);
        }
    }

    public final int b() {
        int i10;
        synchronized (this.f9223a) {
            i10 = this.f9228g;
        }
        return i10;
    }

    public final String c(String str) {
        synchronized (this.f9223a) {
            try {
                if (!this.f9226d.containsKey(str)) {
                    return null;
                }
                List<String> list = (List) this.f9226d.get(str);
                if (list == null) {
                    return null;
                }
                for (String str2 : list) {
                    ArrayList arrayList = this.f9227f;
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        a0 m10 = ((a0) obj).m();
                        c.d("CameraInfo doesn't contain Camera2 implementation.", m10 instanceof c0);
                        if (str2.equals(((c0) ((c0) m10).f8094c.Q).f8092a)) {
                            return str2;
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
