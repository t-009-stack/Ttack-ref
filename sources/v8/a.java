package v8;

import java.util.Random;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a extends d {
    @Override // v8.d
    public final int a(int i10) {
        return (f().nextInt() >>> (32 - i10)) & ((-i10) >> 31);
    }

    @Override // v8.d
    public final int b() {
        return f().nextInt();
    }

    @Override // v8.d
    public final long c() {
        return f().nextLong();
    }

    public abstract Random f();
}
