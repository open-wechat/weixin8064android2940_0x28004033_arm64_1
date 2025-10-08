package yy0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Vector;
import java.util.concurrent.Future;

/* loaded from: classes10.dex */
public abstract class w0 {

    /* renamed from: a */
    public static final Vector f440505a = new Vector();

    /* renamed from: b */
    public static final LinkedList f440506b = new LinkedList();

    public static boolean a(s20.e eVar) {
        LinkedList linkedList = f440506b;
        linkedList.remove(eVar);
        return linkedList.add(eVar);
    }

    public static boolean b(o0 o0Var) {
        return (o0Var == null || x8.K0(o0Var.h())) ? false : true;
    }

    public static Bitmap c(String str) {
        v0 v0Var = v0.INSTANCE;
        if (!x8.K0(str)) {
            return com.tencent.mm.sdk.platformtools.x.e0(str, 0, 0, 0.0f);
        }
        m2.s("MicroMsg.MMPictureLogic", "error input, path is null", null);
        return null;
    }

    public static Bitmap d(o0 o0Var) {
        Bitmap bitmap;
        if (!b(o0Var)) {
            return null;
        }
        rg0.b0 b0VarU = rg0.j1.u();
        if (b0VarU.f345470q == null) {
            b0VarU.f345470q = Boolean.valueOf(b0VarU.l());
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis() - b0VarU.f345472s;
            if (jCurrentTimeMillis <= 0 || jCurrentTimeMillis >= 1000) {
                rg0.k0 k0Var = b0VarU.f345471r;
                Future future = k0Var.f345530d;
                if (future != null && !future.isDone()) {
                    k0Var.f345530d.cancel(false);
                }
                ((rd5.t0) rd5.t0.f344539d).j(b0VarU.f345471r, 1000L);
                b0VarU.f345472s = System.currentTimeMillis();
            }
        }
        if (!b0VarU.f345470q.booleanValue()) {
            return o0Var.f();
        }
        if (!o0Var.i()) {
            v0 v0Var = v0.INSTANCE;
            v0Var.getClass();
            nh5.a.g("picture strategy here must be validity", b(o0Var));
            WeakReference weakReference = (WeakReference) ((HashMap) v0Var.f440502e).get(o0Var.e());
            if (weakReference == null) {
                return v0Var.d(o0Var);
            }
            Bitmap bitmap2 = (Bitmap) weakReference.get();
            return (bitmap2 == null || bitmap2.isRecycled()) ? v0Var.d(o0Var) : bitmap2;
        }
        v0 v0Var2 = v0.INSTANCE;
        v0Var2.getClass();
        nh5.a.g("picture strategy here must be validity", b(o0Var));
        WeakReference weakReference2 = (WeakReference) ((HashMap) v0Var2.f440502e).get(o0Var.e());
        if (weakReference2 == null || (bitmap = (Bitmap) weakReference2.get()) == null || bitmap.isRecycled()) {
            return null;
        }
        return bitmap;
    }

    public static boolean e(s20.e eVar) {
        return f440506b.remove(eVar);
    }
}
