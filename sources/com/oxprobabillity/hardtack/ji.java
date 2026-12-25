package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ji {
    public static final zh Companion = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final c8.g[] f1835c;

    /* renamed from: d, reason: collision with root package name */
    public static final c8.o f1836d;

    /* renamed from: a, reason: collision with root package name */
    public final List f1837a;

    /* renamed from: b, reason: collision with root package name */
    public final List f1838b;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oxprobabillity.hardtack.zh, java.lang.Object] */
    static {
        c8.h hVar = c8.h.P;
        f1835c = new c8.g[]{z.c.H(hVar, new pe(21)), z.c.H(hVar, new pe(22))};
        f1836d = z.c.I(new pe(23));
    }

    public ji() {
        d8.v vVar = d8.v.P;
        this.f1837a = vVar;
        this.f1838b = vVar;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f1837a) {
            fi fiVar = (fi) obj;
            String str = fiVar.f1648a;
            List list = jb.f1817a;
            if (!s8.j.b(str, jb.f().f1657a) && !s8.j.b(fiVar.f1648a, a9.n.x0(2, jb.f().f1657a))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public /* synthetic */ ji(int i10, List list, List list2) {
        int i11 = i10 & 1;
        d8.v vVar = d8.v.P;
        if (i11 == 0) {
            this.f1837a = vVar;
        } else {
            this.f1837a = list;
        }
        if ((i10 & 2) == 0) {
            this.f1838b = vVar;
        } else {
            this.f1838b = list2;
        }
    }
}
