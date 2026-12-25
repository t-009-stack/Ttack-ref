package f0;

import android.hardware.camera2.params.InputConfiguration;
import android.media.MediaCodec;
import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f2 extends a2 {

    /* renamed from: j, reason: collision with root package name */
    public final l0.b f3177j = new l0.b(0);

    /* renamed from: k, reason: collision with root package name */
    public boolean f3178k = true;

    /* renamed from: l, reason: collision with root package name */
    public final StringBuilder f3179l = new StringBuilder();

    /* renamed from: m, reason: collision with root package name */
    public boolean f3180m = false;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f3181n = new ArrayList();

    public final void a(g2 g2Var) {
        r0 r0Var = g2Var.f3194g;
        int i10 = r0Var.f3273c;
        q0 q0Var = this.f3126b;
        if (i10 != -1) {
            this.f3180m = true;
            int i11 = q0Var.P;
            List list = g2.f3188j;
            if (list.indexOf(Integer.valueOf(i10)) < list.indexOf(Integer.valueOf(i11))) {
                i10 = i11;
            }
            q0Var.P = i10;
        }
        Range a10 = r0Var.a();
        Range range = l.f3224h;
        boolean equals = a10.equals(range);
        StringBuilder sb2 = this.f3179l;
        if (!equals) {
            if (q0Var.j().equals(range)) {
                ((o1) q0Var.S).t(r0.f3270j, a10);
            } else if (!q0Var.j().equals(a10)) {
                this.f3178k = false;
                String str = "Different ExpectedFrameRateRange values; current = " + q0Var.j() + ", new = " + a10;
                f2.c.u("ValidatingBuilder", str);
                sb2.append(str);
            }
        }
        int b10 = r0Var.b();
        if (b10 != 0) {
            q0Var.getClass();
            if (b10 != 0) {
                ((o1) q0Var.S).t(u2.E, Integer.valueOf(b10));
            }
        }
        int c10 = r0Var.c();
        if (c10 != 0) {
            q0Var.getClass();
            if (c10 != 0) {
                ((o1) q0Var.S).t(u2.F, Integer.valueOf(c10));
            }
        }
        q2 q2Var = r0Var.f3275f;
        q1 q1Var = (q1) q0Var.U;
        HashSet hashSet = (HashSet) q0Var.R;
        q1Var.f3267a.putAll((Map) q2Var.f3267a);
        this.f3127c.addAll(g2Var.f3191c);
        this.f3128d.addAll(g2Var.f3192d);
        q0Var.c(r0Var.f3274d);
        this.e.addAll(g2Var.e);
        d2 d2Var = g2Var.f3193f;
        if (d2Var != null) {
            this.f3181n.add(d2Var);
        }
        InputConfiguration inputConfiguration = g2Var.f3196i;
        if (inputConfiguration != null) {
            this.f3130g = inputConfiguration;
        }
        ArrayList arrayList = g2Var.f3189a;
        LinkedHashSet<i> linkedHashSet = this.f3125a;
        linkedHashSet.addAll(arrayList);
        hashSet.addAll(Collections.unmodifiableList(r0Var.f3271a));
        ArrayList arrayList2 = new ArrayList();
        for (i iVar : linkedHashSet) {
            arrayList2.add(iVar.f3201a);
            Iterator it = iVar.f3202b.iterator();
            while (it.hasNext()) {
                arrayList2.add((w0) it.next());
            }
        }
        if (!arrayList2.containsAll(hashSet)) {
            f2.c.q("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
            this.f3178k = false;
            sb2.append("Invalid configuration due to capture request surfaces are not a subset of surfaces");
        }
        int i12 = g2Var.f3195h;
        int i13 = this.f3131h;
        if (i12 != i13 && i12 != 0 && i13 != 0) {
            f2.c.q("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
            this.f3178k = false;
            sb2.append("Invalid configuration due to that two non-default session types are set");
        } else if (i12 != 0) {
            this.f3131h = i12;
        }
        i iVar2 = g2Var.f3190b;
        if (iVar2 != null) {
            i iVar3 = this.f3132i;
            if (iVar3 != iVar2 && iVar3 != null) {
                f2.c.q("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                this.f3178k = false;
                sb2.append("Invalid configuration due to that two different postview output configs are set");
            } else {
                this.f3132i = iVar2;
            }
        }
        q0Var.e(r0Var.f3272b);
    }

    public final g2 b() {
        if (this.f3178k) {
            ArrayList arrayList = new ArrayList(this.f3125a);
            l0.b bVar = this.f3177j;
            if (bVar.f5987a) {
                Collections.sort(arrayList, new b8.c0(5, bVar));
            }
            int i10 = this.f3131h;
            e2 e2Var = null;
            q0 q0Var = this.f3126b;
            if (i10 == 1) {
                s8.j.f("repeatingConfigBuilder", q0Var);
                if (arrayList.size() == 2 && !arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i11);
                        i11++;
                        w0 w0Var = ((i) obj).f3201a;
                        s8.j.e("getSurface(...)", w0Var);
                        if (s8.j.b(w0Var.f3307j, MediaCodec.class)) {
                            HashSet hashSet = (HashSet) q0Var.R;
                            s8.j.e("getSurfaces(...)", hashSet);
                            if (!hashSet.isEmpty()) {
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    w0 w0Var2 = (w0) it.next();
                                    s8.j.c(w0Var2);
                                    if (s8.j.b(w0Var2.f3307j, MediaCodec.class)) {
                                        break;
                                    }
                                }
                            }
                            Range j7 = q0Var.j();
                            if (j7 != null) {
                                if (((Number) j7.getUpper()).intValue() < 120 || !s8.j.b(j7.getLower(), j7.getUpper())) {
                                    j7 = null;
                                }
                                if (j7 != null) {
                                    Range range = new Range(30, j7.getUpper());
                                    f2.c.q("HighSpeedFpsModifier", "Modified high-speed FPS range from " + j7 + " to " + range);
                                    ((o1) q0Var.S).t(r0.f3270j, range);
                                }
                            }
                        }
                    }
                }
            }
            if (!this.f3181n.isEmpty()) {
                e2Var = new e2(0, this);
            }
            return new g2(arrayList, new ArrayList(this.f3127c), new ArrayList(this.f3128d), new ArrayList(this.e), q0Var.f(), e2Var, this.f3130g, this.f3131h, this.f3132i);
        }
        throw new IllegalArgumentException("Unsupported session configuration combination");
    }

    public final boolean c() {
        if (this.f3180m && this.f3178k) {
            return true;
        }
        return false;
    }
}
