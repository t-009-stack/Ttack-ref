package androidx.lifecycle;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final a6.a f490a = new a6.a();

    public final void a() {
        a6.a aVar = this.f490a;
        if (aVar != null && !aVar.f130d) {
            aVar.f130d = true;
            synchronized (aVar.f127a) {
                try {
                    Iterator it = aVar.f128b.values().iterator();
                    while (it.hasNext()) {
                        a6.a.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = aVar.f129c.iterator();
                    while (it2.hasNext()) {
                        a6.a.a((AutoCloseable) it2.next());
                    }
                    aVar.f129c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        b();
    }

    public void b() {
    }
}
