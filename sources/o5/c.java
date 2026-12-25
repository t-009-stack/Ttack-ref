package o5;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f7062a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final g f7063b;

    /* renamed from: c, reason: collision with root package name */
    public e5.b f7064c;

    /* renamed from: d, reason: collision with root package name */
    public e5.b f7065d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7066f;

    public c(g gVar, ArrayList arrayList) {
        e5.b bVar = e5.b.e;
        this.f7064c = bVar;
        this.f7065d = bVar;
        a(arrayList, false);
        a(arrayList, true);
        ArrayList arrayList2 = gVar.f7068b;
        if (!arrayList2.contains(this)) {
            arrayList2.add(this);
            e5.b bVar2 = gVar.f7069c;
            e5.b bVar3 = gVar.f7070d;
            this.f7064c = bVar2;
            this.f7065d = bVar3;
            c();
            b(gVar.e);
        }
        this.f7063b = gVar;
    }

    public final void a(List list, boolean z3) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) list.get(i10);
            aVar.getClass();
            if (true == z3) {
                c cVar = aVar.e;
                if (cVar == null) {
                    aVar.e = this;
                    this.f7062a.add(aVar);
                } else {
                    throw new IllegalStateException(aVar + " is already controlled by " + cVar);
                }
            }
        }
    }

    public final void b(int i10) {
        ArrayList arrayList = this.f7062a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            if (!aVar.f7052g) {
                ColorDrawable colorDrawable = aVar.f7051f;
                if (aVar.f7053h != i10) {
                    aVar.f7053h = i10;
                    colorDrawable.setColor(i10);
                    b bVar = aVar.f7048b;
                    bVar.e = colorDrawable;
                    l0.a aVar2 = bVar.f7061i;
                    if (aVar2 != null) {
                        ((View) aVar2.R).setBackground(colorDrawable);
                    }
                }
            }
        }
    }

    public final void c() {
        int i10;
        e5.b c10;
        boolean z3;
        float f10;
        ArrayList arrayList = this.f7062a;
        e5.b bVar = e5.b.e;
        e5.b bVar2 = bVar;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            e5.b bVar3 = this.f7064c;
            e5.b bVar4 = this.f7065d;
            aVar.f7049c = bVar3;
            b bVar5 = aVar.f7048b;
            aVar.f7050d = bVar4;
            if (!bVar5.f7056c.equals(bVar2)) {
                bVar5.f7056c = bVar2;
                l0.a aVar2 = bVar5.f7061i;
                if (aVar2 != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aVar2.Q;
                    layoutParams.leftMargin = bVar2.f3067a;
                    layoutParams.topMargin = bVar2.f3068b;
                    layoutParams.rightMargin = bVar2.f3069c;
                    layoutParams.bottomMargin = bVar2.f3070d;
                    ((View) aVar2.R).setLayoutParams(layoutParams);
                }
            }
            int i11 = aVar.f7047a;
            int i12 = 4;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 4) {
                        if (i11 != 8) {
                            c10 = bVar;
                            i10 = 0;
                        } else {
                            i10 = aVar.f7049c.f3070d;
                            int i13 = aVar.f7050d.f3070d;
                            if (bVar5.f7055b != i13) {
                                bVar5.f7055b = i13;
                                l0.a aVar3 = bVar5.f7061i;
                                if (aVar3 != null) {
                                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) aVar3.Q;
                                    layoutParams2.height = i13;
                                    ((View) aVar3.R).setLayoutParams(layoutParams2);
                                }
                            }
                            c10 = e5.b.c(0, 0, 0, i10);
                        }
                    } else {
                        i10 = aVar.f7049c.f3069c;
                        int i14 = aVar.f7050d.f3069c;
                        if (bVar5.f7054a != i14) {
                            bVar5.f7054a = i14;
                            l0.a aVar4 = bVar5.f7061i;
                            if (aVar4 != null) {
                                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) aVar4.Q;
                                layoutParams3.width = i14;
                                ((View) aVar4.R).setLayoutParams(layoutParams3);
                            }
                        }
                        c10 = e5.b.c(0, 0, i10, 0);
                    }
                } else {
                    i10 = aVar.f7049c.f3068b;
                    int i15 = aVar.f7050d.f3068b;
                    if (bVar5.f7055b != i15) {
                        bVar5.f7055b = i15;
                        l0.a aVar5 = bVar5.f7061i;
                        if (aVar5 != null) {
                            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) aVar5.Q;
                            layoutParams4.height = i15;
                            ((View) aVar5.R).setLayoutParams(layoutParams4);
                        }
                    }
                    c10 = e5.b.c(0, i10, 0, 0);
                }
            } else {
                i10 = aVar.f7049c.f3067a;
                int i16 = aVar.f7050d.f3067a;
                if (bVar5.f7054a != i16) {
                    bVar5.f7054a = i16;
                    l0.a aVar6 = bVar5.f7061i;
                    if (aVar6 != null) {
                        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) aVar6.Q;
                        layoutParams5.width = i16;
                        ((View) aVar6.R).setLayoutParams(layoutParams5);
                    }
                }
                c10 = e5.b.c(i10, 0, 0, 0);
            }
            if (i10 > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (bVar5.f7057d != z3) {
                bVar5.f7057d = z3;
                l0.a aVar7 = bVar5.f7061i;
                if (aVar7 != null) {
                    View view = (View) aVar7.R;
                    if (z3) {
                        i12 = 0;
                    }
                    view.setVisibility(i12);
                }
            }
            float f11 = 0.0f;
            if (i10 > 0) {
                f10 = 1.0f;
            } else {
                f10 = 0.0f;
            }
            aVar.a(f10);
            if (i10 > 0) {
                f11 = 1.0f;
            }
            aVar.b(f11);
            bVar2 = e5.b.a(bVar2, c10);
        }
    }
}
