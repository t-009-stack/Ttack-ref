package androidx.lifecycle;

import android.os.Bundle;
import com.oxprobabillity.hardtack.MainActivity;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o0 implements e6.d {

    /* renamed from: a, reason: collision with root package name */
    public final b2.s f482a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f483b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f484c;

    /* renamed from: d, reason: collision with root package name */
    public final c8.o f485d;

    public o0(b2.s sVar, MainActivity mainActivity) {
        s8.j.f("savedStateRegistry", sVar);
        this.f482a = sVar;
        this.f485d = z.c.I(new n0(mainActivity, 0));
    }

    @Override // e6.d
    public final Bundle a() {
        Bundle c10 = f2.c.c((c8.j[]) Arrays.copyOf(new c8.j[0], 0));
        Bundle bundle = this.f484c;
        if (bundle != null) {
            c10.putAll(bundle);
        }
        for (Map.Entry entry : ((p0) this.f485d.getValue()).f486b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle a10 = ((b.f) ((j0) entry.getValue()).f476a.e).a();
            if (!a10.isEmpty()) {
                s8.j.f("key", str);
                c10.putBundle(str, a10);
            }
        }
        this.f483b = false;
        return c10;
    }

    public final void b() {
        if (!this.f483b) {
            Bundle g5 = this.f482a.g("androidx.lifecycle.internal.SavedStateHandlesProvider");
            Bundle c10 = f2.c.c((c8.j[]) Arrays.copyOf(new c8.j[0], 0));
            Bundle bundle = this.f484c;
            if (bundle != null) {
                c10.putAll(bundle);
            }
            if (g5 != null) {
                c10.putAll(g5);
            }
            this.f484c = c10;
            this.f483b = true;
        }
    }
}
