package y7;

import androidx.sqlite.driver.bundled.BundledSQLiteStatementKt;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g2 implements AutoCloseable {
    public final i6.a P;
    public final LinkedHashMap Q;

    public g2(File file, f2 f2Var) {
        s8.j.f("file", file);
        int i10 = 1;
        this.Q = new LinkedHashMap(16, 0.75f, true);
        String m10 = a1.a.m("file:", file.getAbsoluteFile().toURI().getRawPath());
        int ordinal = f2Var.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    m10 = ((Object) m10) + "?immutable=1";
                } else {
                    throw new RuntimeException();
                }
            }
        } else {
            i10 = 6;
        }
        try {
            this.P = new androidx.lifecycle.v0(1).a(32832 | i10, m10);
            c("PRAGMA busy_timeout=10000");
        } catch (RuntimeException e) {
            String message = e.getMessage();
            message = message == null ? e.toString() : message;
            if (a9.u.R(message, "Error code: 13,", false)) {
                throw new a();
            }
            throw new a(e, message);
        }
    }

    public final void c(String str) {
        boolean nativeStep;
        s8.j.f("sql", str);
        try {
            i6.a c10 = this.P.c(str);
            do {
                try {
                    c10.e();
                    nativeStep = BundledSQLiteStatementKt.nativeStep(c10.Q);
                } finally {
                }
            } while (nativeStep);
            f2.g.q(c10, null);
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

    @Override // java.lang.AutoCloseable
    public final void close() {
        LinkedHashMap linkedHashMap = this.Q;
        Collection values = linkedHashMap.values();
        s8.j.e("<get-values>(...)", values);
        Iterator it = values.iterator();
        while (it.hasNext()) {
            ((o2) it.next()).f10128a.close();
        }
        linkedHashMap.clear();
        this.P.close();
    }

    public final Long e(String str) {
        Long l10;
        long nativeGetLong;
        o2 g5 = g(str);
        try {
            if (g5.i()) {
                i6.a aVar = g5.f10128a;
                aVar.e();
                nativeGetLong = BundledSQLiteStatementKt.nativeGetLong(aVar.Q, 0);
                l10 = Long.valueOf(nativeGetLong);
            } else {
                l10 = null;
            }
            return l10;
        } finally {
            g5.g();
        }
    }

    public final o2 g(String str) {
        s8.j.f("sql", str);
        LinkedHashMap linkedHashMap = this.Q;
        o2 o2Var = (o2) linkedHashMap.get(str);
        if (o2Var != null) {
            o2Var.g();
            return o2Var;
        }
        try {
            o2 o2Var2 = new o2(this.P.c(str));
            if (linkedHashMap.size() >= 64) {
                Iterator it = linkedHashMap.entrySet().iterator();
                ((o2) ((Map.Entry) it.next()).getValue()).f10128a.close();
                it.remove();
            }
            linkedHashMap.put(str, o2Var2);
            return o2Var2;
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
}
