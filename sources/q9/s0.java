package q9;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class s0 implements o9.e, k {

    /* renamed from: a, reason: collision with root package name */
    public final String f7786a;

    /* renamed from: b, reason: collision with root package name */
    public final z f7787b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7788c;

    /* renamed from: d, reason: collision with root package name */
    public int f7789d = -1;
    public final String[] e;

    /* renamed from: f, reason: collision with root package name */
    public final List[] f7790f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f7791g;

    /* renamed from: h, reason: collision with root package name */
    public Object f7792h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f7793i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f7794j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f7795k;

    public s0(String str, z zVar, int i10) {
        this.f7786a = str;
        this.f7787b = zVar;
        this.f7788c = i10;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i12 = this.f7788c;
        this.f7790f = new List[i12];
        this.f7791g = new boolean[i12];
        this.f7792h = d8.w.P;
        c8.h hVar = c8.h.P;
        final int i13 = 0;
        this.f7793i = z.c.H(hVar, new r8.a(this) { // from class: q9.r0
            public final /* synthetic */ s0 Q;

            {
                this.Q = this;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [c8.g, java.lang.Object] */
            @Override // r8.a
            public final Object a() {
                ArrayList arrayList;
                switch (i13) {
                    case 0:
                        z zVar2 = this.Q.f7787b;
                        if (zVar2 != null) {
                            return zVar2.b();
                        }
                        return q0.f7779b;
                    case BuildConfig.VERSION_CODE /* 1 */:
                        if (this.Q.f7787b != null) {
                            arrayList = new ArrayList(0);
                        } else {
                            arrayList = null;
                        }
                        return q0.c(arrayList);
                    default:
                        s0 s0Var = this.Q;
                        return Integer.valueOf(q0.e(s0Var, (o9.e[]) s0Var.f7794j.getValue()));
                }
            }
        });
        final int i14 = 1;
        this.f7794j = z.c.H(hVar, new r8.a(this) { // from class: q9.r0
            public final /* synthetic */ s0 Q;

            {
                this.Q = this;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [c8.g, java.lang.Object] */
            @Override // r8.a
            public final Object a() {
                ArrayList arrayList;
                switch (i14) {
                    case 0:
                        z zVar2 = this.Q.f7787b;
                        if (zVar2 != null) {
                            return zVar2.b();
                        }
                        return q0.f7779b;
                    case BuildConfig.VERSION_CODE /* 1 */:
                        if (this.Q.f7787b != null) {
                            arrayList = new ArrayList(0);
                        } else {
                            arrayList = null;
                        }
                        return q0.c(arrayList);
                    default:
                        s0 s0Var = this.Q;
                        return Integer.valueOf(q0.e(s0Var, (o9.e[]) s0Var.f7794j.getValue()));
                }
            }
        });
        final int i15 = 2;
        this.f7795k = z.c.H(hVar, new r8.a(this) { // from class: q9.r0
            public final /* synthetic */ s0 Q;

            {
                this.Q = this;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [c8.g, java.lang.Object] */
            @Override // r8.a
            public final Object a() {
                ArrayList arrayList;
                switch (i15) {
                    case 0:
                        z zVar2 = this.Q.f7787b;
                        if (zVar2 != null) {
                            return zVar2.b();
                        }
                        return q0.f7779b;
                    case BuildConfig.VERSION_CODE /* 1 */:
                        if (this.Q.f7787b != null) {
                            arrayList = new ArrayList(0);
                        } else {
                            arrayList = null;
                        }
                        return q0.c(arrayList);
                    default:
                        s0 s0Var = this.Q;
                        return Integer.valueOf(q0.e(s0Var, (o9.e[]) s0Var.f7794j.getValue()));
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Map, java.lang.Object] */
    @Override // o9.e
    public final int a(String str) {
        s8.j.f("name", str);
        Integer num = (Integer) this.f7792h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // o9.e
    public final String b() {
        return this.f7786a;
    }

    @Override // o9.e
    public f2.h c() {
        return o9.i.f7130h;
    }

    @Override // o9.e
    public final int d() {
        return this.f7788c;
    }

    @Override // o9.e
    public final String e(int i10) {
        return this.e[i10];
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [c8.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [c8.g, java.lang.Object] */
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof s0) {
                o9.e eVar = (o9.e) obj;
                if (this.f7786a.equals(eVar.b()) && Arrays.equals((o9.e[]) this.f7794j.getValue(), (o9.e[]) ((s0) obj).f7794j.getValue())) {
                    int d10 = eVar.d();
                    int i10 = this.f7788c;
                    if (i10 == d10) {
                        for (int i11 = 0; i11 < i10; i11++) {
                            if (s8.j.b(j(i11).b(), eVar.j(i11).b()) && s8.j.b(j(i11).c(), eVar.j(i11).c())) {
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

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map, java.lang.Object] */
    @Override // q9.k
    public final Set g() {
        return this.f7792h.keySet();
    }

    @Override // o9.e
    public final List getAnnotations() {
        return d8.v.P;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [c8.g, java.lang.Object] */
    public int hashCode() {
        return ((Number) this.f7795k.getValue()).intValue();
    }

    @Override // o9.e
    public final List i(int i10) {
        List list = this.f7790f[i10];
        if (list == null) {
            return d8.v.P;
        }
        return list;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [c8.g, java.lang.Object] */
    @Override // o9.e
    public o9.e j(int i10) {
        return ((m9.a[]) this.f7793i.getValue())[i10].d();
    }

    @Override // o9.e
    public final boolean k(int i10) {
        return this.f7791g[i10];
    }

    public final void l(String str, boolean z3) {
        s8.j.f("name", str);
        int i10 = this.f7789d + 1;
        this.f7789d = i10;
        String[] strArr = this.e;
        strArr[i10] = str;
        this.f7791g[i10] = z3;
        this.f7790f[i10] = null;
        if (i10 == this.f7788c - 1) {
            HashMap hashMap = new HashMap();
            int length = strArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                hashMap.put(strArr[i11], Integer.valueOf(i11));
            }
            this.f7792h = hashMap;
        }
    }

    public String toString() {
        return q0.g(this);
    }
}
