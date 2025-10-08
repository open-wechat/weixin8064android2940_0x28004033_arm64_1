package zc;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public abstract class q0 {

    /* renamed from: a */
    public static final ConcurrentHashMap f443441a = new ConcurrentHashMap();

    public static o0 a(Context context, Integer num) {
        if (num == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = f443441a;
        if (!concurrentHashMap.containsKey(num)) {
            return null;
        }
        o0 o0Var = (o0) concurrentHashMap.remove(num);
        o0Var.l(context);
        o0Var.k();
        m2.j(q0.class.getSimpleName(), "retrieve, holding size: %d", Integer.valueOf(concurrentHashMap.size()));
        return o0Var;
    }
}
