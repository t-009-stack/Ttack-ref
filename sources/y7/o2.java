package y7;

import androidx.sqlite.driver.bundled.BundledSQLiteStatementKt;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o2 {

    /* renamed from: a, reason: collision with root package name */
    public final i6.a f10128a;

    public o2(i6.a aVar) {
        this.f10128a = aVar;
    }

    public final void a(double d10, int i10) {
        i6.a aVar = this.f10128a;
        aVar.e();
        BundledSQLiteStatementKt.nativeBindDouble(aVar.Q, i10, d10);
    }

    public final void b(int i10, int i11) {
        i6.a aVar = this.f10128a;
        aVar.e();
        BundledSQLiteStatementKt.nativeBindLong(aVar.Q, i10, i11);
    }

    public final void c(int i10, String str) {
        i6.a aVar = this.f10128a;
        long j7 = aVar.Q;
        if (str == null) {
            aVar.e();
            BundledSQLiteStatementKt.nativeBindNull(j7, i10);
        } else {
            aVar.e();
            BundledSQLiteStatementKt.nativeBindText(j7, i10, str);
        }
    }

    public final void d(long j7, int i10) {
        i6.a aVar = this.f10128a;
        aVar.e();
        BundledSQLiteStatementKt.nativeBindLong(aVar.Q, i10, j7);
    }

    public final double e(int i10) {
        double nativeGetDouble;
        i6.a aVar = this.f10128a;
        aVar.e();
        nativeGetDouble = BundledSQLiteStatementKt.nativeGetDouble(aVar.Q, i10);
        return nativeGetDouble;
    }

    public final int f(int i10) {
        long nativeGetLong;
        i6.a aVar = this.f10128a;
        aVar.e();
        nativeGetLong = BundledSQLiteStatementKt.nativeGetLong(aVar.Q, i10);
        return (int) nativeGetLong;
    }

    public final void g() {
        i6.a aVar = this.f10128a;
        long j7 = aVar.Q;
        try {
            aVar.e();
            BundledSQLiteStatementKt.nativeReset(j7);
            aVar.e();
            BundledSQLiteStatementKt.nativeClearBindings(j7);
        } catch (RuntimeException e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            if (a9.u.R(message, "Error code: 13,", false)) {
                throw new a();
            }
            throw new a(e, message);
        }
    }

    public final void h() {
        do {
            try {
            } finally {
                g();
            }
        } while (i());
    }

    public final boolean i() {
        boolean nativeStep;
        try {
            i6.a aVar = this.f10128a;
            aVar.e();
            nativeStep = BundledSQLiteStatementKt.nativeStep(aVar.Q);
            return nativeStep;
        } catch (RuntimeException e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            if (a9.u.R(message, "Error code: 13,", false)) {
                throw new a();
            }
            throw new a(e, message);
        }
    }

    public final String j(int i10) {
        int nativeGetColumnType;
        String nativeGetText;
        i6.a aVar = this.f10128a;
        aVar.e();
        long j7 = aVar.Q;
        nativeGetColumnType = BundledSQLiteStatementKt.nativeGetColumnType(j7, i10);
        if (nativeGetColumnType == 5) {
            return null;
        }
        aVar.e();
        nativeGetText = BundledSQLiteStatementKt.nativeGetText(j7, i10);
        return nativeGetText;
    }
}
