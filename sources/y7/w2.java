package y7;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w2 {

    /* renamed from: a, reason: collision with root package name */
    public final t2 f10250a;

    /* renamed from: b, reason: collision with root package name */
    public final ByteBuffer f10251b;

    public w2(t2 t2Var, byte[] bArr) {
        s8.j.f("block", t2Var);
        this.f10250a = t2Var;
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        s8.j.e("wrap(...)", wrap);
        this.f10251b = wrap;
        if (bArr.length == ((t2Var.f10207d - t2Var.f10205b) + 1) * ((t2Var.f10206c - t2Var.f10204a) + 1) * 12) {
        } else {
            throw new a("tile index", 0);
        }
    }
}
