package ra;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g implements ja.a {
    public final byte[] P;
    public final h3.c Q;

    public g(h3.c cVar, byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        this.P = bArr2;
        this.Q = cVar;
        System.arraycopy(bArr, 0, bArr2, 0, length);
    }
}
