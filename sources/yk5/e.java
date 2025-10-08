package yk5;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes12.dex */
public abstract class e {

    /* renamed from: a */
    public static final /* synthetic */ int f437521a = 0;
    private static volatile Choreographer choreographer;

    static {
        Object objM311constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(new a(a(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
    }

    public static final Handler a(Looper looper, boolean z16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!z16) {
            return new Handler(looper);
        }
        if (Build.VERSION.SDK_INT < 28) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        if (objInvoke != null) {
            return (Handler) objInvoke;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.os.Handler");
    }

    public static d b(Handler handler, String str, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = null;
        }
        return new a(handler, str, false);
    }
}
