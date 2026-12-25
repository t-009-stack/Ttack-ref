package com.oxprobabillity.hardtack;

import android.content.SharedPreferences;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class xi {

    /* renamed from: a, reason: collision with root package name */
    public static final c8.o f2379a = z.c.I(new pe(29));

    public static void a(r8.c cVar) {
        SharedPreferences.Editor edit = b().edit();
        cVar.g(edit);
        edit.apply();
    }

    public static SharedPreferences b() {
        Object value = f2379a.getValue();
        s8.j.e("getValue(...)", value);
        return (SharedPreferences) value;
    }
}
