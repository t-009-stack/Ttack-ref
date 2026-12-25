package org.maplibre.android.location;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7166a = 1;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f7167b;

    public /* synthetic */ f0() {
    }

    public void a(int i10) {
        boolean z3;
        org.maplibre.android.maps.d dVar = (org.maplibre.android.maps.d) this.f7167b.get();
        if (dVar != null) {
            if (i10 == 0) {
                if (!dVar.f7332b && (hasMessages(3) || hasMessages(2))) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                removeMessages(3);
                removeMessages(2);
                if (z3) {
                    return;
                }
            }
            Message message = new Message();
            message.what = i10;
            sendMessage(message);
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        switch (this.f7166a) {
            case 0:
                g0 g0Var = (g0) this.f7167b.get();
                if (g0Var != null) {
                    g0Var.a(true);
                    return;
                }
                return;
            default:
                org.maplibre.android.maps.d dVar = (org.maplibre.android.maps.d) this.f7167b.get();
                if (dVar != null) {
                    int i10 = message.what;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            if (i10 != 2) {
                                if (i10 == 3) {
                                    CopyOnWriteArrayList copyOnWriteArrayList = dVar.f7336g;
                                    if (!dVar.f7332b) {
                                        dVar.f7332b = true;
                                        if (!copyOnWriteArrayList.isEmpty()) {
                                            Iterator it = copyOnWriteArrayList.iterator();
                                            while (it.hasNext()) {
                                                ((org.maplibre.android.maps.q) it.next()).b();
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            CopyOnWriteArrayList copyOnWriteArrayList2 = dVar.e;
                            if (!copyOnWriteArrayList2.isEmpty() && !dVar.f7332b) {
                                Iterator it2 = copyOnWriteArrayList2.iterator();
                                while (it2.hasNext()) {
                                    ((org.maplibre.android.maps.d) it2.next()).f7331a.a(2);
                                }
                                return;
                            }
                            return;
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList3 = dVar.f7335f;
                        if (!copyOnWriteArrayList3.isEmpty() && !dVar.f7332b) {
                            Iterator it3 = copyOnWriteArrayList3.iterator();
                            while (it3.hasNext()) {
                                ((org.maplibre.android.maps.r) it3.next()).a();
                            }
                            return;
                        }
                        return;
                    }
                    CopyOnWriteArrayList copyOnWriteArrayList4 = dVar.f7334d;
                    if (dVar.f7332b) {
                        dVar.f7332b = false;
                        if (!copyOnWriteArrayList4.isEmpty()) {
                            Iterator it4 = copyOnWriteArrayList4.iterator();
                            while (it4.hasNext()) {
                                ((org.maplibre.android.maps.d) it4.next()).c(dVar.f7333c);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public f0(g0 g0Var) {
        this.f7167b = new WeakReference(g0Var);
    }
}
