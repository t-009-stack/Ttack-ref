package ra;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends f2.f {
    public final byte[] V;
    public f W;

    public e(byte[] bArr) {
        super(true);
        byte[] bArr2 = new byte[32];
        this.V = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, 32);
    }

    public final f L() {
        f fVar;
        synchronized (this.V) {
            try {
                if (this.W == null) {
                    this.W = new f(ua.b.i(this.V));
                }
                fVar = this.W;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }
}
