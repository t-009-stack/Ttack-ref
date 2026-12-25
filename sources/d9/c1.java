package d9;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c1 extends CancellationException {
    public final transient i1 P;

    public c1(String str, Throwable th, i1 i1Var) {
        super(str);
        this.P = i1Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof c1) {
                c1 c1Var = (c1) obj;
                if (s8.j.b(c1Var.getMessage(), getMessage())) {
                    Object obj2 = c1Var.P;
                    if (obj2 == null) {
                        obj2 = l1.Q;
                    }
                    Object obj3 = this.P;
                    if (obj3 == null) {
                        obj3 = l1.Q;
                    }
                    if (!s8.j.b(obj2, obj3) || !s8.j.b(c1Var.getCause(), getCause())) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        int i10;
        String message = getMessage();
        s8.j.c(message);
        int hashCode = message.hashCode() * 31;
        Object obj = this.P;
        if (obj == null) {
            obj = l1.Q;
        }
        int i11 = 0;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = (hashCode + i10) * 31;
        Throwable cause = getCause();
        if (cause != null) {
            i11 = cause.hashCode();
        }
        return i12 + i11;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("; job=");
        Object obj = this.P;
        if (obj == null) {
            obj = l1.Q;
        }
        sb2.append(obj);
        return sb2.toString();
    }
}
