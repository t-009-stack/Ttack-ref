package y7;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.URI;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a1 extends j8.i implements r8.e {
    public final /* synthetic */ d2.s1 T;
    public final /* synthetic */ long U;
    public final /* synthetic */ long V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(d2.s1 s1Var, long j7, long j9, String str, h8.c cVar) {
        super(2, cVar);
        this.T = s1Var;
        this.U = j7;
        this.V = j9;
        this.W = str;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((a1) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new a1(this.T, this.U, this.V, this.W, cVar);
    }

    @Override // j8.a
    public final Object o(Object obj) {
        i8.a aVar = i8.a.P;
        za.b.H(obj);
        long j7 = this.U;
        long j9 = this.V;
        d2.s1 s1Var = this.T;
        s1Var.getClass();
        File file = new File(new URI((String) s1Var.R));
        String str = "|" + file.length() + "-" + file.lastModified();
        String str2 = this.W;
        if (str2 != null && !str2.equals(str)) {
            throw new d();
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                byte[] bArr = new byte[(int) (j9 - j7)];
                randomAccessFile.seek(j7);
                randomAccessFile.readFully(bArr);
                c8.j jVar = new c8.j(bArr, str);
                randomAccessFile.close();
                return jVar;
            } finally {
            }
        } catch (IOException unused) {
            throw new a("truncated", 0);
        }
    }
}
