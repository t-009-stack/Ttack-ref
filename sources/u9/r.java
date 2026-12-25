package u9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public enum r {
    Q("http/1.0"),
    R("http/1.1"),
    S("spdy/3.1"),
    T("h2"),
    U("h2_prior_knowledge"),
    V("quic");

    public final String P;

    r(String str) {
        this.P = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.P;
    }
}
