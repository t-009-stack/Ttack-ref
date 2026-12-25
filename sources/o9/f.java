package o9;

import c8.o;
import com.oxprobabillity.hardtack.jp;
import d8.a0;
import d8.b0;
import d8.c0;
import d8.p;
import d8.v;
import d8.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import q9.k;
import q9.q0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements e, k {

    /* renamed from: a, reason: collision with root package name */
    public final String f7118a;

    /* renamed from: b, reason: collision with root package name */
    public final f2.h f7119b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7120c;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f7121d;
    public final String[] e;

    /* renamed from: f, reason: collision with root package name */
    public final e[] f7122f;

    /* renamed from: g, reason: collision with root package name */
    public final List[] f7123g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f7124h;

    /* renamed from: i, reason: collision with root package name */
    public final Map f7125i;

    /* renamed from: j, reason: collision with root package name */
    public final e[] f7126j;

    /* renamed from: k, reason: collision with root package name */
    public final o f7127k;

    public f(String str, f2.h hVar, int i10, List list, a aVar) {
        s8.j.f("serialName", str);
        this.f7118a = str;
        this.f7119b = hVar;
        this.f7120c = i10;
        ArrayList arrayList = aVar.f7104b;
        this.f7121d = d8.o.F0(arrayList);
        int i11 = 0;
        this.e = (String[]) arrayList.toArray(new String[0]);
        this.f7122f = q0.c(aVar.f7106d);
        this.f7123g = (List[]) aVar.e.toArray(new List[0]);
        ArrayList arrayList2 = aVar.f7107f;
        s8.j.f("<this>", arrayList2);
        boolean[] zArr = new boolean[arrayList2.size()];
        int size = arrayList2.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList2.get(i12);
            i12++;
            zArr[i11] = ((Boolean) obj).booleanValue();
            i11++;
        }
        this.f7124h = zArr;
        String[] strArr = this.e;
        s8.j.f("<this>", strArr);
        a0 a0Var = new a0(0, new jp(3, strArr));
        ArrayList arrayList3 = new ArrayList(p.T(a0Var, 10));
        Iterator it = a0Var.iterator();
        while (true) {
            b0 b0Var = (b0) it;
            if (b0Var.Q.hasNext()) {
                z zVar = (z) b0Var.next();
                arrayList3.add(new c8.j(zVar.f2953b, Integer.valueOf(zVar.f2952a)));
            } else {
                this.f7125i = c0.O(arrayList3);
                this.f7126j = q0.c(list);
                this.f7127k = z.c.I(new jp(13, this));
                return;
            }
        }
    }

    @Override // o9.e
    public final int a(String str) {
        s8.j.f("name", str);
        Integer num = (Integer) this.f7125i.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // o9.e
    public final String b() {
        return this.f7118a;
    }

    @Override // o9.e
    public final f2.h c() {
        return this.f7119b;
    }

    @Override // o9.e
    public final int d() {
        return this.f7120c;
    }

    @Override // o9.e
    public final String e(int i10) {
        return this.e[i10];
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof f) {
                e eVar = (e) obj;
                if (s8.j.b(this.f7118a, eVar.b()) && Arrays.equals(this.f7126j, ((f) obj).f7126j)) {
                    int d10 = eVar.d();
                    int i10 = this.f7120c;
                    if (i10 == d10) {
                        for (int i11 = 0; i11 < i10; i11++) {
                            e[] eVarArr = this.f7122f;
                            if (s8.j.b(eVarArr[i11].b(), eVar.j(i11).b()) && s8.j.b(eVarArr[i11].c(), eVar.j(i11).c())) {
                            }
                        }
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // q9.k
    public final Set g() {
        return this.f7121d;
    }

    @Override // o9.e
    public final List getAnnotations() {
        return v.P;
    }

    public final int hashCode() {
        return ((Number) this.f7127k.getValue()).intValue();
    }

    @Override // o9.e
    public final List i(int i10) {
        return this.f7123g[i10];
    }

    @Override // o9.e
    public final e j(int i10) {
        return this.f7122f[i10];
    }

    @Override // o9.e
    public final boolean k(int i10) {
        return this.f7124h[i10];
    }

    public final String toString() {
        return q0.g(this);
    }
}
