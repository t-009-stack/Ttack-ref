package f0;

import android.util.ArrayMap;
import com.oxprobabillity.hardtack.q3;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class t1 implements t0 {
    public static final q3 Q;
    public static final t1 R;
    public final TreeMap P;

    static {
        q3 q3Var = new q3(1);
        Q = q3Var;
        R = new t1(new TreeMap(q3Var));
    }

    public t1(TreeMap treeMap) {
        this.P = treeMap;
    }

    public static t1 g(t0 t0Var) {
        if (t1.class.equals(t0Var.getClass())) {
            return (t1) t0Var;
        }
        TreeMap treeMap = new TreeMap(Q);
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

    @Override // f0.t0
    public final boolean a(g gVar) {
        return this.P.containsKey(gVar);
    }

    @Override // f0.t0
    public final Object b(g gVar) {
        Map map = (Map) this.P.get(gVar);
        if (map != null) {
            return map.get((s0) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + gVar);
    }

    @Override // f0.t0
    public final Set c(g gVar) {
        Map map = (Map) this.P.get(gVar);
        if (map == null) {
            return Collections.EMPTY_SET;
        }
        return Collections.unmodifiableSet(map.keySet());
    }

    @Override // f0.t0
    public final Object d(g gVar, s0 s0Var) {
        Map map = (Map) this.P.get(gVar);
        if (map != null) {
            if (map.containsKey(s0Var)) {
                return map.get(s0Var);
            }
            throw new IllegalArgumentException("Option does not exist: " + gVar + " with priority=" + s0Var);
        }
        throw new IllegalArgumentException("Option does not exist: " + gVar);
    }

    @Override // f0.t0
    public final Set e() {
        return Collections.unmodifiableSet(this.P.keySet());
    }

    @Override // f0.t0
    public final s0 f(g gVar) {
        Map map = (Map) this.P.get(gVar);
        if (map != null) {
            return (s0) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + gVar);
    }

    @Override // f0.t0
    public final void h(e0.h hVar) {
        for (Map.Entry entry : this.P.tailMap(new g("camera2.captureRequest.option.", Void.class, null)).entrySet()) {
            if (((g) entry.getKey()).f3182a.startsWith("camera2.captureRequest.option.")) {
                g gVar = (g) entry.getKey();
                r.a aVar = (r.a) hVar.Q;
                t0 t0Var = (t0) hVar.R;
                aVar.f7831b.q(gVar, t0Var.f(gVar), t0Var.b(gVar));
            } else {
                return;
            }
        }
    }

    @Override // f0.t0
    public final Object i(g gVar, Object obj) {
        Map map = (Map) this.P.get(gVar);
        if (map == null) {
            return obj;
        }
        return map.get((s0) Collections.min(map.keySet()));
    }
}
