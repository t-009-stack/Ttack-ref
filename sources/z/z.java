package z;

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class z implements x0 {
    public final x0 Q;
    public final Object P = new Object();
    public final HashSet R = new HashSet();

    public z(x0 x0Var) {
        this.Q = x0Var;
    }

    @Override // z.x0
    public int a() {
        return this.Q.a();
    }

    @Override // z.x0
    public int b() {
        return this.Q.b();
    }

    public final void c(y yVar) {
        synchronized (this.P) {
            this.R.add(yVar);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        HashSet hashSet;
        this.Q.close();
        synchronized (this.P) {
            hashSet = new HashSet(this.R);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((y) it.next()).c(this);
        }
    }

    @Override // z.x0
    public w0[] f() {
        return this.Q.f();
    }

    @Override // z.x0
    public final int getFormat() {
        return this.Q.getFormat();
    }

    @Override // z.x0
    public s0 k() {
        return this.Q.k();
    }
}
