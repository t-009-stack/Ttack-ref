package b8;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o extends LinkedHashMap {
    public final /* synthetic */ int P = 1;

    public /* synthetic */ o(float f10, int i10, boolean z3) {
        super(i10, f10, z3);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ boolean containsKey(Object obj) {
        switch (this.P) {
            case 0:
                if (!(obj instanceof Long)) {
                    return false;
                }
                return super.containsKey((Long) obj);
            default:
                return super.containsKey(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ boolean containsValue(Object obj) {
        switch (this.P) {
            case 0:
                if (!(obj instanceof byte[])) {
                    return false;
                }
                return super.containsValue((byte[]) obj);
            default:
                return super.containsValue(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ Object get(Object obj) {
        switch (this.P) {
            case 0:
                if (!(obj instanceof Long)) {
                    return null;
                }
                return (byte[]) super.get((Long) obj);
            default:
                return super.get(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                if (obj instanceof Long) {
                    return (byte[]) super.getOrDefault((Long) obj, (byte[]) obj2);
                }
                return obj2;
            default:
                return super.getOrDefault(obj, obj2);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ Object remove(Object obj) {
        switch (this.P) {
            case 0:
                if (obj instanceof Long) {
                    return (byte[]) super.remove((Long) obj);
                }
                return null;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        switch (this.P) {
            case 0:
                s8.j.f("eldest", entry);
                if (super.size() > 320) {
                    return true;
                }
                return false;
            default:
                if (size() > 32) {
                    return true;
                }
                return false;
        }
    }

    public o() {
        super(64, 0.75f, true);
    }

    @Override // java.util.HashMap, java.util.Map
    public /* bridge */ boolean remove(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                if ((obj instanceof Long) && (obj2 instanceof byte[])) {
                    return super.remove((Long) obj, (byte[]) obj2);
                }
                return false;
            default:
                return super.remove(obj, obj2);
        }
    }
}
