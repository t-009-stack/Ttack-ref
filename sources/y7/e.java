package y7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class e extends Exception {
    public final String P;

    public e(String str, String str2, Throwable th) {
        super(str, th);
        this.P = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.P;
        if (str != null) {
            String str2 = super.toString() + " (" + str + ")";
            if (str2 != null) {
                return str2;
            }
        }
        return super.toString();
    }

    public /* synthetic */ e(String str, String str2, int i10) {
        this(str, (i10 & 2) != 0 ? null : str2, (Throwable) null);
    }
}
