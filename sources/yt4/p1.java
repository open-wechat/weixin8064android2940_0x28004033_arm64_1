package yt4;

import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.util.Map;

/* loaded from: classes8.dex */
public final class p1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f439671a;

    /* renamed from: b, reason: collision with root package name */
    public final String f439672b;

    /* renamed from: c, reason: collision with root package name */
    public final n1 f439673c;

    /* renamed from: d, reason: collision with root package name */
    public IBinder f439674d;

    /* renamed from: e, reason: collision with root package name */
    public IBinder f439675e;

    /* renamed from: f, reason: collision with root package name */
    public m1 f439676f;

    public p1(String str, String str2, n1 n1Var) {
        this.f439671a = str;
        this.f439672b = str2;
        this.f439673c = n1Var;
    }

    public final oh5.l a() {
        StringBuilder sb6 = new StringBuilder("doHook: serviceName:");
        String str = this.f439671a;
        sb6.append(str);
        sb6.append(", serviceClsName:");
        String str2 = this.f439672b;
        sb6.append(str2);
        m2.j("SystemServiceBinderHooker", sb6.toString(), null);
        try {
            m1 m1Var = new m1(str, str2, this.f439673c);
            this.f439676f = m1Var;
            if (m1Var.f439655a != null) {
                m1 m1Var2 = this.f439676f;
                kotlin.jvm.internal.o.d(m1Var2);
                if (m1Var2.f439656b != null) {
                    m1 m1Var3 = this.f439676f;
                    kotlin.jvm.internal.o.d(m1Var3);
                    IBinder iBinderA = m1Var3.a();
                    Field declaredField = Class.forName("android.os.ServiceManager").getDeclaredField("sCache");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(null);
                    Map map = kotlin.jvm.internal.m0.h(obj) ? (Map) obj : null;
                    if (map != null) {
                        map.remove(str);
                        map.put(str, iBinderA);
                    }
                    this.f439675e = iBinderA;
                    m1 m1Var4 = this.f439676f;
                    kotlin.jvm.internal.o.d(m1Var4);
                    this.f439674d = m1Var4.f439655a;
                    return new oh5.l(Boolean.TRUE, "");
                }
            }
            return new oh5.l(Boolean.FALSE, "get origin binder failed");
        } catch (Throwable th6) {
            m2.e("SystemServiceBinderHooker", "#doHook exp: " + th6.getMessage(), new Object[0]);
            Boolean bool = Boolean.FALSE;
            String message = th6.getMessage();
            return new oh5.l(bool, message != null ? message : "");
        }
    }
}
