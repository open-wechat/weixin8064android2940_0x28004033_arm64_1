package yt4;

import android.os.IBinder;
import android.os.IInterface;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.util.Map;

/* loaded from: classes8.dex */
public final class l1 {
    public l1(kotlin.jvm.internal.i iVar) {
    }

    public static final Object a(l1 l1Var, String str, String str2, IBinder iBinder, n1 n1Var) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        l1Var.getClass();
        Class<?> cls = Class.forName(str2);
        Class<?> cls2 = Class.forName(str2 + "$Stub");
        ClassLoader classLoader = cls2.getClassLoader();
        if (classLoader == null) {
            throw new IllegalStateException("get service manager ClassLoader fail!");
        }
        Object objInvoke = cls2.getDeclaredMethod("asInterface", IBinder.class).invoke(null, iBinder);
        kotlin.jvm.internal.o.d(objInvoke);
        Object objNewProxyInstance = Proxy.newProxyInstance(classLoader, new Class[]{IBinder.class, IInterface.class, cls}, new o1(str, str2, n1Var, objInvoke));
        kotlin.jvm.internal.o.d(objNewProxyInstance);
        return objNewProxyInstance;
    }

    public final IBinder b(String str) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls = Class.forName("android.os.ServiceManager");
        Field declaredField = cls.getDeclaredField("sCache");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(null);
        Map map = kotlin.jvm.internal.m0.h(obj) ? (Map) obj : null;
        if (map != null) {
        }
        m2.j("getCurrentBinder", "isContaints " + str + " : " + (map != null ? Boolean.valueOf(map.containsKey(str)) : null), null);
        Object objInvoke = cls.getDeclaredMethod("getService", String.class).invoke(null, str);
        kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type android.os.IBinder");
        return (IBinder) objInvoke;
    }
}
