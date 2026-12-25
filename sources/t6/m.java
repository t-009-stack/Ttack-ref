package t6;

import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m implements Map.Entry {
    public m P;
    public m Q;
    public m R;
    public m S;
    public m T;
    public final Object U;
    public final boolean V;
    public Object W;
    public int X;

    public m(boolean z3) {
        this.U = null;
        this.V = z3;
        this.T = this;
        this.S = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.U;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.W;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.U;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.W;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        Object obj = this.U;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        Object obj2 = this.W;
        if (obj2 != null) {
            i10 = obj2.hashCode();
        }
        return hashCode ^ i10;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.V) {
            throw new NullPointerException("value == null");
        }
        Object obj2 = this.W;
        this.W = obj;
        return obj2;
    }

    public final String toString() {
        return this.U + "=" + this.W;
    }

    public m(boolean z3, m mVar, Object obj, m mVar2, m mVar3) {
        this.P = mVar;
        this.U = obj;
        this.V = z3;
        this.X = 1;
        this.S = mVar2;
        this.T = mVar3;
        mVar3.S = this;
        mVar2.T = this;
    }
}
