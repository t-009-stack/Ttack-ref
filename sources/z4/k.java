package z4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends h {
    public final /* synthetic */ l W;

    public k(l lVar) {
        this.W = lVar;
    }

    @Override // z4.h
    public final String g() {
        i iVar = (i) this.W.P.get();
        if (iVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + iVar.f10610a + "]";
    }
}
