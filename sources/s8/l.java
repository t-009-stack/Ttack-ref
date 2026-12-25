package s8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l extends m implements y8.d, r8.c {
    public l(Class cls, String str, String str2, int i10) {
        super(b.P, cls, str, str2, i10);
    }

    @Override // s8.c
    public final y8.a d() {
        u.f8510a.getClass();
        return this;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        k();
        throw null;
    }

    public final void k() {
        if (!this.V) {
            y8.a h6 = h();
            if (h6 != this) {
                ((l) ((y8.d) h6)).k();
                return;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
    }
}
