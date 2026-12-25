package r9;

import s.r0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c {

    /* renamed from: d, reason: collision with root package name */
    public static final b f8009d = new c(new j(false, false, false, true, "    ", "type", true, a.R), t9.a.f8613a);

    /* renamed from: a, reason: collision with root package name */
    public final j f8010a;

    /* renamed from: b, reason: collision with root package name */
    public final t6.e f8011b;

    /* renamed from: c, reason: collision with root package name */
    public final r0 f8012c = new r0(7);

    public c(j jVar, t6.e eVar) {
        this.f8010a = jVar;
        this.f8011b = eVar;
    }

    public final Object a(String str, m9.a aVar) {
        s8.j.f("deserializer", aVar);
        s8.j.f("string", str);
        f3.g gVar = new f3.g(str);
        Object A = new s9.n(this, s9.r.R, gVar, aVar.d()).A(aVar);
        if (gVar.e() == 10) {
            return A;
        }
        f3.g.n(gVar, "Expected EOF after parsing, but had " + str.charAt(gVar.f3529b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(m9.a aVar, Object obj) {
        char[] cArr;
        Object removeLast;
        s8.j.f("serializer", aVar);
        d5.d dVar = new d5.d();
        s9.b bVar = s9.b.R;
        synchronized (bVar) {
            d8.k kVar = (d8.k) bVar.Q;
            cArr = null;
            if (kVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = kVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                bVar.P -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        dVar.f2871c = cArr;
        try {
            new s9.o(new e0.i(dVar), this, s9.r.R, new s9.o[s9.r.W.a()]).s(aVar, obj);
            return dVar.toString();
        } finally {
            dVar.c();
        }
    }
}
