package xa;

import x3.j1;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final j1 f9537a = new j1(1);

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable, java.lang.IllegalStateException, xa.a] */
    public static byte[] a(String str) {
        try {
            return f9537a.b(str.length(), str);
        } catch (Exception e) {
            ?? illegalStateException = new IllegalStateException("exception decoding Hex string: " + e.getMessage());
            illegalStateException.P = e;
            throw illegalStateException;
        }
    }
}
