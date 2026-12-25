package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w0 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ r8.c Q;

    public /* synthetic */ w0(r8.c cVar, int i10) {
        this.P = i10;
        this.Q = cVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        long j7;
        switch (this.P) {
            case 0:
                return this.Q.g(Long.valueOf(((Number) obj).longValue() / 1000000));
            default:
                w2.j jVar = (w2.j) obj;
                synchronized (w2.l.f9156c) {
                    j7 = w2.l.e;
                    w2.l.e = 1 + j7;
                }
                return new w2.e(j7, jVar, this.Q);
        }
    }
}
