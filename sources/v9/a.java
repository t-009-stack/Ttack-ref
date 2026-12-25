package v9;

import java.util.concurrent.ThreadFactory;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9106a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9107b;

    public /* synthetic */ a(String str, boolean z3) {
        this.f9106a = str;
        this.f9107b = z3;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.f9106a;
        j.f("$name", str);
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(this.f9107b);
        return thread;
    }
}
