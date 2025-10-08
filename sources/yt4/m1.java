package yt4;

import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;

/* loaded from: classes8.dex */
public final class m1 implements InvocationHandler {

    /* renamed from: c, reason: collision with root package name */
    public static final l1 f439654c = new l1(null);

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f439655a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f439656b;

    public m1(String str, String str2, n1 n1Var) {
        try {
            l1 l1Var = f439654c;
            IBinder iBinderB = l1Var.b(str);
            this.f439655a = iBinderB;
            this.f439656b = l1.a(l1Var, str, str2, iBinderB, n1Var);
        } catch (Throwable th6) {
            m2.j("SystemServiceBinderHooker", "catch exception on init, e:" + th6.getMessage(), null);
        }
    }

    public final IBinder a() throws ClassNotFoundException, IllegalArgumentException {
        Class<?> cls = Class.forName("android.os.ServiceManager");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader == null) {
            throw new IllegalStateException("Can not get ClassLoader of ".concat(cls.getName()));
        }
        Object objNewProxyInstance = Proxy.newProxyInstance(classLoader, new Class[]{IBinder.class}, this);
        kotlin.jvm.internal.o.e(objNewProxyInstance, "null cannot be cast to non-null type android.os.IBinder");
        return (IBinder) objNewProxyInstance;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object proxy, Method method, Object[] objArr) {
        kotlin.jvm.internal.o.g(proxy, "proxy");
        kotlin.jvm.internal.o.g(method, "method");
        if (kotlin.jvm.internal.o.b("queryLocalInterface", method.getName())) {
            return this.f439656b;
        }
        IBinder iBinder = this.f439655a;
        return objArr == null ? method.invoke(iBinder, new Object[0]) : method.invoke(iBinder, Arrays.copyOf(objArr, objArr.length));
    }
}
