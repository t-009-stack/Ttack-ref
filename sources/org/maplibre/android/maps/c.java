package org.maplibre.android.maps;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.maplibre.android.MapLibre;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.style.sources.Source;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements View.OnClickListener, DialogInterface.OnClickListener {
    public final Context P;
    public final v Q;
    public Set R;
    public AlertDialog S;

    public c(Context context, v vVar) {
        this.P = context;
        this.Q = vVar;
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, bb.a] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Set set;
        Context context = (Context) new WeakReference(view.getContext()).get();
        if (context == null) {
            set = Collections.EMPTY_SET;
        } else {
            ArrayList arrayList = new ArrayList();
            j0 e = this.Q.e();
            if (e != null) {
                e.l("getSources");
                Iterator it = ((NativeMapView) e.f7388a).v().iterator();
                while (it.hasNext()) {
                    String attribution = ((Source) it.next()).getAttribution();
                    if (!attribution.isEmpty()) {
                        arrayList.add(attribution);
                    }
                }
            }
            new WeakReference(context);
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            if (strArr != null) {
                StringBuilder sb2 = new StringBuilder();
                for (String str : strArr) {
                    if (!str.isEmpty()) {
                        sb2.append(str);
                    }
                }
                String sb3 = sb2.toString();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) Html.fromHtml(sb3, 0);
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    String url = uRLSpan.getURL();
                    int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
                    int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
                    char[] cArr = new char[spanEnd - spanStart];
                    spannableStringBuilder.getChars(spanStart, spanEnd, cArr, 0);
                    String valueOf = String.valueOf(cArr);
                    ?? obj = new Object();
                    obj.f1152a = valueOf;
                    obj.f1153b = url;
                    linkedHashSet.add(obj);
                }
                set = linkedHashSet;
            } else {
                throw new IllegalStateException("Using builder without providing attribution data");
            }
        }
        this.R = set;
        Context context2 = this.P;
        if (context2 instanceof Activity ? ((Activity) context2).isFinishing() : false) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = this.R.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((bb.a) it2.next()).f1152a);
        }
        String[] strArr2 = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
        AlertDialog.Builder builder = new AlertDialog.Builder(context2);
        builder.setTitle(2131624047);
        builder.setAdapter(new ArrayAdapter(context2, 2131492895, strArr2), this);
        this.S = builder.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        Set set = this.R;
        String str = ((bb.a[]) set.toArray(new bb.a[set.size()]))[i10].f1153b;
        boolean contains = str.contains("https://www.mapbox.com/map-feedback");
        Context context = this.P;
        if (contains || str.contains("https://apps.mapbox.com/feedback")) {
            String apiKey = MapLibre.getApiKey();
            Uri.Builder buildUpon = Uri.parse("https://apps.mapbox.com/feedback").buildUpon();
            v vVar = this.Q;
            CameraPosition b10 = vVar.b();
            if (b10 != null) {
                buildUpon.encodedFragment(String.format(Locale.getDefault(), "/%f/%f/%f/%f/%d", Double.valueOf(b10.target.c()), Double.valueOf(b10.target.b()), Double.valueOf(b10.zoom), Double.valueOf(b10.bearing), Integer.valueOf((int) b10.tilt)));
            }
            String packageName = context.getApplicationContext().getPackageName();
            if (packageName != null) {
                buildUpon.appendQueryParameter("referrer", packageName);
            }
            if (apiKey != null) {
                buildUpon.appendQueryParameter("access_token", apiKey);
            }
            j0 e = vVar.e();
            if (e != null) {
                e.l("getUri");
                Matcher matcher = Pattern.compile("^(.*://[^:^/]*)/(.*)/(.*)").matcher(((NativeMapView) e.f7388a).w());
                if (matcher.find()) {
                    String group = matcher.group(2);
                    buildUpon.appendQueryParameter("owner", group).appendQueryParameter("id", matcher.group(3));
                }
            }
            str = buildUpon.build().toString();
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            context.startActivity(intent);
        } catch (ActivityNotFoundException e10) {
            Toast.makeText(context, 2131624046, 1).show();
            za.b.F(e10);
        }
    }
}
