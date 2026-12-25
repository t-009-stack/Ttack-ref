package f0;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o1 extends t1 implements n1 {
    /* JADX WARN: Type inference failed for: r0v0, types: [f0.t1, f0.o1] */
    public static o1 m() {
        return new t1(new TreeMap(t1.Q));
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [f0.t1, f0.o1] */
    public static o1 p(t0 t0Var) {
        TreeMap treeMap = new TreeMap(t1.Q);
        for (g gVar : t0Var.e()) {
            Set<s0> c10 = t0Var.c(gVar);
            ArrayMap arrayMap = new ArrayMap();
            for (s0 s0Var : c10) {
                arrayMap.put(s0Var, t0Var.d(gVar, s0Var));
            }
            treeMap.put(gVar, arrayMap);
        }
        return new t1(treeMap);
    }

    public final void q(g gVar, s0 s0Var, Object obj) {
        s0 s0Var2;
        TreeMap treeMap = this.P;
        Map map = (Map) treeMap.get(gVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            treeMap.put(gVar, arrayMap);
            arrayMap.put(s0Var, obj);
            return;
        }
        s0 s0Var3 = (s0) Collections.min(map.keySet());
        if (!Objects.equals(map.get(s0Var3), obj) && s0Var3 == (s0Var2 = s0.R) && s0Var == s0Var2) {
            throw new IllegalArgumentException("Option values conflicts: " + gVar.f3182a + ", existing value (" + s0Var3 + ")=" + map.get(s0Var3) + ", conflicting (" + s0Var + ")=" + obj);
        }
        map.put(s0Var, obj);
    }

    public final void t(g gVar, Object obj) {
        q(gVar, s0.S, obj);
    }
}
