package p0;

import android.opengl.EGLSurface;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final EGLSurface f7516a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7517b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7518c;

    public c(EGLSurface eGLSurface, int i10, int i11) {
        if (eGLSurface != null) {
            this.f7516a = eGLSurface;
            this.f7517b = i10;
            this.f7518c = i11;
            return;
        }
        throw new NullPointerException("Null eglSurface");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f7516a.equals(cVar.f7516a) && this.f7517b == cVar.f7517b && this.f7518c == cVar.f7518c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7518c ^ ((((this.f7516a.hashCode() ^ 1000003) * 1000003) ^ this.f7517b) * 1000003);
    }

    public final String toString() {
        return "OutputSurface{eglSurface=" + this.f7516a + ", width=" + this.f7517b + ", height=" + this.f7518c + "}";
    }
}
