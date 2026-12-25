package x8;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class e implements Iterable, t8.a {
    public final long P;
    public final long Q;
    public final long R;

    public e(long j7, long j9) {
        this.P = j7;
        if (j7 < j9) {
            long j10 = j9 % 1;
            long j11 = j7 % 1;
            long j12 = ((j10 < 0 ? j10 + 1 : j10) - (j11 < 0 ? j11 + 1 : j11)) % 1;
            j9 -= j12 < 0 ? j12 + 1 : j12;
        }
        this.Q = j9;
        this.R = 1L;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new f(this.P, this.Q, this.R);
    }
}
