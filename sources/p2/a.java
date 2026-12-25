package p2;

import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class a implements Map.Entry, t8.a {
    public final /* synthetic */ int P;
    public final Object Q;
    public final Object R;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        Map.Entry entry;
        switch (this.P) {
            case 0:
                if (obj instanceof Map.Entry) {
                    entry = (Map.Entry) obj;
                } else {
                    entry = null;
                }
                if (entry != null && s8.j.b(entry.getKey(), this.Q) && s8.j.b(entry.getValue(), getValue())) {
                    return true;
                }
                return false;
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.P) {
            case 0:
                return this.Q;
            default:
                return this.Q;
        }
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        switch (this.P) {
            case 0:
                return this.R;
            default:
                return this.R;
        }
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        int i10;
        switch (this.P) {
            case 0:
                int i11 = 0;
                Object obj = this.Q;
                if (obj != null) {
                    i10 = obj.hashCode();
                } else {
                    i10 = 0;
                }
                Object value = getValue();
                if (value != null) {
                    i11 = value.hashCode();
                }
                return i10 ^ i11;
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.P) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public String toString() {
        switch (this.P) {
            case 0:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.Q);
                sb2.append('=');
                sb2.append(getValue());
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
