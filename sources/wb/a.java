package wb;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static volatile a f9214a;

    /* JADX WARN: Type inference failed for: r0v0, types: [wb.a, java.lang.Object] */
    static {
        ?? obj = new Object();
        String property = System.getProperty("org.tukaani.xz.ArrayCache");
        if (property == null) {
            property = "Dummy";
        }
        if (!property.equals("Basic")) {
            if (property.equals("Dummy")) {
                f9214a = obj;
                return;
            }
            throw new Error(e2.a.t("Unsupported value '", property, "' in the system property org.tukaani.xz.ArrayCache. Supported values: Dummy, Basic"));
        }
        f9214a = c.f9217a;
    }

    public byte[] a(int i10) {
        return new byte[i10];
    }

    public void b(byte[] bArr) {
    }
}
