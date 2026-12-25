package k9;

import d9.t;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends h {
    public static final e S;

    /* JADX WARN: Type inference failed for: r0v0, types: [k9.e, d9.t, k9.h] */
    static {
        int i10 = k.f5881c;
        int i11 = k.f5882d;
        long j7 = k.e;
        String str = k.f5879a;
        ?? tVar = new t();
        tVar.R = new c(i10, i11, j7, str);
        S = tVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // d9.t
    public final String toString() {
        return "Dispatchers.Default";
    }
}
