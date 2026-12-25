package r6;

import com.google.gson.JsonElement;
import d2.s1;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final ThreadLocal f7967a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f7968b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final s1 f7969c;

    /* renamed from: d, reason: collision with root package name */
    public final u6.c f7970d;
    public final List e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f7971f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f7972g;

    public l(t6.h hVar, a aVar, HashMap hashMap, boolean z3, boolean z10, boolean z11, int i10, ArrayList arrayList, p pVar, q qVar, ArrayList arrayList2) {
        u6.l lVar;
        i iVar;
        u6.l lVar2;
        s1 s1Var = new s1(hashMap, z11, arrayList2);
        this.f7969c = s1Var;
        this.f7971f = z3;
        this.f7972g = z10;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(u6.v.A);
        if (pVar == t.P) {
            lVar = u6.m.f8748c;
        } else {
            lVar = new u6.l(1, pVar);
        }
        arrayList3.add(lVar);
        arrayList3.add(hVar);
        arrayList3.addAll(arrayList);
        arrayList3.add(u6.v.f8782p);
        arrayList3.add(u6.v.f8773g);
        arrayList3.add(u6.v.f8771d);
        arrayList3.add(u6.v.e);
        arrayList3.add(u6.v.f8772f);
        if (i10 == 1) {
            iVar = u6.v.f8777k;
        } else {
            iVar = new i(2);
        }
        arrayList3.add(new u6.t(Long.TYPE, Long.class, iVar));
        arrayList3.add(new u6.t(Double.TYPE, Double.class, new i(0)));
        arrayList3.add(new u6.t(Float.TYPE, Float.class, new i(1)));
        if (qVar == t.Q) {
            lVar2 = u6.d.f8728d;
        } else {
            lVar2 = new u6.l(0, new u6.d(qVar));
        }
        arrayList3.add(lVar2);
        arrayList3.add(u6.v.f8774h);
        arrayList3.add(u6.v.f8775i);
        arrayList3.add(new u6.s(AtomicLong.class, new j(iVar, 0).nullSafe(), 0));
        int i11 = 0;
        arrayList3.add(new u6.s(AtomicLongArray.class, new j(iVar, 1).nullSafe(), i11));
        arrayList3.add(u6.v.f8776j);
        arrayList3.add(u6.v.f8778l);
        arrayList3.add(u6.v.f8783q);
        arrayList3.add(u6.v.f8784r);
        arrayList3.add(new u6.s(BigDecimal.class, u6.v.f8779m, i11));
        arrayList3.add(new u6.s(BigInteger.class, u6.v.f8780n, i11));
        arrayList3.add(new u6.s(t6.j.class, u6.v.f8781o, i11));
        arrayList3.add(u6.v.f8785s);
        arrayList3.add(u6.v.f8786t);
        arrayList3.add(u6.v.f8788v);
        arrayList3.add(u6.v.f8789w);
        arrayList3.add(u6.v.f8791y);
        arrayList3.add(u6.v.f8787u);
        arrayList3.add(u6.v.f8769b);
        arrayList3.add(u6.d.f8727c);
        arrayList3.add(u6.v.f8790x);
        if (x6.c.f9496a) {
            arrayList3.add(x6.c.e);
            arrayList3.add(x6.c.f9499d);
            arrayList3.add(x6.c.f9500f);
        }
        arrayList3.add(u6.b.f8723d);
        arrayList3.add(u6.v.f8768a);
        arrayList3.add(new u6.c(s1Var, 0));
        arrayList3.add(new u6.c(s1Var, 2));
        u6.c cVar = new u6.c(s1Var, 1);
        this.f7970d = cVar;
        arrayList3.add(cVar);
        arrayList3.add(u6.v.B);
        arrayList3.add(new u6.r(s1Var, aVar, hVar, cVar, arrayList2));
        this.e = Collections.unmodifiableList(arrayList3);
    }

    public static void a(double d10) {
        if (!Double.isNaN(d10) && !Double.isInfinite(d10)) {
            return;
        }
        throw new IllegalArgumentException(d10 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.Class r6, java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 199
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r6.l.b(java.lang.Class, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [r6.k, java.lang.Object] */
    public final u c(y6.a aVar) {
        boolean z3;
        ConcurrentHashMap concurrentHashMap = this.f7968b;
        u uVar = (u) concurrentHashMap.get(aVar);
        if (uVar != null) {
            return uVar;
        }
        ThreadLocal threadLocal = this.f7967a;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z3 = true;
        } else {
            u uVar2 = (u) map.get(aVar);
            if (uVar2 != null) {
                return uVar2;
            }
            z3 = false;
        }
        try {
            ?? obj = new Object();
            u uVar3 = null;
            obj.f7966a = null;
            map.put(aVar, obj);
            Iterator it = this.e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                uVar3 = ((v) it.next()).create(this, aVar);
                if (uVar3 != null) {
                    if (obj.f7966a == null) {
                        obj.f7966a = uVar3;
                        map.put(aVar, uVar3);
                    } else {
                        throw new AssertionError("Delegate is already set");
                    }
                }
            }
            if (z3) {
                threadLocal.remove();
            }
            if (uVar3 != null) {
                if (z3) {
                    concurrentHashMap.putAll(map);
                }
                return uVar3;
            }
            throw new IllegalArgumentException("GSON (2.10.1) cannot handle " + aVar);
        } catch (Throwable th) {
            if (z3) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    public final u d(v vVar, y6.a aVar) {
        List<v> list = this.e;
        if (!list.contains(vVar)) {
            vVar = this.f7970d;
        }
        boolean z3 = false;
        for (v vVar2 : list) {
            if (!z3) {
                if (vVar2 == vVar) {
                    z3 = true;
                }
            } else {
                u create = vVar2.create(this, aVar);
                if (create != null) {
                    return create;
                }
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public final z6.c e(Writer writer) {
        z6.c cVar = new z6.c(writer);
        cVar.U = this.f7972g;
        cVar.T = false;
        cVar.W = this.f7971f;
        return cVar;
    }

    public final String f(Object obj) {
        if (obj == null) {
            JsonElement jsonElement = o.P;
            StringWriter stringWriter = new StringWriter();
            try {
                h(jsonElement, e(stringWriter));
                return stringWriter.toString();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return g(obj, obj.getClass());
    }

    public final String g(Object obj, Class cls) {
        StringWriter stringWriter = new StringWriter();
        try {
            i(obj, cls, e(stringWriter));
            return stringWriter.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public final void h(JsonElement jsonElement, z6.c cVar) {
        boolean z3 = cVar.T;
        cVar.T = true;
        boolean z10 = cVar.U;
        cVar.U = this.f7972g;
        boolean z11 = cVar.W;
        cVar.W = this.f7971f;
        try {
            try {
                u6.v.f8792z.getClass();
                i.b(jsonElement, cVar);
                cVar.T = z3;
                cVar.U = z10;
                cVar.W = z11;
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (AssertionError e10) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e10.getMessage(), e10);
            }
        } catch (Throwable th) {
            cVar.T = z3;
            cVar.U = z10;
            cVar.W = z11;
            throw th;
        }
    }

    public final void i(Object obj, Class cls, z6.c cVar) {
        u c10 = c(new y6.a(cls));
        boolean z3 = cVar.T;
        cVar.T = true;
        boolean z10 = cVar.U;
        cVar.U = this.f7972g;
        boolean z11 = cVar.W;
        cVar.W = this.f7971f;
        try {
            try {
                c10.write(cVar, obj);
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (AssertionError e10) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e10.getMessage(), e10);
            }
        } finally {
            cVar.T = z3;
            cVar.U = z10;
            cVar.W = z11;
        }
    }

    public final String toString() {
        return "{serializeNulls:" + this.f7971f + ",factories:" + this.e + ",instanceCreators:" + this.f7969c + "}";
    }
}
