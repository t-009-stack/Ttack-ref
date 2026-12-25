package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class pn {

    /* renamed from: a, reason: collision with root package name */
    public static final m4.s f2049a;

    /* renamed from: b, reason: collision with root package name */
    public static final m4.s f2050b;

    static {
        m4.z zVar = m4.z.U;
        m4.e0 C = f2.h.C(2131230721, zVar);
        m4.z zVar2 = m4.z.V;
        m4.e0 C2 = f2.h.C(2131230722, zVar2);
        m4.z zVar3 = m4.z.W;
        f2049a = new m4.s(d8.l.M(new m4.n[]{C, C2, f2.h.C(2131230720, zVar3)}));
        List K = z.c.K(zVar, zVar2, zVar3);
        ArrayList arrayList = new ArrayList(d8.p.T(K, 10));
        Iterator it = K.iterator();
        while (it.hasNext()) {
            arrayList.add(new m4.l((m4.z) it.next(), new m4.y(new m4.x[0])));
        }
        f2050b = new m4.s(arrayList);
    }

    public static final String a(long j7) {
        return h7.e("#%06X", Integer.valueOf(f3.y.x(j7) & 16777215));
    }

    public static final mh b() {
        if (((Boolean) qn.f2079b.getValue()).booleanValue() && qn.a() != q.T) {
            return mh.f1920r;
        }
        int ordinal = qn.a().ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        return mh.f1922t;
                    }
                    throw new RuntimeException();
                }
                return mh.f1921s;
            }
            return mh.f1920r;
        }
        if (((Boolean) qn.f2078a.getValue()).booleanValue()) {
            return mh.f1920r;
        }
        return mh.f1921s;
    }
}
