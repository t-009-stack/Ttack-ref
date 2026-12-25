package com.oxprobabillity.hardtack;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class vm {

    /* renamed from: a, reason: collision with root package name */
    public final String f2314a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2315b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2316c;

    /* renamed from: d, reason: collision with root package name */
    public final cp f2317d;
    public final ArrayList e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f2318f;

    public vm(String str, String str2, int i10, cp cpVar, ArrayList arrayList) {
        s8.j.f("latin", str);
        s8.j.f("english", str2);
        this.f2314a = str;
        this.f2315b = str2;
        this.f2316c = i10;
        this.f2317d = cpVar;
        this.e = arrayList;
        this.f2318f = d8.p.U(arrayList);
    }

    public final String a() {
        return e9.F1(this.f2314a, new Object[0], "sky", null, 24);
    }
}
