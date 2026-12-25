package com.oxprobabillity.hardtack;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r7 {

    /* renamed from: a, reason: collision with root package name */
    public volatile long f2091a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap.KeySetView f2092b;

    /* renamed from: c, reason: collision with root package name */
    public volatile long f2093c;

    public r7() {
        ConcurrentHashMap.KeySetView newKeySet = ConcurrentHashMap.newKeySet();
        s8.j.e("newKeySet(...)", newKeySet);
        this.f2092b = newKeySet;
        this.f2093c = System.currentTimeMillis();
    }
}
