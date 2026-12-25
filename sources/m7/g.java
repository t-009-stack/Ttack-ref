package m7;

import a7.m;
import a7.n;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends h {

    /* renamed from: c, reason: collision with root package name */
    public static final h[] f6645c = new h[0];

    /* renamed from: d, reason: collision with root package name */
    public static final k[] f6646d = new k[0];

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6647a;

    /* renamed from: b, reason: collision with root package name */
    public final h[] f6648b;

    public g(int i10, Map map) {
        Collection collection;
        Collection collection2;
        boolean z3;
        this.f6647a = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                if (map == null) {
                    collection = null;
                } else {
                    collection = (Collection) map.get(a7.d.Q);
                }
                ArrayList arrayList = new ArrayList();
                if (collection != null) {
                    if (collection.contains(a7.a.W)) {
                        arrayList.add(new e(0));
                    } else if (collection.contains(a7.a.f134d0)) {
                        arrayList.add(new e(3));
                    }
                    if (collection.contains(a7.a.V)) {
                        arrayList.add(new e(2));
                    }
                    if (collection.contains(a7.a.f135e0)) {
                        arrayList.add(new e(1));
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(new e(0));
                    arrayList.add(new e(2));
                    arrayList.add(new e(1));
                }
                this.f6648b = (k[]) arrayList.toArray(f6646d);
                return;
            default:
                if (map == null) {
                    collection2 = null;
                } else {
                    collection2 = (Collection) map.get(a7.d.Q);
                }
                if (map != null && map.get(a7.d.U) != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ArrayList arrayList2 = new ArrayList();
                if (collection2 != null) {
                    if (collection2.contains(a7.a.W) || collection2.contains(a7.a.f134d0) || collection2.contains(a7.a.V) || collection2.contains(a7.a.f135e0)) {
                        arrayList2.add(new g(1, map));
                    }
                    if (collection2.contains(a7.a.R)) {
                        arrayList2.add(new c(z3));
                    }
                    if (collection2.contains(a7.a.S)) {
                        arrayList2.add(new d());
                    }
                    if (collection2.contains(a7.a.T)) {
                        arrayList2.add(new Object());
                    }
                    if (collection2.contains(a7.a.X)) {
                        arrayList2.add(new f());
                    }
                    if (collection2.contains(a7.a.Q)) {
                        arrayList2.add(new a());
                    }
                    if (collection2.contains(a7.a.f132b0)) {
                        arrayList2.add(new n7.e());
                    }
                    if (collection2.contains(a7.a.f133c0)) {
                        arrayList2.add(new o7.c());
                    }
                }
                if (arrayList2.isEmpty()) {
                    arrayList2.add(new g(1, map));
                    arrayList2.add(new c(false));
                    arrayList2.add(new a());
                    arrayList2.add(new d());
                    arrayList2.add(new Object());
                    arrayList2.add(new f());
                    arrayList2.add(new n7.e());
                    arrayList2.add(new o7.c());
                }
                this.f6648b = (h[]) arrayList2.toArray(f6645c);
                return;
        }
    }

    @Override // m7.h
    public final n b(int i10, e7.a aVar, Map map) {
        boolean z3;
        Collection collection;
        boolean z10;
        switch (this.f6647a) {
            case 0:
                h[] hVarArr = this.f6648b;
                for (int i11 = 0; i11 < hVarArr.length; i11++) {
                    try {
                        return hVarArr[i11].b(i10, aVar, map);
                    } catch (m unused) {
                    }
                }
                throw a7.j.a();
            default:
                int[] m10 = k.m(aVar);
                for (k kVar : (k[]) this.f6648b) {
                    try {
                        n k10 = kVar.k(i10, aVar, m10, map);
                        if (k10.f152d == a7.a.W && k10.f149a.charAt(0) == '0') {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (map == null) {
                            collection = null;
                        } else {
                            collection = (Collection) map.get(a7.d.Q);
                        }
                        a7.a aVar2 = a7.a.f134d0;
                        if (collection != null && !collection.contains(aVar2)) {
                            z10 = false;
                            if (!z3 && z10) {
                                n nVar = new n(k10.f149a.substring(1), k10.f150b, k10.f151c, aVar2);
                                nVar.a(k10.e);
                                return nVar;
                            }
                        }
                        z10 = true;
                        return !z3 ? k10 : k10;
                    } catch (m unused2) {
                    }
                }
                throw a7.j.a();
        }
    }

    @Override // m7.h, a7.l
    public final void reset() {
        switch (this.f6647a) {
            case 0:
                for (h hVar : this.f6648b) {
                    hVar.reset();
                }
                return;
            default:
                for (k kVar : (k[]) this.f6648b) {
                    kVar.getClass();
                }
                return;
        }
    }
}
