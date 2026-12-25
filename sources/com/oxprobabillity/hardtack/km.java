package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class km {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f1884a;

    public km(double d10) {
        List K = z.c.K(Double.valueOf(1.0d), Double.valueOf(2.0d), Double.valueOf(4.0d), Double.valueOf(8.0d), Double.valueOf(16.0d), Double.valueOf(32.0d), Double.valueOf(64.0d), Double.valueOf(128.0d), Double.valueOf(256.0d));
        ArrayList arrayList = new ArrayList();
        for (Object obj : K) {
            if (((Number) obj).doubleValue() < d10) {
                arrayList.add(obj);
            }
        }
        this.f1884a = d8.o.w0(arrayList, Double.valueOf(Math.min(Math.max(1.0d, Math.floor(d10)), 400.0d)));
    }
}
