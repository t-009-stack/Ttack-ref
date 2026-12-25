package x1;

import android.R;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.textclassifier.TextClassification;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final e f9232a;

    /* renamed from: b, reason: collision with root package name */
    public final b f9233b;

    /* renamed from: c, reason: collision with root package name */
    public final b f9234c;

    /* renamed from: d, reason: collision with root package name */
    public final View f9235d;

    public d(e eVar, b bVar, b bVar2, View view) {
        this.f9232a = eVar;
        this.f9233b = bVar;
        this.f9234c = bVar2;
        this.f9235d = view;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List, java.util.Collection, java.lang.Object] */
    public final boolean a(Menu menu) {
        int i10;
        int i11;
        int i12;
        v1.c cVar = (v1.c) this.f9233b.a();
        int i13 = 0;
        if (s8.j.b(cVar, null)) {
            return false;
        }
        menu.clear();
        ?? r22 = cVar.f8985a;
        int size = r22.size();
        int i14 = 0;
        int i15 = 1;
        int i16 = 1;
        while (i14 < size) {
            v1.b bVar = (v1.b) r22.get(i14);
            int i17 = 2;
            if (bVar instanceof v1.d) {
                i10 = i15 + 1;
                final v1.d dVar = (v1.d) bVar;
                MenuItem add = menu.add(i16, i15, i15, dVar.f8986b);
                add.setShowAsAction(2);
                final int i18 = 0;
                add.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: x1.c
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        int i19;
                        ActivityOptions pendingIntentBackgroundActivityStartMode;
                        switch (i18) {
                            case 0:
                                ((v1.d) dVar).f8988d.g(((d) this).f9232a);
                                return true;
                            default:
                                Context context = (Context) dVar;
                                TextClassification textClassification = (TextClassification) this;
                                String text = textClassification.getText();
                                if (text != null) {
                                    i19 = text.hashCode();
                                } else {
                                    i19 = 0;
                                }
                                PendingIntent activity = PendingIntent.getActivity(context, i19, textClassification.getIntent(), 201326592);
                                if (Build.VERSION.SDK_INT >= 34) {
                                    try {
                                        pendingIntentBackgroundActivityStartMode = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1);
                                        activity.send(pendingIntentBackgroundActivityStartMode.toBundle());
                                        return true;
                                    } catch (PendingIntent.CanceledException e) {
                                        Log.e("TextClassification", "error sending pendingIntent: " + activity + " error: " + e);
                                        return true;
                                    }
                                }
                                activity.send();
                                return true;
                        }
                    }
                });
            } else if (bVar instanceof v1.h) {
                i10 = i15 + 1;
                final Context context = this.f9235d.getContext();
                v1.h hVar = (v1.h) bVar;
                final TextClassification textClassification = hVar.f8994b;
                int i19 = hVar.f8995c;
                if (i19 < 0) {
                    MenuItem add2 = menu.add(R.id.textAssist, R.id.textAssist, i15, textClassification.getLabel());
                    add2.setShowAsAction(2);
                    add2.setIcon(textClassification.getIcon());
                    final int i20 = 1;
                    add2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: x1.c
                        @Override // android.view.MenuItem.OnMenuItemClickListener
                        public final boolean onMenuItemClick(MenuItem menuItem) {
                            int i192;
                            ActivityOptions pendingIntentBackgroundActivityStartMode;
                            switch (i20) {
                                case 0:
                                    ((v1.d) context).f8988d.g(((d) textClassification).f9232a);
                                    return true;
                                default:
                                    Context context2 = (Context) context;
                                    TextClassification textClassification2 = (TextClassification) textClassification;
                                    String text = textClassification2.getText();
                                    if (text != null) {
                                        i192 = text.hashCode();
                                    } else {
                                        i192 = 0;
                                    }
                                    PendingIntent activity = PendingIntent.getActivity(context2, i192, textClassification2.getIntent(), 201326592);
                                    if (Build.VERSION.SDK_INT >= 34) {
                                        try {
                                            pendingIntentBackgroundActivityStartMode = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1);
                                            activity.send(pendingIntentBackgroundActivityStartMode.toBundle());
                                            return true;
                                        } catch (PendingIntent.CanceledException e) {
                                            Log.e("TextClassification", "error sending pendingIntent: " + activity + " error: " + e);
                                            return true;
                                        }
                                    }
                                    activity.send();
                                    return true;
                            }
                        }
                    });
                } else {
                    if (i19 == 0) {
                        i11 = 1;
                    } else {
                        i11 = i13;
                    }
                    final RemoteAction remoteAction = textClassification.getActions().get(i19);
                    if (i11 != 0) {
                        i12 = 16908353;
                    } else {
                        i12 = i13;
                    }
                    MenuItem add3 = menu.add(R.id.textAssist, i12, i15, remoteAction.getTitle());
                    if (i11 == 0) {
                        i17 = 0;
                    }
                    add3.setShowAsAction(i17);
                    if (i11 != 0 || remoteAction.shouldShowIcon()) {
                        add3.setIcon(remoteAction.getIcon().loadDrawable(context));
                    }
                    add3.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: x1.n
                        @Override // android.view.MenuItem.OnMenuItemClickListener
                        public final boolean onMenuItemClick(MenuItem menuItem) {
                            ActivityOptions pendingIntentBackgroundActivityStartMode;
                            PendingIntent actionIntent = remoteAction.getActionIntent();
                            if (Build.VERSION.SDK_INT >= 34) {
                                try {
                                    pendingIntentBackgroundActivityStartMode = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1);
                                    actionIntent.send(pendingIntentBackgroundActivityStartMode.toBundle());
                                } catch (PendingIntent.CanceledException e) {
                                    Log.e("TextClassification", "error sending pendingIntent: " + actionIntent + " error: " + e);
                                }
                                return true;
                            }
                            actionIntent.send();
                            return true;
                        }
                    });
                }
            } else {
                if (bVar instanceof v1.f) {
                    i16++;
                }
                i14++;
                i13 = 0;
            }
            i15 = i10;
            i14++;
            i13 = 0;
        }
        return true;
    }
}
