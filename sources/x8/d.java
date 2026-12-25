package x8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends b {
    public static final d S = new b(1, 0, 1);

    public final boolean a(int i10) {
        if (this.P <= i10 && i10 <= this.Q) {
            return true;
        }
        return false;
    }

    @Override // x8.b
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            if (!isEmpty() || !((d) obj).isEmpty()) {
                d dVar = (d) obj;
                if (this.P == dVar.P && this.Q == dVar.Q) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // x8.b
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.P * 31) + this.Q;
    }

    @Override // x8.b
    public final boolean isEmpty() {
        if (this.P > this.Q) {
            return true;
        }
        return false;
    }

    @Override // x8.b
    public final String toString() {
        return this.P + ".." + this.Q;
    }
}
