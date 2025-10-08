package yq;

import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes12.dex */
public class c implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public WeakReference f438415a;

    public c(a aVar) {
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        WeakReference weakReference = this.f438415a;
        boolean zBooleanValue = false;
        if (weakReference == null) {
            rc.c.c("MicroMsg.ActivityUtil", "swipe invoke fail, callbackRef NULL!", new Object[0]);
            return null;
        }
        b bVar = (b) weakReference.get();
        if (bVar == null) {
            rc.c.c("MicroMsg.ActivityUtil", "swipe invoke fail, callback NULL!", new Object[0]);
            return null;
        }
        if (objArr != null && objArr.length > 0) {
            Object obj2 = objArr[0];
            if (obj2 instanceof Boolean) {
                zBooleanValue = ((Boolean) obj2).booleanValue();
            }
        }
        t tVar = (t) bVar;
        tVar.f438428c.B.post(new s(tVar, zBooleanValue));
        return null;
    }
}
