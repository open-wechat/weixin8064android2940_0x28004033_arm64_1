package yb;

import com.tencent.mm.sdk.platformtools.m2;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.o;
import org.chromium.net.X509Util;
import ph5.z;

/* loaded from: classes8.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f433499a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final Set f433500b = new LinkedHashSet();

    /* renamed from: c, reason: collision with root package name */
    public static final Object f433501c = new Object();

    public final void a(byte[] cert) {
        o.g(cert, "cert");
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(cert);
        o.d(bArrDigest);
        String strV = z.V(bArrDigest, "", null, null, 0, null, d.f433498d, 30, null);
        synchronized (f433501c) {
            Set set = f433500b;
            if (set.contains(strV)) {
                return;
            }
            set.add(strV);
            try {
                X509Util.addTestRootCertificate(cert);
            } catch (KeyStoreException e16) {
                m2.e("CronetUserCertInjector", "KeyStoreException while adding certificate: " + e16.getMessage(), null);
            } catch (NoSuchAlgorithmException e17) {
                m2.e("CronetUserCertInjector", "NoSuchAlgorithmException while adding certificate: " + e17.getMessage(), null);
            } catch (CertificateException e18) {
                m2.e("CronetUserCertInjector", "Failed to add certificate: " + e18.getMessage(), null);
            }
        }
    }
}
