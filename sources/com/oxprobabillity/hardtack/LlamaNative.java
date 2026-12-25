package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class LlamaNative {
    public static final LlamaNative INSTANCE = new LlamaNative();
    private static final c8.g ready$delegate = z.c.I(new g9(19));
    public static final int $stable = 8;

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public interface Sink {
        boolean piece(byte[] bArr);
    }

    private LlamaNative() {
    }

    public static /* synthetic */ boolean a() {
        return ready_delegate$lambda$0();
    }

    public static final boolean ready_delegate$lambda$0() {
        Object d10;
        LlamaNative llamaNative = INSTANCE;
        try {
            System.loadLibrary("hardtack");
            String str = h7.g().getApplicationInfo().nativeLibraryDir;
            s8.j.e("nativeLibraryDir", str);
            llamaNative.start(str);
            d10 = c8.a0.f1343a;
        } catch (Throwable th) {
            d10 = za.b.d(th);
        }
        return !(d10 instanceof c8.l);
    }

    public final native byte[] apply(long j7, byte[][] bArr, byte[][] bArr2);

    public final native void free(long j7);

    public final native int generate(long j7, byte[] bArr, int i10, float f10, Sink sink);

    public final boolean getReady() {
        return ((Boolean) ready$delegate.getValue()).booleanValue();
    }

    public final native long load(byte[] bArr, int i10, int i11);

    public final native void start(String str);

    public final native void stop(long j7, boolean z3);

    public final native byte[] template(long j7);
}
