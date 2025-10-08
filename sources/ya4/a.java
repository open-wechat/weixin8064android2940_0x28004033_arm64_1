package ya4;

import android.content.Context;
import android.os.Environment;
import com.tencent.mm.vfs.r6;
import java.io.File;
import java.util.concurrent.Executors;
import l7.c;
import l7.i;
import m7.j;
import rj.w;
import vj0.b;

/* loaded from: classes11.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static i f433469a;

    public static i a(Context context) {
        i iVar = f433469a;
        if (iVar != null) {
            return iVar;
        }
        r6 r6Var = new r6(b.K());
        if (!r6Var.m() || !r6Var.w()) {
            r6Var.H();
        }
        o7.a aVar = new o7.a(context);
        File externalCacheDir = "mounted".equals(Environment.getExternalStorageState()) ? context.getExternalCacheDir() : null;
        if (externalCacheDir == null) {
            externalCacheDir = context.getCacheDir();
        }
        if (externalCacheDir == null) {
            externalCacheDir = new File("/data/data/" + context.getPackageName() + "/cache/");
        }
        new File(externalCacheDir, "video-cache");
        Executors.newSingleThreadExecutor();
        if (536870912 <= 0) {
            throw new IllegalArgumentException("Max size must be positive number!");
        }
        i iVar2 = new i(new c(new File(w.a(r6Var.t(), false)), new m7.i(), new j(134217728L), aVar, new n7.a()), null);
        f433469a = iVar2;
        return iVar2;
    }
}
