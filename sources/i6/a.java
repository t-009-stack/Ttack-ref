package i6;

import androidx.sqlite.driver.bundled.BundledSQLiteConnectionKt;
import androidx.sqlite.driver.bundled.BundledSQLiteStatementKt;
import f2.e;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements AutoCloseable {
    public final /* synthetic */ int P;
    public final long Q;
    public volatile boolean R;

    public /* synthetic */ a(long j7, int i10) {
        this.P = i10;
        this.Q = j7;
    }

    public a c(String str) {
        long nativePrepare;
        j.f("sql", str);
        if (!this.R) {
            nativePrepare = BundledSQLiteConnectionKt.nativePrepare(this.Q, str);
            return new a(nativePrepare, 1);
        }
        e.R("connection is closed");
        throw null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        switch (this.P) {
            case 0:
                if (!this.R) {
                    BundledSQLiteConnectionKt.nativeClose(this.Q);
                }
                this.R = true;
                return;
            default:
                if (!this.R) {
                    BundledSQLiteStatementKt.nativeClose(this.Q);
                }
                this.R = true;
                return;
        }
    }

    public void e() {
        if (!this.R) {
            return;
        }
        e.R("statement is closed");
        throw null;
    }
}
