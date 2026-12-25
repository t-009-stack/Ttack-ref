package t6;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import r6.v;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements v, Cloneable {
    public static final h R;
    public List P;
    public List Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [t6.h, java.lang.Object] */
    static {
        ?? obj = new Object();
        List list = Collections.EMPTY_LIST;
        obj.P = list;
        obj.Q = list;
        R = obj;
    }

    public static boolean b(Class cls) {
        if (!Enum.class.isAssignableFrom(cls) && (cls.getModifiers() & 8) == 0) {
            if (cls.isAnonymousClass() || cls.isLocalClass()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(boolean z3) {
        List list;
        if (z3) {
            list = this.P;
        } else {
            list = this.Q;
        }
        Iterator it = list.iterator();
        if (!it.hasNext()) {
        } else {
            throw a1.a.k(it);
        }
    }

    public final Object clone() {
        try {
            return (h) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override // r6.v
    public final r6.u create(r6.l lVar, y6.a aVar) {
        boolean z3;
        boolean z10;
        boolean b10 = b(aVar.f9927a);
        if (!b10) {
            a(true);
            z3 = false;
        } else {
            z3 = true;
        }
        if (!b10) {
            a(false);
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z3 && !z10) {
            return null;
        }
        return new g(this, z10, z3, lVar, aVar);
    }
}
