package yt4;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* loaded from: classes6.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public static final j1 f439646a = new j1();

    public final String a(Context context, String fileName) throws IOException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(fileName, "fileName");
        InputStream inputStreamOpen = null;
        try {
            try {
                inputStreamOpen = context.getAssets().open(fileName);
                byte[] bArr = new byte[inputStreamOpen.available()];
                inputStreamOpen.read(bArr);
                Charset UTF_8 = StandardCharsets.UTF_8;
                kotlin.jvm.internal.o.f(UTF_8, "UTF_8");
                String str = new String(bArr, UTF_8);
                try {
                    inputStreamOpen.close();
                    return str;
                } catch (Exception e16) {
                    m2.n("SensitiveUtils", e16, "close", new Object[0]);
                    return str;
                }
            } catch (Exception e17) {
                m2.n("SensitiveUtils", e17, "getFromAssets", new Object[0]);
                eu4.g.f224072a.b("SensitiveUtils-getFromAssets", "[getFromAssets] catch: " + e17.getCause());
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Exception e18) {
                        m2.n("SensitiveUtils", e18, "close", new Object[0]);
                    }
                }
                return "";
            }
        } catch (Throwable th6) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Exception e19) {
                    m2.n("SensitiveUtils", e19, "close", new Object[0]);
                }
            }
            throw th6;
        }
    }
}
