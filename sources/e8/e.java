package e8;

import java.util.ConcurrentModificationException;
import java.util.Map;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements Map.Entry, t8.c {
    public final g P;
    public final int Q;
    public final int R;

    public e(g gVar, int i10) {
        j.f("map", gVar);
        this.P = gVar;
        this.Q = i10;
        this.R = gVar.W;
    }

    public final void a() {
        if (this.P.W == this.R) {
        } else {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (j.b(entry.getKey(), getKey()) && j.b(entry.getValue(), getValue())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        a();
        return this.P.P[this.Q];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a();
        Object[] objArr = this.P.Q;
        j.c(objArr);
        return objArr[this.Q];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int i10;
        Object key = getKey();
        int i11 = 0;
        if (key != null) {
            i10 = key.hashCode();
        } else {
            i10 = 0;
        }
        Object value = getValue();
        if (value != null) {
            i11 = value.hashCode();
        }
        return i10 ^ i11;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        g gVar = this.P;
        gVar.b();
        Object[] objArr = gVar.Q;
        if (objArr == null) {
            int length = gVar.P.length;
            if (length >= 0) {
                objArr = new Object[length];
                gVar.Q = objArr;
            } else {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
        }
        int i10 = this.Q;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getKey());
        sb2.append('=');
        sb2.append(getValue());
        return sb2.toString();
    }
}
