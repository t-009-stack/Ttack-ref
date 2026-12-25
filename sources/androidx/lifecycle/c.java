package androidx.lifecycle;

import java.lang.reflect.Method;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f470a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f471b;

    public c(int i10, Method method) {
        this.f470a = i10;
        this.f471b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f470a == cVar.f470a && this.f471b.getName().equals(cVar.f471b.getName())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f471b.getName().hashCode() + (this.f470a * 31);
    }
}
