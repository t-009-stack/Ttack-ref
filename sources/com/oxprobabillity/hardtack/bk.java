package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class bk {
    public static final xj Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final String f1492a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1493b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1494c;

    /* renamed from: d, reason: collision with root package name */
    public final ak f1495d;

    public /* synthetic */ bk(int i10, String str, String str2, String str3, ak akVar) {
        if (3 == (i10 & 3)) {
            this.f1492a = str;
            this.f1493b = str2;
            if ((i10 & 4) == 0) {
                this.f1494c = null;
            } else {
                this.f1494c = str3;
            }
            if ((i10 & 8) == 0) {
                this.f1495d = null;
                return;
            } else {
                this.f1495d = akVar;
                return;
            }
        }
        q9.q0.f(i10, 3, wj.f2346a.d());
        throw null;
    }
}
