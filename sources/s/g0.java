package s;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 implements f0.i1 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f8116a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f8117b;

    /* renamed from: c, reason: collision with root package name */
    public final e0.g f8118c;

    /* renamed from: d, reason: collision with root package name */
    public final t.d f8119d;
    public final Context e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [t.e] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public g0(Context context, Object obj, LinkedHashSet linkedHashSet) {
        ?? r02;
        e0.g gVar = new e0.g(29);
        this.f8116a = new Object();
        this.f8117b = new HashMap();
        this.f8118c = gVar;
        this.e = context;
        if (obj instanceof t.d) {
            this.f8119d = (t.d) obj;
        } else {
            g0.d.q();
            if (Build.VERSION.SDK_INT >= 30) {
                r02 = new p7.f(context, (f2.a) null);
            } else {
                r02 = new p7.f(context, (f2.a) null);
            }
            this.f8119d = new t.d(r02);
        }
        try {
            a(new ArrayList(linkedHashSet));
        } catch (f0.m0 e) {
            if (e.getCause() instanceof z.q) {
                throw ((z.q) e.getCause());
            }
            throw new Exception(e);
        }
    }

    @Override // f0.i1
    public final void a(List list) {
        HashSet hashSet;
        HashMap hashMap = new HashMap();
        synchronized (this.f8116a) {
            hashSet = new HashSet(list);
            hashSet.removeAll(this.f8117b.keySet());
        }
        try {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                hashMap.put(str, b(str));
            }
            synchronized (this.f8116a) {
                try {
                    HashMap hashMap2 = new HashMap();
                    ArrayList arrayList = (ArrayList) list;
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        String str2 = (String) obj;
                        if (this.f8117b.containsKey(str2)) {
                            hashMap2.put(str2, (g1) this.f8117b.get(str2));
                        } else {
                            hashMap2.put(str2, (g1) hashMap.get(str2));
                        }
                    }
                    this.f8117b.clear();
                    this.f8117b.putAll(hashMap2);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (RuntimeException | z.q e) {
            throw new Exception("Failed to create SupportedSurfaceCombination", e);
        }
    }

    public final g1 b(String str) {
        b0.b bVar;
        if (Build.VERSION.SDK_INT >= 35) {
            bVar = new r.f(this.e, str, this.f8119d);
        } else {
            bVar = b0.b.f559a;
        }
        b0.b bVar2 = bVar;
        return new g1(this.e, str, this.f8119d, this.f8118c, bVar2);
    }
}
