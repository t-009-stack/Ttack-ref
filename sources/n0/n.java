package n0;

import java.util.HashMap;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends HashMap {
    public final /* synthetic */ int P;

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ boolean containsKey(Object obj) {
        boolean z3;
        switch (this.P) {
            case Logger.VERBOSE /* 2 */:
                if (obj == null) {
                    z3 = true;
                } else {
                    z3 = obj instanceof String;
                }
                if (!z3) {
                    return false;
                }
                return super.containsKey((String) obj);
            default:
                return super.containsKey(obj);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ Object get(Object obj) {
        boolean z3;
        switch (this.P) {
            case Logger.VERBOSE /* 2 */:
                if (obj == null) {
                    z3 = true;
                } else {
                    z3 = obj instanceof String;
                }
                if (!z3) {
                    return null;
                }
                return super.get((String) obj);
            default:
                return super.get(obj);
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        boolean z3;
        switch (this.P) {
            case Logger.VERBOSE /* 2 */:
                if (obj == null) {
                    z3 = true;
                } else {
                    z3 = obj instanceof String;
                }
                if (z3) {
                    return super.getOrDefault((String) obj, obj2);
                }
                return obj2;
            default:
                return super.getOrDefault(obj, obj2);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ Object remove(Object obj) {
        switch (this.P) {
            case Logger.VERBOSE /* 2 */:
                if (obj == null ? true : obj instanceof String) {
                    return super.remove((String) obj);
                }
                return null;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public /* bridge */ boolean remove(Object obj, Object obj2) {
        switch (this.P) {
            case Logger.VERBOSE /* 2 */:
                if (obj == null ? true : obj instanceof String) {
                    return super.remove((String) obj, obj2);
                }
                return false;
            default:
                return super.remove(obj, obj2);
        }
    }
}
