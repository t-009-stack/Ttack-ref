package x4;

import android.view.View;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w extends h {

    /* renamed from: s0, reason: collision with root package name */
    public final View f9484s0;

    /* renamed from: t0, reason: collision with root package name */
    public final q3.d f9485t0;

    /* renamed from: u0, reason: collision with root package name */
    public v2.f f9486u0;
    public r8.c v0;

    /* renamed from: w0, reason: collision with root package name */
    public r8.c f9487w0;

    /* renamed from: x0, reason: collision with root package name */
    public r8.c f9488x0;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public w(android.content.Context r8, r8.c r9, k2.p r10, v2.g r11, int r12, x3.m1 r13) {
        /*
            r7 = this;
            java.lang.Object r9 = r9.g(r8)
            r5 = r9
            android.view.View r5 = (android.view.View) r5
            q3.d r4 = new q3.d
            r4.<init>()
            r0 = r7
            r1 = r8
            r2 = r10
            r3 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0.f9484s0 = r5
            r0.f9485t0 = r4
            r7 = 0
            r0.setClipChildren(r7)
            java.lang.String r7 = java.lang.String.valueOf(r3)
            r8 = 0
            if (r11 == 0) goto L28
            java.lang.Object r9 = r11.e(r7)
            goto L29
        L28:
            r9 = r8
        L29:
            boolean r10 = r9 instanceof android.util.SparseArray
            if (r10 == 0) goto L30
            r8 = r9
            android.util.SparseArray r8 = (android.util.SparseArray) r8
        L30:
            if (r8 == 0) goto L35
            r5.restoreHierarchyState(r8)
        L35:
            if (r11 == 0) goto L44
            x4.g r8 = new x4.g
            r9 = 2
            r8.<init>(r0, r9)
            v2.f r7 = r11.f(r7, r8)
            r0.setSavableRegistryEntry(r7)
        L44:
            x4.b r7 = x4.b.U
            r0.v0 = r7
            r0.f9487w0 = r7
            r0.f9488x0 = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x4.w.<init>(android.content.Context, r8.c, k2.p, v2.g, int, x3.m1):void");
    }

    public static final void n(w wVar) {
        wVar.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(v2.f fVar) {
        v2.f fVar2 = this.f9486u0;
        if (fVar2 != null) {
            ((v2.h) fVar2).e();
        }
        this.f9486u0 = fVar;
    }

    public final q3.d getDispatcher() {
        return this.f9485t0;
    }

    public final r8.c getReleaseBlock() {
        return this.f9488x0;
    }

    public final r8.c getResetBlock() {
        return this.f9487w0;
    }

    public /* bridge */ /* synthetic */ y3.a getSubCompositionView() {
        return null;
    }

    public final r8.c getUpdateBlock() {
        return this.v0;
    }

    public final void setReleaseBlock(r8.c cVar) {
        this.f9488x0 = cVar;
        setRelease(new g(this, 3));
    }

    public final void setResetBlock(r8.c cVar) {
        this.f9487w0 = cVar;
        setReset(new g(this, 4));
    }

    public final void setUpdateBlock(r8.c cVar) {
        this.v0 = cVar;
        setUpdate(new g(this, 5));
    }

    public View getViewRoot() {
        return this;
    }
}
