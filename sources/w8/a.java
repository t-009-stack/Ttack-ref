package w8;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends v8.a {
    @Override // v8.d
    public final long d(long j7) {
        return ThreadLocalRandom.current().nextLong(j7);
    }

    @Override // v8.d
    public final long e(long j7) {
        return ThreadLocalRandom.current().nextLong(0L, j7);
    }

    @Override // v8.a
    public final Random f() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        j.e("current(...)", current);
        return current;
    }
}
