package r;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.TypedArray;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.util.Size;
import android.view.SurfaceHolder;
import c8.o;
import c8.r;
import com.github.luben.zstd.BuildConfig;
import d8.p;
import f0.g2;
import f0.i;
import f0.w0;
import f2.g;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import org.maplibre.android.log.Logger;
import s.r0;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements b0.b {
    public static final e X = new CameraCaptureSession.StateCallback();
    public final Context P;
    public final String Q;
    public final t.d R;
    public final o S;
    public final o T;
    public final o U;
    public final o V;
    public final o W;

    public f(Context context, String str, t.d dVar) {
        j.f("context", context);
        j.f("cameraId", str);
        j.f("cameraManagerCompat", dVar);
        this.P = context;
        this.Q = str;
        this.R = dVar;
        final int i10 = 0;
        this.S = z.c.I(new r8.a(this) { // from class: r.c
            public final /* synthetic */ f Q;

            {
                this.Q = this;
            }

            @Override // r8.a
            public final Object a() {
                s0.b bVar;
                String string;
                boolean isCameraDeviceSetupSupported;
                CameraDevice.CameraDeviceSetup cameraDeviceSetup;
                boolean z3;
                Boolean bool;
                switch (i10) {
                    case 0:
                        f fVar = this.Q;
                        Context context2 = fVar.P;
                        s0.b bVar2 = null;
                        if (Build.VERSION.SDK_INT >= 35) {
                            bVar = new s0.b(context2);
                        } else {
                            bVar = null;
                        }
                        try {
                            ServiceInfo[] serviceInfoArr = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 132).services;
                            if (serviceInfoArr != null) {
                                String str2 = null;
                                for (ServiceInfo serviceInfo : serviceInfoArr) {
                                    Bundle bundle = serviceInfo.metaData;
                                    if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                        if (str2 == null) {
                                            str2 = string;
                                        } else {
                                            throw new IllegalStateException("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                        }
                                    }
                                }
                                if (str2 != null) {
                                    try {
                                        bVar2 = (s0.b) Class.forName(str2).getConstructor(Context.class).newInstance(context2);
                                    } catch (Exception e) {
                                        throw new IllegalStateException("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e);
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        String str3 = fVar.Q;
                        ArrayList arrayList = new ArrayList();
                        if (bVar2 != null) {
                            arrayList.add(new s0.a(bVar2.f8282a, str3));
                        }
                        if (bVar != null) {
                            try {
                                arrayList.add(new s0.a(bVar.f8282a, str3));
                            } catch (UnsupportedOperationException unused2) {
                            }
                        }
                        return new s0.a(arrayList);
                    case BuildConfig.VERSION_CODE /* 1 */:
                        f fVar2 = this.Q;
                        t.d dVar2 = fVar2.R;
                        CameraManager cameraManager = (CameraManager) dVar2.f8546a.f7591a;
                        String str4 = fVar2.Q;
                        isCameraDeviceSetupSupported = cameraManager.isCameraDeviceSetupSupported(str4);
                        if (isCameraDeviceSetupSupported) {
                            cameraDeviceSetup = ((CameraManager) dVar2.f8546a.f7591a).getCameraDeviceSetup(str4);
                            return cameraDeviceSetup;
                        }
                        return null;
                    case Logger.VERBOSE /* 2 */:
                        f fVar3 = this.Q;
                        try {
                            return fVar3.R.a(fVar3.Q);
                        } catch (t.a e10) {
                            throw new Exception(e10);
                        }
                    case Logger.DEBUG /* 3 */:
                        r0 G = r0.G((t.b) this.Q.U.getValue());
                        if (Build.VERSION.SDK_INT >= 33) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        f2.c.m("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", z3);
                        return ((u.c) G.Q).a();
                    default:
                        Context context3 = this.Q.P;
                        try {
                            ServiceInfo[] serviceInfoArr2 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 132).services;
                            if (serviceInfoArr2 == null) {
                                bool = Boolean.FALSE;
                            } else {
                                r i11 = j.i(serviceInfoArr2);
                                while (true) {
                                    if (i11.hasNext()) {
                                        Bundle bundle2 = ((ServiceInfo) i11.next()).metaData;
                                        if (bundle2 != null && bundle2.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") != null) {
                                            bool = Boolean.TRUE;
                                        }
                                    } else {
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                            bool = null;
                        }
                        return Boolean.valueOf(j.b(bool, Boolean.FALSE));
                }
            }
        });
        final int i11 = 1;
        this.T = z.c.I(new r8.a(this) { // from class: r.c
            public final /* synthetic */ f Q;

            {
                this.Q = this;
            }

            @Override // r8.a
            public final Object a() {
                s0.b bVar;
                String string;
                boolean isCameraDeviceSetupSupported;
                CameraDevice.CameraDeviceSetup cameraDeviceSetup;
                boolean z3;
                Boolean bool;
                switch (i11) {
                    case 0:
                        f fVar = this.Q;
                        Context context2 = fVar.P;
                        s0.b bVar2 = null;
                        if (Build.VERSION.SDK_INT >= 35) {
                            bVar = new s0.b(context2);
                        } else {
                            bVar = null;
                        }
                        try {
                            ServiceInfo[] serviceInfoArr = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 132).services;
                            if (serviceInfoArr != null) {
                                String str2 = null;
                                for (ServiceInfo serviceInfo : serviceInfoArr) {
                                    Bundle bundle = serviceInfo.metaData;
                                    if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                        if (str2 == null) {
                                            str2 = string;
                                        } else {
                                            throw new IllegalStateException("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                        }
                                    }
                                }
                                if (str2 != null) {
                                    try {
                                        bVar2 = (s0.b) Class.forName(str2).getConstructor(Context.class).newInstance(context2);
                                    } catch (Exception e) {
                                        throw new IllegalStateException("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e);
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        String str3 = fVar.Q;
                        ArrayList arrayList = new ArrayList();
                        if (bVar2 != null) {
                            arrayList.add(new s0.a(bVar2.f8282a, str3));
                        }
                        if (bVar != null) {
                            try {
                                arrayList.add(new s0.a(bVar.f8282a, str3));
                            } catch (UnsupportedOperationException unused2) {
                            }
                        }
                        return new s0.a(arrayList);
                    case BuildConfig.VERSION_CODE /* 1 */:
                        f fVar2 = this.Q;
                        t.d dVar2 = fVar2.R;
                        CameraManager cameraManager = (CameraManager) dVar2.f8546a.f7591a;
                        String str4 = fVar2.Q;
                        isCameraDeviceSetupSupported = cameraManager.isCameraDeviceSetupSupported(str4);
                        if (isCameraDeviceSetupSupported) {
                            cameraDeviceSetup = ((CameraManager) dVar2.f8546a.f7591a).getCameraDeviceSetup(str4);
                            return cameraDeviceSetup;
                        }
                        return null;
                    case Logger.VERBOSE /* 2 */:
                        f fVar3 = this.Q;
                        try {
                            return fVar3.R.a(fVar3.Q);
                        } catch (t.a e10) {
                            throw new Exception(e10);
                        }
                    case Logger.DEBUG /* 3 */:
                        r0 G = r0.G((t.b) this.Q.U.getValue());
                        if (Build.VERSION.SDK_INT >= 33) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        f2.c.m("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", z3);
                        return ((u.c) G.Q).a();
                    default:
                        Context context3 = this.Q.P;
                        try {
                            ServiceInfo[] serviceInfoArr2 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 132).services;
                            if (serviceInfoArr2 == null) {
                                bool = Boolean.FALSE;
                            } else {
                                r i112 = j.i(serviceInfoArr2);
                                while (true) {
                                    if (i112.hasNext()) {
                                        Bundle bundle2 = ((ServiceInfo) i112.next()).metaData;
                                        if (bundle2 != null && bundle2.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") != null) {
                                            bool = Boolean.TRUE;
                                        }
                                    } else {
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                            bool = null;
                        }
                        return Boolean.valueOf(j.b(bool, Boolean.FALSE));
                }
            }
        });
        final int i12 = 2;
        this.U = z.c.I(new r8.a(this) { // from class: r.c
            public final /* synthetic */ f Q;

            {
                this.Q = this;
            }

            @Override // r8.a
            public final Object a() {
                s0.b bVar;
                String string;
                boolean isCameraDeviceSetupSupported;
                CameraDevice.CameraDeviceSetup cameraDeviceSetup;
                boolean z3;
                Boolean bool;
                switch (i12) {
                    case 0:
                        f fVar = this.Q;
                        Context context2 = fVar.P;
                        s0.b bVar2 = null;
                        if (Build.VERSION.SDK_INT >= 35) {
                            bVar = new s0.b(context2);
                        } else {
                            bVar = null;
                        }
                        try {
                            ServiceInfo[] serviceInfoArr = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 132).services;
                            if (serviceInfoArr != null) {
                                String str2 = null;
                                for (ServiceInfo serviceInfo : serviceInfoArr) {
                                    Bundle bundle = serviceInfo.metaData;
                                    if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                        if (str2 == null) {
                                            str2 = string;
                                        } else {
                                            throw new IllegalStateException("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                        }
                                    }
                                }
                                if (str2 != null) {
                                    try {
                                        bVar2 = (s0.b) Class.forName(str2).getConstructor(Context.class).newInstance(context2);
                                    } catch (Exception e) {
                                        throw new IllegalStateException("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e);
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        String str3 = fVar.Q;
                        ArrayList arrayList = new ArrayList();
                        if (bVar2 != null) {
                            arrayList.add(new s0.a(bVar2.f8282a, str3));
                        }
                        if (bVar != null) {
                            try {
                                arrayList.add(new s0.a(bVar.f8282a, str3));
                            } catch (UnsupportedOperationException unused2) {
                            }
                        }
                        return new s0.a(arrayList);
                    case BuildConfig.VERSION_CODE /* 1 */:
                        f fVar2 = this.Q;
                        t.d dVar2 = fVar2.R;
                        CameraManager cameraManager = (CameraManager) dVar2.f8546a.f7591a;
                        String str4 = fVar2.Q;
                        isCameraDeviceSetupSupported = cameraManager.isCameraDeviceSetupSupported(str4);
                        if (isCameraDeviceSetupSupported) {
                            cameraDeviceSetup = ((CameraManager) dVar2.f8546a.f7591a).getCameraDeviceSetup(str4);
                            return cameraDeviceSetup;
                        }
                        return null;
                    case Logger.VERBOSE /* 2 */:
                        f fVar3 = this.Q;
                        try {
                            return fVar3.R.a(fVar3.Q);
                        } catch (t.a e10) {
                            throw new Exception(e10);
                        }
                    case Logger.DEBUG /* 3 */:
                        r0 G = r0.G((t.b) this.Q.U.getValue());
                        if (Build.VERSION.SDK_INT >= 33) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        f2.c.m("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", z3);
                        return ((u.c) G.Q).a();
                    default:
                        Context context3 = this.Q.P;
                        try {
                            ServiceInfo[] serviceInfoArr2 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 132).services;
                            if (serviceInfoArr2 == null) {
                                bool = Boolean.FALSE;
                            } else {
                                r i112 = j.i(serviceInfoArr2);
                                while (true) {
                                    if (i112.hasNext()) {
                                        Bundle bundle2 = ((ServiceInfo) i112.next()).metaData;
                                        if (bundle2 != null && bundle2.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") != null) {
                                            bool = Boolean.TRUE;
                                        }
                                    } else {
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                            bool = null;
                        }
                        return Boolean.valueOf(j.b(bool, Boolean.FALSE));
                }
            }
        });
        final int i13 = 3;
        this.V = z.c.I(new r8.a(this) { // from class: r.c
            public final /* synthetic */ f Q;

            {
                this.Q = this;
            }

            @Override // r8.a
            public final Object a() {
                s0.b bVar;
                String string;
                boolean isCameraDeviceSetupSupported;
                CameraDevice.CameraDeviceSetup cameraDeviceSetup;
                boolean z3;
                Boolean bool;
                switch (i13) {
                    case 0:
                        f fVar = this.Q;
                        Context context2 = fVar.P;
                        s0.b bVar2 = null;
                        if (Build.VERSION.SDK_INT >= 35) {
                            bVar = new s0.b(context2);
                        } else {
                            bVar = null;
                        }
                        try {
                            ServiceInfo[] serviceInfoArr = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 132).services;
                            if (serviceInfoArr != null) {
                                String str2 = null;
                                for (ServiceInfo serviceInfo : serviceInfoArr) {
                                    Bundle bundle = serviceInfo.metaData;
                                    if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                        if (str2 == null) {
                                            str2 = string;
                                        } else {
                                            throw new IllegalStateException("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                        }
                                    }
                                }
                                if (str2 != null) {
                                    try {
                                        bVar2 = (s0.b) Class.forName(str2).getConstructor(Context.class).newInstance(context2);
                                    } catch (Exception e) {
                                        throw new IllegalStateException("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e);
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        String str3 = fVar.Q;
                        ArrayList arrayList = new ArrayList();
                        if (bVar2 != null) {
                            arrayList.add(new s0.a(bVar2.f8282a, str3));
                        }
                        if (bVar != null) {
                            try {
                                arrayList.add(new s0.a(bVar.f8282a, str3));
                            } catch (UnsupportedOperationException unused2) {
                            }
                        }
                        return new s0.a(arrayList);
                    case BuildConfig.VERSION_CODE /* 1 */:
                        f fVar2 = this.Q;
                        t.d dVar2 = fVar2.R;
                        CameraManager cameraManager = (CameraManager) dVar2.f8546a.f7591a;
                        String str4 = fVar2.Q;
                        isCameraDeviceSetupSupported = cameraManager.isCameraDeviceSetupSupported(str4);
                        if (isCameraDeviceSetupSupported) {
                            cameraDeviceSetup = ((CameraManager) dVar2.f8546a.f7591a).getCameraDeviceSetup(str4);
                            return cameraDeviceSetup;
                        }
                        return null;
                    case Logger.VERBOSE /* 2 */:
                        f fVar3 = this.Q;
                        try {
                            return fVar3.R.a(fVar3.Q);
                        } catch (t.a e10) {
                            throw new Exception(e10);
                        }
                    case Logger.DEBUG /* 3 */:
                        r0 G = r0.G((t.b) this.Q.U.getValue());
                        if (Build.VERSION.SDK_INT >= 33) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        f2.c.m("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", z3);
                        return ((u.c) G.Q).a();
                    default:
                        Context context3 = this.Q.P;
                        try {
                            ServiceInfo[] serviceInfoArr2 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 132).services;
                            if (serviceInfoArr2 == null) {
                                bool = Boolean.FALSE;
                            } else {
                                r i112 = j.i(serviceInfoArr2);
                                while (true) {
                                    if (i112.hasNext()) {
                                        Bundle bundle2 = ((ServiceInfo) i112.next()).metaData;
                                        if (bundle2 != null && bundle2.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") != null) {
                                            bool = Boolean.TRUE;
                                        }
                                    } else {
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                            bool = null;
                        }
                        return Boolean.valueOf(j.b(bool, Boolean.FALSE));
                }
            }
        });
        final int i14 = 4;
        this.W = z.c.I(new r8.a(this) { // from class: r.c
            public final /* synthetic */ f Q;

            {
                this.Q = this;
            }

            @Override // r8.a
            public final Object a() {
                s0.b bVar;
                String string;
                boolean isCameraDeviceSetupSupported;
                CameraDevice.CameraDeviceSetup cameraDeviceSetup;
                boolean z3;
                Boolean bool;
                switch (i14) {
                    case 0:
                        f fVar = this.Q;
                        Context context2 = fVar.P;
                        s0.b bVar2 = null;
                        if (Build.VERSION.SDK_INT >= 35) {
                            bVar = new s0.b(context2);
                        } else {
                            bVar = null;
                        }
                        try {
                            ServiceInfo[] serviceInfoArr = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 132).services;
                            if (serviceInfoArr != null) {
                                String str2 = null;
                                for (ServiceInfo serviceInfo : serviceInfoArr) {
                                    Bundle bundle = serviceInfo.metaData;
                                    if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                        if (str2 == null) {
                                            str2 = string;
                                        } else {
                                            throw new IllegalStateException("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                        }
                                    }
                                }
                                if (str2 != null) {
                                    try {
                                        bVar2 = (s0.b) Class.forName(str2).getConstructor(Context.class).newInstance(context2);
                                    } catch (Exception e) {
                                        throw new IllegalStateException("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e);
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        String str3 = fVar.Q;
                        ArrayList arrayList = new ArrayList();
                        if (bVar2 != null) {
                            arrayList.add(new s0.a(bVar2.f8282a, str3));
                        }
                        if (bVar != null) {
                            try {
                                arrayList.add(new s0.a(bVar.f8282a, str3));
                            } catch (UnsupportedOperationException unused2) {
                            }
                        }
                        return new s0.a(arrayList);
                    case BuildConfig.VERSION_CODE /* 1 */:
                        f fVar2 = this.Q;
                        t.d dVar2 = fVar2.R;
                        CameraManager cameraManager = (CameraManager) dVar2.f8546a.f7591a;
                        String str4 = fVar2.Q;
                        isCameraDeviceSetupSupported = cameraManager.isCameraDeviceSetupSupported(str4);
                        if (isCameraDeviceSetupSupported) {
                            cameraDeviceSetup = ((CameraManager) dVar2.f8546a.f7591a).getCameraDeviceSetup(str4);
                            return cameraDeviceSetup;
                        }
                        return null;
                    case Logger.VERBOSE /* 2 */:
                        f fVar3 = this.Q;
                        try {
                            return fVar3.R.a(fVar3.Q);
                        } catch (t.a e10) {
                            throw new Exception(e10);
                        }
                    case Logger.DEBUG /* 3 */:
                        r0 G = r0.G((t.b) this.Q.U.getValue());
                        if (Build.VERSION.SDK_INT >= 33) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        f2.c.m("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", z3);
                        return ((u.c) G.Q).a();
                    default:
                        Context context3 = this.Q.P;
                        try {
                            ServiceInfo[] serviceInfoArr2 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 132).services;
                            if (serviceInfoArr2 == null) {
                                bool = Boolean.FALSE;
                            } else {
                                r i112 = j.i(serviceInfoArr2);
                                while (true) {
                                    if (i112.hasNext()) {
                                        Bundle bundle2 = ((ServiceInfo) i112.next()).metaData;
                                        if (bundle2 != null && bundle2.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") != null) {
                                            bool = Boolean.TRUE;
                                        }
                                    } else {
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                            bool = null;
                        }
                        return Boolean.valueOf(j.b(bool, Boolean.FALSE));
                }
            }
        });
    }

    @Override // b0.b
    public final boolean b(g2 g2Var) {
        boolean z3;
        boolean isTerminated;
        long j7;
        d dVar;
        DynamicRangeProfiles dynamicRangeProfiles;
        OutputConfiguration outputConfiguration;
        f0.r0 r0Var = g2Var.f3194g;
        ArrayList arrayList = g2Var.f3189a;
        ArrayList arrayList2 = new ArrayList(p.T(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            i iVar = (i) obj;
            if (((Boolean) this.W.getValue()).booleanValue()) {
                j.c(iVar);
                w0 w0Var = iVar.f3201a;
                Class cls = w0Var.f3307j;
                StringBuilder sb2 = new StringBuilder("toDeferredOutputConfiguration: surface containerClass = ");
                Class cls2 = w0Var.f3307j;
                Size size2 = w0Var.f3305h;
                sb2.append(cls2);
                f2.c.q("FeatureCombinationQueryImpl", sb2.toString());
                if (cls != null) {
                    if (size2 != null) {
                        outputConfiguration = new OutputConfiguration(size2, cls);
                    } else {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                } else {
                    outputConfiguration = new OutputConfiguration(w0Var.f3306i, size2);
                }
                dVar = new d(outputConfiguration, null);
            } else {
                j.c(iVar);
                w0 w0Var2 = iVar.f3201a;
                Class cls3 = w0Var2.f3307j;
                if (j.b(cls3, MediaCodec.class)) {
                    j7 = 65536;
                } else if (j.b(cls3, SurfaceHolder.class)) {
                    j7 = 2048;
                } else if (j.b(cls3, SurfaceTexture.class)) {
                    j7 = 256;
                } else {
                    j7 = 0;
                }
                StringBuilder sb3 = new StringBuilder("toConcreteOutputConfiguration: surface containerClass = ");
                Class cls4 = w0Var2.f3307j;
                Size size3 = w0Var2.f3305h;
                sb3.append(cls4);
                sb3.append(", usageFlag = ");
                sb3.append(j7);
                f2.c.q("FeatureCombinationQueryImpl", sb3.toString());
                ImageReader newInstance = ImageReader.newInstance(size3.getWidth(), size3.getHeight(), w0Var2.f3306i, 1, j7);
                j.e("newInstance(...)", newInstance);
                dVar = new d(new OutputConfiguration(newInstance.getSurface()), newInstance);
            }
            if (iVar.f3201a.f3307j != null && (dynamicRangeProfiles = (DynamicRangeProfiles) this.V.getValue()) != null) {
                Long a10 = u.a.a(iVar.e, dynamicRangeProfiles);
                if (a10 != null) {
                    dVar.P.setDynamicRangeProfile(a10.longValue());
                } else {
                    throw new IllegalArgumentException("Required value was null.");
                }
            }
            arrayList2.add(dVar);
        }
        ArrayList arrayList3 = new ArrayList(p.T(arrayList2, 10));
        int size4 = arrayList2.size();
        int i11 = 0;
        while (i11 < size4) {
            Object obj2 = arrayList2.get(i11);
            i11++;
            arrayList3.add(((d) obj2).P);
        }
        SessionConfiguration sessionConfiguration = new SessionConfiguration(0, arrayList3, g.w(), X);
        CameraDevice.CameraDeviceSetup cameraDeviceSetup = (CameraDevice.CameraDeviceSetup) this.T.getValue();
        if (cameraDeviceSetup == null) {
            sessionConfiguration = null;
        } else {
            CaptureRequest.Builder createCaptureRequest = cameraDeviceSetup.createCaptureRequest(r0Var.f3273c);
            createCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, r0Var.a());
            if (r0Var.b() == 2) {
                createCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
            }
            sessionConfiguration.setSessionParameters(createCaptureRequest.build());
        }
        if (sessionConfiguration == null) {
            return false;
        }
        int i12 = ((s0.a) this.S.getValue()).a(sessionConfiguration).Q;
        StringBuilder l10 = e2.a.l(i12, "isSupported: supported = ", " for session config with ");
        StringBuilder sb4 = new StringBuilder("sessionParameters=[");
        sb4.append("fpsRange=" + r0Var.a());
        sb4.append(", previewStabilizationMode=" + r0Var.b());
        sb4.append("], outputConfigurations=[");
        int size5 = arrayList.size();
        int i13 = 0;
        int i14 = 0;
        while (i14 < size5) {
            Object obj3 = arrayList.get(i14);
            i14++;
            int i15 = i13 + 1;
            if (i13 >= 0) {
                i iVar2 = (i) obj3;
                if (i13 != 0) {
                    sb4.append(",");
                }
                StringBuilder sb5 = new StringBuilder("{format=");
                w0 w0Var3 = iVar2.f3201a;
                sb5.append(w0Var3.f3306i);
                sb5.append(", size=");
                sb5.append(w0Var3.f3305h);
                sb5.append(", dynamicRange=");
                sb5.append(iVar2.e);
                sb5.append(", class=");
                sb5.append(w0Var3.f3307j);
                sb5.append('}');
                sb4.append(sb5.toString());
                i13 = i15;
            } else {
                z.c.P();
                throw null;
            }
        }
        sb4.append("]");
        String sb6 = sb4.toString();
        j.e("toString(...)", sb6);
        l10.append(sb6);
        f2.c.q("FeatureCombinationQueryImpl", l10.toString());
        if (i12 == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int size6 = arrayList2.size();
        int i16 = 0;
        while (i16 < size6) {
            Object obj4 = arrayList2.get(i16);
            i16++;
            AutoCloseable autoCloseable = (AutoCloseable) obj4;
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else if (autoCloseable instanceof ExecutorService) {
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(isTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    boolean z10 = false;
                    while (!isTerminated) {
                        try {
                            isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z10) {
                                executorService.shutdownNow();
                                z10 = true;
                            }
                        }
                    }
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
            } else {
                throw new IllegalArgumentException();
            }
        }
        return z3;
    }
}
