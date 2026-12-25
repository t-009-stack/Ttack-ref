package u5;

import b1.e2;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s {

    /* renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f8719d = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    public final int f8720a;

    /* renamed from: b, reason: collision with root package name */
    public final e2 f8721b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f8722c = 0;

    public s(e2 e2Var, int i10) {
        this.f8721b = e2Var;
        this.f8720a = i10;
    }

    public final int a(int i10) {
        v5.a b10 = b();
        int a10 = b10.a(16);
        if (a10 != 0) {
            ByteBuffer byteBuffer = (ByteBuffer) b10.S;
            int i11 = a10 + b10.P;
            return byteBuffer.getInt((i10 * 4) + byteBuffer.getInt(i11) + i11 + 4);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [e8.f, java.lang.Object] */
    public final v5.a b() {
        ThreadLocal threadLocal = f8719d;
        v5.a aVar = (v5.a) threadLocal.get();
        v5.a aVar2 = aVar;
        if (aVar == null) {
            ?? fVar = new e8.f();
            threadLocal.set(fVar);
            aVar2 = fVar;
        }
        v5.b bVar = (v5.b) this.f8721b.P;
        int a10 = bVar.a(6);
        if (a10 != 0) {
            int i10 = a10 + bVar.P;
            int i11 = (this.f8720a * 4) + ((ByteBuffer) bVar.S).getInt(i10) + i10 + 4;
            int i12 = ((ByteBuffer) bVar.S).getInt(i11) + i11;
            ByteBuffer byteBuffer = (ByteBuffer) bVar.S;
            aVar2.S = byteBuffer;
            if (byteBuffer != null) {
                aVar2.P = i12;
                int i13 = i12 - byteBuffer.getInt(i12);
                aVar2.Q = i13;
                aVar2.R = ((ByteBuffer) aVar2.S).getShort(i13);
                return aVar2;
            }
            aVar2.P = 0;
            aVar2.Q = 0;
            aVar2.R = 0;
        }
        return aVar2;
    }

    public final String toString() {
        int i10;
        int i11;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        v5.a b10 = b();
        int a10 = b10.a(4);
        if (a10 != 0) {
            i10 = ((ByteBuffer) b10.S).getInt(a10 + b10.P);
        } else {
            i10 = 0;
        }
        sb2.append(Integer.toHexString(i10));
        sb2.append(", codepoints:");
        v5.a b11 = b();
        int a11 = b11.a(16);
        if (a11 != 0) {
            int i12 = a11 + b11.P;
            i11 = ((ByteBuffer) b11.S).getInt(((ByteBuffer) b11.S).getInt(i12) + i12);
        } else {
            i11 = 0;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            sb2.append(Integer.toHexString(a(i13)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
