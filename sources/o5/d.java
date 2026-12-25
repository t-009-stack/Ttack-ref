package o5;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends FrameLayout {
    public static final Object R = new Object();
    public final ArrayList P;
    public c Q;

    public d(Context context, List list) {
        super(context);
        this.P = new ArrayList();
        setProtections(list);
    }

    private g getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(2131296459);
        if (tag instanceof g) {
            return (g) tag;
        }
        g gVar = new g(viewGroup);
        viewGroup.setTag(2131296459, gVar);
        return gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b0 A[LOOP:0: B:4:0x0023->B:18:0x00b0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r13 = this;
            java.util.ArrayList r0 = r13.P
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto La
            goto Lc1
        La:
            o5.g r1 = r13.getOrInstallSystemBarStateMonitor()
            o5.c r2 = new o5.c
            r2.<init>(r1, r0)
            r13.Q = r2
            int r0 = r13.getChildCount()
            o5.c r1 = r13.Q
            java.util.ArrayList r1 = r1.f7062a
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        L23:
            if (r3 >= r1) goto Lc1
            o5.c r4 = r13.Q
            java.util.ArrayList r4 = r4.f7062a
            java.lang.Object r4 = r4.get(r3)
            o5.a r4 = (o5.a) r4
            android.content.Context r5 = r13.getContext()
            int r6 = r3 + r0
            o5.b r7 = r4.f7048b
            int r4 = r4.f7047a
            r8 = 1
            r9 = 4
            r10 = -1
            if (r4 == r8) goto L64
            r8 = 2
            if (r4 == r8) goto L5f
            if (r4 == r9) goto L58
            r8 = 8
            if (r4 != r8) goto L4c
            int r4 = r7.f7055b
            r8 = 80
            goto L68
        L4c:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unexpected side: "
            java.lang.String r0 = s.y.c(r4, r0)
            r13.<init>(r0)
            throw r13
        L58:
            int r4 = r7.f7054a
            r8 = 5
        L5b:
            r12 = r10
            r10 = r4
            r4 = r12
            goto L68
        L5f:
            int r4 = r7.f7055b
            r8 = 48
            goto L68
        L64:
            int r4 = r7.f7054a
            r8 = 3
            goto L5b
        L68:
            android.widget.FrameLayout$LayoutParams r11 = new android.widget.FrameLayout$LayoutParams
            r11.<init>(r10, r4, r8)
            e5.b r4 = r7.f7056c
            int r8 = r4.f3067a
            r11.leftMargin = r8
            int r8 = r4.f3068b
            r11.topMargin = r8
            int r8 = r4.f3069c
            r11.rightMargin = r8
            int r4 = r4.f3070d
            r11.bottomMargin = r4
            android.view.View r4 = new android.view.View
            r4.<init>(r5)
            java.lang.Object r5 = o5.d.R
            r4.setTag(r5)
            float r5 = r7.f7058f
            r4.setTranslationX(r5)
            float r5 = r7.f7059g
            r4.setTranslationY(r5)
            float r5 = r7.f7060h
            r4.setAlpha(r5)
            boolean r5 = r7.f7057d
            if (r5 == 0) goto L9d
            r9 = r2
        L9d:
            r4.setVisibility(r9)
            android.graphics.drawable.ColorDrawable r5 = r7.e
            r4.setBackground(r5)
            l0.a r5 = new l0.a
            r8 = 10
            r5.<init>(r8, r11, r4)
            l0.a r8 = r7.f7061i
            if (r8 != 0) goto Lb9
            r7.f7061i = r5
            r13.addView(r4, r6, r11)
            int r3 = r3 + 1
            goto L23
        Lb9:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?"
            r13.<init>(r0)
            throw r13
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o5.d.a():void");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        int i11;
        if (view != null && view.getTag() != R) {
            c cVar = this.Q;
            if (cVar != null) {
                i11 = cVar.f7062a.size();
            } else {
                i11 = 0;
            }
            int childCount = getChildCount() - i11;
            if (i10 > childCount || i10 < 0) {
                i10 = childCount;
            }
        }
        super.addView(view, i10, layoutParams);
    }

    public final void b() {
        if (this.Q != null) {
            removeViews(getChildCount() - this.Q.f7062a.size(), this.Q.f7062a.size());
            int size = this.Q.f7062a.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((a) this.Q.f7062a.get(i10)).f7048b.f7061i = null;
            }
            c cVar = this.Q;
            ArrayList arrayList = cVar.f7062a;
            if (!cVar.f7066f) {
                cVar.f7066f = true;
                cVar.f7063b.f7068b.remove(cVar);
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    ((a) arrayList.get(size2)).e = null;
                }
                arrayList.clear();
            }
            this.Q = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.Q != null) {
            b();
        }
        a();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(2131296459);
        if (tag instanceof g) {
            g gVar = (g) tag;
            if (!gVar.f7068b.isEmpty()) {
                return;
            }
            gVar.f7067a.post(new a3.a(23, gVar));
            viewGroup.setTag(2131296459, null);
        }
    }

    public void setProtections(List<a> list) {
        ArrayList arrayList = this.P;
        arrayList.clear();
        arrayList.addAll(list);
        if (isAttachedToWindow()) {
            b();
            a();
            requestApplyInsets();
        }
    }
}
