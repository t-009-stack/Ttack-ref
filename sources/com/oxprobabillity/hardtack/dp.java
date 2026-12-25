package com.oxprobabillity.hardtack;

import android.security.keystore.KeyGenParameterSpec;
import java.io.File;
import java.io.FileOutputStream;
import java.security.Key;
import java.security.KeyStore;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class dp {

    /* renamed from: a, reason: collision with root package name */
    public static final dp f1581a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final c8.o f1582b = z.c.I(new cn(17));

    public static File a() {
        return new File(h7.g().getNoBackupFilesDir(), "chat.keys");
    }

    public static SecretKey b() {
        SecretKey secretKey = null;
        Key key = ((KeyStore) f1582b.getValue()).getKey("hardtack-chat", null);
        if (key instanceof SecretKey) {
            secretKey = (SecretKey) key;
        }
        if (secretKey == null) {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder("hardtack-chat", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
            SecretKey generateKey = keyGenerator.generateKey();
            s8.j.e("generateKey(...)", generateKey);
            return generateKey;
        }
        return secretKey;
    }

    public final synchronized void c(byte[] bArr) {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, b());
        File file = new File(a().getPath() + ".new");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(cipher.getIV());
            fileOutputStream.write(cipher.doFinal(bArr));
            fileOutputStream.getFD().sync();
            fileOutputStream.close();
            if (!file.renameTo(a())) {
                throw new Exception("not saved");
            }
        } finally {
        }
    }
}
