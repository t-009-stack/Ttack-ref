package com.oxprobabillity.hardtack;

import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class rc {

    /* renamed from: f, reason: collision with root package name */
    public static final d9.v0 f2105f;

    /* renamed from: g, reason: collision with root package name */
    public static final c8.o f2106g;

    /* renamed from: a, reason: collision with root package name */
    public final File f2107a;

    /* renamed from: b, reason: collision with root package name */
    public volatile long f2108b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f2109c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f2110d;
    public final Object e = new Object();

    static {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new k0(1));
        s8.j.e("newSingleThreadExecutor(...)", newSingleThreadExecutor);
        f2105f = new d9.v0(newSingleThreadExecutor);
        f2106g = z.c.I(new g9(20));
    }

    public rc(File file) {
        this.f2107a = file;
    }

    public final void a() {
        this.f2109c = true;
        synchronized (this.e) {
            if (this.f2108b != 0) {
                LlamaNative.INSTANCE.stop(this.f2108b, true);
            }
        }
    }
}
