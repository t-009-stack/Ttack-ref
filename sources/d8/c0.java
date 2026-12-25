package d8;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c0 extends a.a {
    public static e8.g D(e8.g gVar) {
        gVar.b();
        gVar.f3106b0 = true;
        if (gVar.X > 0) {
            return gVar;
        }
        e8.g gVar2 = e8.g.f3104c0;
        s8.j.d("null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>", gVar2);
        return gVar2;
    }

    public static Object E(Object obj, Map map) {
        s8.j.f("<this>", map);
        Object obj2 = map.get(obj);
        if (obj2 == null && !map.containsKey(obj)) {
            throw new NoSuchElementException("Key " + obj + " is missing in the map.");
        }
        return obj2;
    }

    public static HashMap F(c8.j... jVarArr) {
        HashMap hashMap = new HashMap(G(jVarArr.length));
        M(hashMap, jVarArr);
        return hashMap;
    }

    public static int G(int i10) {
        if (i10 < 0) {
            return i10;
        }
        if (i10 < 3) {
            return i10 + 1;
        }
        if (i10 < 1073741824) {
            return (int) ((i10 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map H(c8.j jVar) {
        s8.j.f("pair", jVar);
        Map singletonMap = Collections.singletonMap(jVar.P, jVar.Q);
        s8.j.e("singletonMap(...)", singletonMap);
        return singletonMap;
    }

    public static Map I(c8.j... jVarArr) {
        if (jVarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(G(jVarArr.length));
            M(linkedHashMap, jVarArr);
            return linkedHashMap;
        }
        return w.P;
    }

    public static final Map J(LinkedHashMap linkedHashMap) {
        int size = linkedHashMap.size();
        if (size != 0) {
            if (size != 1) {
                return linkedHashMap;
            }
            return Q(linkedHashMap);
        }
        return w.P;
    }

    public static LinkedHashMap K(Map map, Map map2) {
        s8.j.f("<this>", map);
        s8.j.f("map", map2);
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static Map L(Map map, c8.j jVar) {
        s8.j.f("<this>", map);
        if (map.isEmpty()) {
            return H(jVar);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(jVar.P, jVar.Q);
        return linkedHashMap;
    }

    public static final void M(HashMap hashMap, c8.j[] jVarArr) {
        for (c8.j jVar : jVarArr) {
            hashMap.put(jVar.P, jVar.Q);
        }
    }

    public static Map N(AbstractMap abstractMap) {
        s8.j.f("<this>", abstractMap);
        int size = abstractMap.size();
        if (size != 0) {
            if (size != 1) {
                return P(abstractMap);
            }
            return Q(abstractMap);
        }
        return w.P;
    }

    public static Map O(ArrayList arrayList) {
        int size = arrayList.size();
        if (size != 0) {
            if (size != 1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(G(arrayList.size()));
                int size2 = arrayList.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    c8.j jVar = (c8.j) obj;
                    linkedHashMap.put(jVar.P, jVar.Q);
                }
                return linkedHashMap;
            }
            return H((c8.j) arrayList.get(0));
        }
        return w.P;
    }

    public static LinkedHashMap P(Map map) {
        s8.j.f("<this>", map);
        return new LinkedHashMap(map);
    }

    public static final Map Q(Map map) {
        s8.j.f("<this>", map);
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        s8.j.e("with(...)", singletonMap);
        return singletonMap;
    }
}
