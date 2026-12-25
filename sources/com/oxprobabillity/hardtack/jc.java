package com.oxprobabillity.hardtack;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class jc implements v3.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1822a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f1823b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f1824c;

    public /* synthetic */ jc(float f10, float f11, int i10) {
        this.f1822a = i10;
        this.f1823b = f10;
        this.f1824c = f11;
    }

    public static final void b(ArrayList arrayList, s8.s sVar, v3.p0 p0Var, float f10, ArrayList arrayList2, ArrayList arrayList3, s8.s sVar2, ArrayList arrayList4, s8.s sVar3, s8.s sVar4) {
        if (!arrayList.isEmpty()) {
            sVar.P = p0Var.P(f10) + sVar.P;
        }
        arrayList.add(0, d8.o.H0(arrayList2));
        arrayList3.add(Integer.valueOf(sVar2.P));
        arrayList4.add(Integer.valueOf(sVar.P));
        sVar.P += sVar2.P;
        sVar3.P = Math.max(sVar3.P, sVar4.P);
        arrayList2.clear();
        sVar4.P = 0;
        sVar2.P = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008b A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, s8.s] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, s8.s] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, s8.s] */
    @Override // v3.n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final v3.o0 c(final v3.p0 r22, java.util.List r23, long r24) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.jc.c(v3.p0, java.util.List, long):v3.o0");
    }
}
