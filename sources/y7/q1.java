package y7;

import androidx.sqlite.driver.bundled.BundledSQLiteStatementKt;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class q1 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;

    public /* synthetic */ q1(int i10, int i11, int i12) {
        this.P = i12;
        this.Q = i10;
        this.R = i11;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        o2 g5;
        int nativeGetColumnType;
        byte[] nativeGetBlob;
        int nativeGetColumnType2;
        byte[] nativeGetBlob2;
        int i10 = this.P;
        byte[] bArr = null;
        int i11 = this.R;
        int i12 = this.Q;
        g2 g2Var = (g2) obj;
        switch (i10) {
            case 0:
                s8.j.f("it", g2Var);
                x8.d dVar = i.Y;
                g5 = g2Var.g("SELECT tile_data FROM tiles WHERE zoom_level=? AND tile_column=? AND tile_row=?");
                g5.b(1, 14);
                g5.b(2, i12);
                g5.b(3, 16383 - i11);
                try {
                    if (g5.i()) {
                        i6.a aVar = g5.f10128a;
                        aVar.e();
                        long j7 = aVar.Q;
                        nativeGetColumnType = BundledSQLiteStatementKt.nativeGetColumnType(j7, 0);
                        if (nativeGetColumnType == 5) {
                            nativeGetBlob = new byte[0];
                        } else {
                            aVar.e();
                            nativeGetBlob = BundledSQLiteStatementKt.nativeGetBlob(j7, 0);
                        }
                        bArr = nativeGetBlob;
                    }
                    return bArr;
                } finally {
                }
            default:
                s8.j.f("db", g2Var);
                g5 = g2Var.g("SELECT data FROM roads WHERE tile=?");
                g5.d((i12 << 14) | i11, 1);
                try {
                    if (g5.i()) {
                        i6.a aVar2 = g5.f10128a;
                        aVar2.e();
                        long j9 = aVar2.Q;
                        nativeGetColumnType2 = BundledSQLiteStatementKt.nativeGetColumnType(j9, 0);
                        if (nativeGetColumnType2 == 5) {
                            nativeGetBlob2 = new byte[0];
                        } else {
                            aVar2.e();
                            nativeGetBlob2 = BundledSQLiteStatementKt.nativeGetBlob(j9, 0);
                        }
                        bArr = nativeGetBlob2;
                    }
                    return bArr;
                } finally {
                }
        }
    }
}
