package com.oxprobabillity.hardtack;

import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class k0 implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1861a;

    public /* synthetic */ k0(int i10) {
        this.f1861a = i10;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f1861a) {
            case 0:
                Thread thread = new Thread(runnable, "beacon");
                thread.setDaemon(true);
                return thread;
            default:
                return f2.e.Q("llama", new a0.a(22, runnable), 6);
        }
    }
}
