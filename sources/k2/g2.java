package k2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g2 implements x2.c, Iterable, t8.a {
    public int Q;
    public int S;
    public int T;
    public boolean V;
    public int W;
    public HashMap Y;
    public y0.w Z;
    public int[] P = new int[0];
    public Object[] R = new Object[0];
    public final Object U = new Object();
    public ArrayList X = new ArrayList();

    public final int a(a aVar) {
        if (this.V) {
            u.a("Use active SlotWriter to determine anchor location instead");
        }
        if (!aVar.a()) {
            p1.a("Anchor refers to a group that was removed");
        }
        return aVar.f5535a;
    }

    public final void b() {
        this.Y = new HashMap();
    }

    public final f2 c() {
        if (!this.V) {
            this.T++;
            return new f2(this);
        }
        throw new IllegalStateException("Cannot read while a writer is pending");
    }

    public final j2 d() {
        if (this.V) {
            u.a("Cannot start a writer when another writer is pending");
        }
        if (this.T > 0) {
            u.a("Cannot start a writer when a reader is pending");
        }
        this.V = true;
        this.W++;
        return new j2(this);
    }

    public final boolean e(a aVar) {
        int e;
        if (aVar.a() && (e = i2.e(this.X, aVar.f5535a, this.Q)) >= 0 && s8.j.b(this.X.get(e), aVar)) {
            return true;
        }
        return false;
    }

    public final n0 f(int i10) {
        a aVar;
        int i11;
        ArrayList arrayList;
        int e;
        HashMap hashMap = this.Y;
        if (hashMap != null) {
            if (this.V) {
                u.a("use active SlotWriter to crate an anchor for location instead");
            }
            if (i10 >= 0 && i10 < (i11 = this.Q) && (e = i2.e((arrayList = this.X), i10, i11)) >= 0) {
                aVar = (a) arrayList.get(e);
            } else {
                aVar = null;
            }
            if (aVar != null) {
                return (n0) hashMap.get(aVar);
            }
        }
        return null;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new m0(this, 0, this.Q);
    }
}
