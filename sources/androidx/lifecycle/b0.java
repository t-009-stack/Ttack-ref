package androidx.lifecycle;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class b0 extends z {
    @Override // androidx.lifecycle.z
    public final void h(Object obj) {
        z.a("setValue");
        this.f514g++;
        this.e = obj;
        b(null);
    }

    public final void i(Object obj) {
        boolean z3;
        synchronized (this.f509a) {
            if (this.f513f == z.f508k) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.f513f = obj;
        }
        if (!z3) {
            return;
        }
        n.a G = n.a.G();
        x xVar = this.f517j;
        n.b bVar = G.f6672h;
        if (bVar.f6674i == null) {
            synchronized (bVar.f6673h) {
                try {
                    if (bVar.f6674i == null) {
                        bVar.f6674i = Handler.createAsync(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        bVar.f6674i.post(xVar);
    }
}
