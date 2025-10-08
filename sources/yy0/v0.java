package yy0;

import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Vector;

/* loaded from: classes10.dex */
public enum v0 {
    INSTANCE;


    /* renamed from: i */
    public static DisplayMetrics f440499i = null;

    /* renamed from: d */
    public final Map f440501d = new HashMap();

    /* renamed from: e */
    public final Map f440502e = new HashMap();

    /* renamed from: f */
    public m6 f440503f = null;

    /* renamed from: g */
    public m6 f440504g = null;

    v0() {
    }

    public static void a(v0 v0Var, String str, String str2, Bitmap bitmap) {
        Vector vector;
        v0Var.getClass();
        LinkedList linkedList = w0.f440506b;
        int i16 = 0;
        for (s20.e eVar : (s20.e[]) linkedList.toArray(new s20.e[linkedList.size()])) {
            if (eVar != null) {
                eVar.K4(str2, bitmap);
            }
        }
        Vector vector2 = new Vector();
        while (true) {
            vector = w0.f440505a;
            if (i16 >= vector.size()) {
                break;
            }
            WeakReference weakReference = (WeakReference) vector.get(i16);
            if (weakReference != null) {
                s20.e eVar2 = (s20.e) weakReference.get();
                if (eVar2 != null) {
                    eVar2.K4(str2, bitmap);
                } else {
                    vector2.add(weakReference);
                }
            }
            i16++;
        }
        vector.removeAll(vector2);
        Map map = v0Var.f440501d;
        if (bitmap != null) {
            ((HashMap) map).remove(str);
            return;
        }
        u0 u0Var = (u0) ((HashMap) map).get(str);
        if (u0Var != null) {
            u0Var.f440492a = true;
        }
    }

    public static Bitmap b(String str) {
        if (f440499i == null) {
            f440499i = a3.f181960a.getResources().getDisplayMetrics();
        }
        DisplayMetrics displayMetrics = f440499i;
        return c(str, displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    public static Bitmap c(String str, int i16, int i17) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.MMPictureLogic", "error input, path is null", null);
            return null;
        }
        if (i16 > 0 && i17 > 0) {
            return com.tencent.mm.sdk.platformtools.x.e0(str, i16, i17, 0.0f);
        }
        m2.s("MicroMsg.MMPictureLogic", "error input, targetWidth %d, targetHeight %d", Integer.valueOf(i16), Integer.valueOf(i17));
        return null;
    }

    public Bitmap d(o0 o0Var) {
        nh5.a.g("picture strategy here must be validity", w0.b(o0Var));
        String strH = o0Var.h();
        Map map = this.f440501d;
        u0 u0Var = (u0) ((HashMap) map).get(strH);
        if (u0Var == null) {
            u0Var = new u0();
        }
        if (u0Var.f440492a) {
            int i16 = u0Var.f440493b;
            if (i16 < 3) {
                u0Var.f440493b = i16 + 1;
            } else {
                if (x8.H1(u0Var.f440494c) < 120) {
                    m2.s("MicroMsg.MMPictureLogic", "download fail interval less than %d s for %s", 120, strH);
                    return null;
                }
                u0Var.f440493b = 0;
            }
            u0Var.f440492a = false;
            u0Var.f440494c = (int) x8.i1();
            ((HashMap) map).put(strH, u0Var);
        } else {
            if (x8.H1(u0Var.f440494c) < 120) {
                return null;
            }
            u0Var.f440493b++;
            u0Var.f440494c = (int) x8.i1();
            ((HashMap) map).put(strH, u0Var);
        }
        if (!o0Var.a()) {
            m6 m6Var = this.f440504g;
            if (m6Var == null || m6Var.b()) {
                this.f440504g = new m6(1, "readerapp-pic-logic-reader", 1);
            }
            this.f440504g.a(new t0(o0Var));
            return null;
        }
        n0 n0VarC = o0Var.c();
        Bitmap bitmapA = n0VarC != null ? n0VarC.a(o0Var.l()) : b(o0Var.l());
        if (bitmapA != null) {
            Bitmap bitmapG = g(o0Var, bitmapA);
            ((HashMap) map).remove(strH);
            return bitmapG;
        }
        m6 m6Var2 = this.f440503f;
        if (m6Var2 == null || m6Var2.b()) {
            this.f440503f = new m6(1, "readerapp-pic-logic-download", 3);
        }
        this.f440503f.a(new s0(o0Var));
        return null;
    }

    public final void e(o0 o0Var, Bitmap bitmap) {
        nh5.a.g("picture strategy here must be validity", w0.b(o0Var));
        String strE = o0Var.e();
        Map map = this.f440502e;
        Bitmap bitmap2 = ((HashMap) map).containsKey(strE) ? (Bitmap) ((WeakReference) ((HashMap) map).get(strE)).get() : null;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            ((HashMap) map).remove(strE);
            ((HashMap) map).put(strE, new WeakReference(bitmap));
        }
    }

    public Bitmap g(o0 o0Var, Bitmap bitmap) {
        nh5.a.g("picture strategy here must be validity", w0.b(o0Var));
        m0 m0Var = m0.DISK;
        if (bitmap == null) {
            o0Var.b(m0Var, null);
            return bitmap;
        }
        Bitmap bitmapK = o0Var.k(bitmap, m0Var, o0Var.l());
        if (bitmapK != bitmap && !bitmap.isRecycled()) {
            m2.j("MicroMsg.MMPictureLogic", "recycle bitmap:%s", bitmap.toString());
            bitmap.recycle();
        }
        e(o0Var, bitmapK);
        return bitmapK;
    }
}
