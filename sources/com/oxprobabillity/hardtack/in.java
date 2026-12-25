package com.oxprobabillity.hardtack;

import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class in {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f1803a = d8.o.K0(a9.n.q0("if else for while do switch case default break continue return goto struct union enum typedef static const extern inline void int long short char unsigned signed float double sizeof volatile register def class import from as with try except finally raise lambda yield async await pass in is not and or None True False self fn let mut pub impl trait use mod match where func var package interface type map chan go defer range function export new this null undefined true false throw catch include define ifdef ifndef endif elif undef pragma public private protected virtual template typename namespace using bool auto then fi done esac local echo", new char[]{' '}, 6));

    public static final void a(i4.d dVar, String str, int i10, int i11, f3.s sVar) {
        if (sVar == null) {
            dVar.c(str, i10, i11);
            return;
        }
        int e = dVar.e(new i4.g0(sVar.f3588a, 0L, (m4.z) null, (m4.v) null, (m4.w) null, (m4.p) null, (String) null, 0L, (t4.a) null, (t4.p) null, (p4.b) null, 0L, (t4.l) null, (f3.n0) null, 65534));
        try {
            dVar.c(str, i10, i11);
        } finally {
            dVar.d(e);
        }
    }
}
